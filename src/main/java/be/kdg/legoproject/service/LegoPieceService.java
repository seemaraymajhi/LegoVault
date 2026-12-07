package be.kdg.legoproject.service;

import be.kdg.legoproject.domain.LegoPiece;

import java.util.List;
import java.util.Optional;

// Business layer contract for LEGO pieces.
// The Presenter depends on this interface;
// Spring injects DefaultLegoPieceService.
public interface LegoPieceService {

    // Returns every LEGO piece.
    List<LegoPiece> getAllLegoPieces();

    // Both filters are optional: pass "" to skip one.
    // Example: ("brick", "") -> all pieces with "brick" in the name.
    // Example: ("", "METAL")  -> all metal pieces.
    List<LegoPiece> searchLegoPieces(String name, String material);

    // Stores a new LEGO piece.
    // Example: addLegoPiece(new LegoPiece
    // ("1x1 Round Plate", "Yellow", Material.PLASTIC))
    void addLegoPiece(LegoPiece legoPiece);

    // Returns the LEGO piece with the given id together with the sets
    // it is used in, or an empty Optional.
    Optional<LegoPiece> getLegoPieceById(Integer id);

    // Deletes the LEGO piece with the given id (and its links to sets).
    void deleteLegoPiece(Integer id);
}
