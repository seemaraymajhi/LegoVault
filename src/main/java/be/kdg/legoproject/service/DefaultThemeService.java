package be.kdg.legoproject.service;

import be.kdg.legoproject.domain.Theme;
import be.kdg.legoproject.repository.LegoSetRepository;
import be.kdg.legoproject.repository.ThemeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// BUSINESS LAYER: reads themes and connects them with their LEGO sets,
// using the repositories to retrieve the data.
@Service
public class DefaultThemeService implements ThemeService {

    private static final Logger log =
            LoggerFactory.getLogger(DefaultThemeService.class);

    private final ThemeRepository themeRepository;
    private final LegoSetRepository legoSetRepository;

    public DefaultThemeService(
            ThemeRepository themeRepository,
            LegoSetRepository legoSetRepository
    ) {
        // Spring injects the repository implementations of the active profile.
        this.themeRepository = themeRepository;
        this.legoSetRepository = legoSetRepository;
    }

    @Override
    public List<Theme> getAllThemes() {
        return themeRepository.getAll();
    }

    @Override
    public Optional<Theme> getThemeById(Integer id) {
        log.debug("Looking up theme with id {}", id);
        Optional<Theme> theme = themeRepository.findById(id);
        // Load the related sets (one-to-many). addLegoSet uses contains(),
        // so sets already linked in memory are not added twice.
        theme.ifPresent(foundTheme -> legoSetRepository.findByThemeId(foundTheme.getId())
                .forEach(foundTheme::addLegoSet));
        return theme;
    }
}
