package be.kdg.legoproject.repository;

import be.kdg.legoproject.domain.Theme;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;

// DATA ACCESS LAYER: in-memory implementation that reads the themes
// filled by DataFactory.
@Repository
@Profile("collections")
public class InMemoryThemeRepository implements ThemeRepository {

    private static final Logger log =
            LoggerFactory.getLogger(InMemoryThemeRepository.class);

    @Override
    public List<Theme> getAll() {
        log.debug(
                "Reading all themes from memory, count={}",
                DataFactory.themes.size()
        );
        return DataFactory.themes;
    }
}