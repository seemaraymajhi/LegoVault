package be.kdg.legoproject.repository;

import be.kdg.legoproject.domain.Theme;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

// DATA ACCESS LAYER: reads themes from the H2 database with JdbcClient.
@Repository
@Profile("jdbc")
public class JdbcThemeRepository implements ThemeRepository {

    private static final Logger log =
            LoggerFactory.getLogger(JdbcThemeRepository.class);

    private final JdbcClient jdbcClient;

    public JdbcThemeRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public List<Theme> getAll() {
        log.debug("Reading all themes from the database");
        return jdbcClient.sql("SELECT * FROM themes")
                .query(this::mapRow)
                .list();
    }

    // RowMapper: converts one row of the themes table into a Theme.
    private Theme mapRow(ResultSet rs, int rowNum) throws SQLException {
        Theme theme = new Theme(
                rs.getString("name"),
                rs.getString("age_range"),
                rs.getString("description")
        );
        theme.setId(rs.getInt("id"));
        return theme;
    }
}
