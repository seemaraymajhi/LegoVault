package be.kdg.legoproject.repository;

import be.kdg.legoproject.domain.LegoPiece;
import be.kdg.legoproject.domain.Material;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.UUID;
import java.util.Optional;

// DATA ACCESS LAYER: reads and stores LEGO pieces in the H2 database.
@Repository
@Profile("jdbc")
public class JdbcLegoPieceRepository implements LegoPieceRepository {

    private static final Logger log =
            LoggerFactory.getLogger(JdbcLegoPieceRepository.class);

    private final JdbcClient jdbcClient;

    public JdbcLegoPieceRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public List<LegoPiece> getAll() {
        log.debug("Reading all LEGO pieces from the database");
        return jdbcClient.sql("SELECT * FROM lego_pieces")
                .query(this::mapRow)
                .list();
    }

    @Override
    public void add(LegoPiece legoPiece) {
        // The KeyHolder catches the id that H2 generates for the new row.
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcClient.sql("""
                        INSERT INTO lego_pieces (name, color, material)
                        VALUES (:name, :color, :material)
                        """)
                .param("name", legoPiece.getName())
                .param("color", legoPiece.getColor())
                .param("material", legoPiece.getMaterial().name())
                .update(keyHolder, "id");
        legoPiece.setId(keyHolder.getKey().intValue());
        log.debug(
                "Inserted LEGO piece '{}' with id {}",
                legoPiece.getName(),
                legoPiece.getId()
        );
    }

    // RowMapper: converts one row of the lego_pieces table into a LegoPiece.
    private LegoPiece mapRow(ResultSet rs, int rowNum) throws SQLException {
        LegoPiece legoPiece = new LegoPiece(
                rs.getString("name"),
                rs.getString("color"),
                Material.valueOf(rs.getString("material"))
        );
        legoPiece.setId(rs.getInt("id"));
        return legoPiece;
    }

    @Override
    public Optional<LegoPiece> findById(Integer id) {
        log.debug("Looking up LEGO piece with id {} in the database", id);
        return jdbcClient.sql("SELECT * FROM lego_pieces WHERE id = :id")
                .param("id", id)
                .query(this::mapRow)
                .optional();
    }

    @Override
    public List<LegoPiece> findByLegoSetId(UUID legoSetId) {
        log.debug("Finding LEGO pieces of set {} via the cross table", legoSetId);
        // JOIN through the cross table: pieces that are linked to this set.
        return jdbcClient.sql("""
                        SELECT p.*
                        FROM lego_pieces p
                        JOIN lego_set_pieces sp ON sp.lego_piece_id = p.id
                        WHERE sp.lego_set_id = :legoSetId
                        """)
                .param("legoSetId", legoSetId)
                .query(this::mapRow)
                .list();
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        // @Transactional: both deletes succeed together, or nothing is deleted.
        // 1. Delete the links first, otherwise the foreign key blocks the delete.
        int links = jdbcClient.sql("DELETE FROM lego_set_pieces WHERE lego_piece_id = :id")
                .param("id", id)
                .update();
        // 2. Delete the piece itself.
        jdbcClient.sql("DELETE FROM lego_pieces WHERE id = :id")
                .param("id", id)
                .update();
        log.debug("Deleted LEGO piece {} and {} link(s)", id, links);
    }
}
