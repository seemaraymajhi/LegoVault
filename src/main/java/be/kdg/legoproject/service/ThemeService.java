package be.kdg.legoproject.service;

import be.kdg.legoproject.domain.Theme;

import java.util.List;
import java.util.Optional;

// Business layer contract for themes.
// Controllers depend on this interface, not on DefaultThemeService.
public interface ThemeService {

    // Returns every theme.
    List<Theme> getAllThemes();

    // Returns the theme with the given id together with its LEGO sets,
    // or an empty Optional.
    Optional<Theme> getThemeById(Integer id);
}
