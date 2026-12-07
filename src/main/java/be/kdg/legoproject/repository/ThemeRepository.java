package be.kdg.legoproject.repository;

import be.kdg.legoproject.domain.Theme;

import java.util.List;
import java.util.Optional;

// Data access layer contract for themes.
// The in-memory and (later) JDBC versions both implement this interface.
public interface ThemeRepository {

    // Returns all stored themes.
    List<Theme> getAll();

    // Returns the theme with the given id, or an empty Optional.
    Optional<Theme> findById(Integer id);
}
