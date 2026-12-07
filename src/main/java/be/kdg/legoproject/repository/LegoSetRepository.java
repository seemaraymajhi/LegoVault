package be.kdg.legoproject.repository;

import be.kdg.legoproject.domain.LegoSet;

import java.util.List;
import java.util.UUID;
import java.util.Optional;

// Data access layer contract for LEGO sets.
// Today the data comes from memory (InMemoryLegoSetRepository).
// Later a database version can implement this same interface,
// and the service will not need to change.
public interface LegoSetRepository {

    // Returns all stored LEGO sets.
    List<LegoSet> getAll();

    // Stores a new LEGO set.
    void add(LegoSet legoSet);

    // Returns the LEGO set with the given id, or an empty Optional.
    Optional<LegoSet> findById(UUID id);

    // Returns the sets that use the given LEGO piece (many-to-many).
    List<LegoSet> findByLegoPieceId(Integer legoPieceId);

    // Returns the sets of the given theme (one-to-many).
    List<LegoSet> findByThemeId(Integer themeId);

    // Deletes the LEGO set with the given id and all its links to pieces.
    void delete(UUID id);
}
