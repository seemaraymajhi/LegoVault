package be.kdg.legoproject.repository;

import be.kdg.legoproject.domain.Theme;

import java.util.List;

// Data access layer contract for themes.
// The in-memory and (later) JDBC versions both implement this interface.
public interface ThemeRepository {

    // Returns all stored themes.
    List<Theme> getAll();
}