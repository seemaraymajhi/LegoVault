package be.kdg.legoproject.repository;

import be.kdg.legoproject.domain.Difficulty;
import be.kdg.legoproject.domain.LegoSet;
import be.kdg.legoproject.domain.Theme;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

// DATA ACCESS LAYER: reads and stores LEGO sets in the H2 database.
// Each set is loaded together with its theme (many-to-one, eager loading).
@Repository
@Profile("jdbc")
public class JdbcLegoSetRepository implements LegoSetRepository {

    private static final Logger log =
            LoggerFactory.getLogger(JdbcLegoSetRepository.class);

    // Both tables have id and name, so the theme columns get an alias.
    // LEFT JOIN keeps sets without a theme (theme_id is NULL).
    private static final String SELECT_SETS_WITH_THEME = """
            SELECT s.id, s.name, s.piece_count, s.price, s.release_date,
                   s.difficulty, s.retired, s.image_url,
                   t.id          AS theme_id,
                   t.name        AS theme_name,
                   t.age_range   AS theme_age_range,
                   t.description AS theme_description
            FROM lego_sets s
            LEFT JOIN themes t ON s.theme_id = t.id
            """;

    private final JdbcClient jdbcClient;

    public JdbcLegoSetRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public List<LegoSet> getAll() {
        log.debug("Reading all LEGO sets with their theme from the database");
        return jdbcClient.sql(SELECT_SETS_WITH_THEME)
                .query(this::mapRow)
                .list();
    }

    @Override
    @Transactional
    public void add(LegoSet legoSet) {
        // @Transactional: the set and all its links are saved together,
        // or nothing is saved if one insert fails.
        // The id (UUID) is created in Java, so no KeyHolder is needed here.
        Integer themeId = legoSet.getTheme() == null
                ? null
                : legoSet.getTheme().getId();
        jdbcClient.sql("""
                        INSERT INTO lego_sets (id, name, piece_count, price, release_date,
                                               difficulty, retired, image_url, theme_id)
                        VALUES (:id, :name, :pieceCount, :price, :releaseDate,
                                :difficulty, :retired, :imageUrl, :themeId)
                        """)
                .param("id", legoSet.getId())
                .param("name", legoSet.getName())
                .param("pieceCount", legoSet.getPieceCount())
                .param("price", legoSet.getPrice())
                .param("releaseDate", legoSet.getReleaseDate())
                .param("difficulty", legoSet.getDifficulty().name())
                .param("retired", legoSet.isRetired())
                .param("imageUrl", legoSet.getImageUrl())
                .param("themeId", themeId)
                .update();
        // Save one row in the cross table for every linked piece.
        legoSet.getLegoPieces().forEach(legoPiece ->
                jdbcClient.sql("""
                                INSERT INTO lego_set_pieces (lego_set_id, lego_piece_id)
                                VALUES (:legoSetId, :legoPieceId)
                                """)
                        .param("legoSetId", legoSet.getId())
                        .param("legoPieceId", legoPiece.getId())
                        .update());
        log.debug(
                "Inserted LEGO set '{}' with {} piece link(s)",
                legoSet.getName(),
                legoSet.getLegoPieces().size()
        );
    }

    @Override
    public Optional<LegoSet> findById(UUID id) {
        log.debug("Looking up LEGO set with id {} in the database", id);
        return jdbcClient.sql(SELECT_SETS_WITH_THEME + "WHERE s.id = :id")
                .param("id", id)
                .query(this::mapRow)
                .optional();
    }

    @Override
    public List<LegoSet> findByLegoPieceId(Integer legoPieceId) {
        log.debug("Finding LEGO sets with piece {} via the cross table", legoPieceId);
        // JOIN through the cross table: sets that are linked to this piece.
        return jdbcClient.sql(SELECT_SETS_WITH_THEME + """
                        JOIN lego_set_pieces sp ON sp.lego_set_id = s.id
                        WHERE sp.lego_piece_id = :legoPieceId
                        """)
                .param("legoPieceId", legoPieceId)
                .query(this::mapRow)
                .list();
    }

    @Override
    public List<LegoSet> findByThemeId(Integer themeId) {
        log.debug("Finding LEGO sets of theme {} in the database", themeId);
        return jdbcClient.sql(SELECT_SETS_WITH_THEME + "WHERE s.theme_id = :themeId")
                .param("themeId", themeId)
                .query(this::mapRow)
                .list();
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        // @Transactional: both deletes succeed together, or nothing is deleted.
        // 1. Delete the links first, otherwise the foreign key blocks the delete.
        int links = jdbcClient.sql("DELETE FROM lego_set_pieces WHERE lego_set_id = :id")
                .param("id", id)
                .update();
        // 2. Delete the set itself.
        jdbcClient.sql("DELETE FROM lego_sets WHERE id = :id")
                .param("id", id)
                .update();
        log.debug("Deleted LEGO set {} and {} link(s)", id, links);
    }

    // RowMapper: converts one joined row into a LegoSet with its Theme.
    private LegoSet mapRow(ResultSet rs, int rowNum) throws SQLException {
        LegoSet legoSet = new LegoSet(
                rs.getObject("id", UUID.class),
                rs.getString("name"),
                rs.getInt("piece_count"),
                rs.getDouble("price"),
                rs.getObject("release_date", LocalDate.class),
                Difficulty.valueOf(rs.getString("difficulty")),
                rs.getBoolean("retired"),
                rs.getString("image_url")
        );
        Integer themeId = rs.getObject("theme_id", Integer.class);
        if (themeId != null) {
            Theme theme = new Theme(
                    rs.getString("theme_name"),
                    rs.getString("theme_age_range"),
                    rs.getString("theme_description")
            );
            theme.setId(themeId);
            // addLegoSet also sets the set's theme (both sides in sync).
            theme.addLegoSet(legoSet);
        }
        return legoSet;
    }
}
