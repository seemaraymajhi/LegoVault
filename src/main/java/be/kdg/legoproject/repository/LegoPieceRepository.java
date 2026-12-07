package be.kdg.legoproject.repository;

import be.kdg.legoproject.domain.LegoPiece;

import java.util.List;
import java.util.UUID;
import java.util.Optional;

// Data access layer contract for LEGO pieces.
// The service depends on this interface, not on the in-memory implementation.
public interface LegoPieceRepository {

    // Returns all stored LEGO pieces.
    List<LegoPiece> getAll();

    // Stores a new LEGO piece.
    void add(LegoPiece legoPiece);

    // Returns the LEGO piece with the given id, or an empty Optional.
    Optional<LegoPiece> findById(Integer id);

    // Returns the pieces used in the given LEGO set (many-to-many).
    List<LegoPiece> findByLegoSetId(UUID legoSetId);

    // Deletes the LEGO piece with the given id and all its links to sets.
    void delete(Integer id);
}
