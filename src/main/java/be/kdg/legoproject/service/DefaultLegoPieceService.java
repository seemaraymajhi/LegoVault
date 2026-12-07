package be.kdg.legoproject.service;

import be.kdg.legoproject.domain.LegoPiece;
import be.kdg.legoproject.repository.LegoPieceRepository;
import be.kdg.legoproject.repository.LegoSetRepository;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

// BUSINESS LAYER: applies LEGO piece filtering and business rules,
// using the repository to retrieve the data.

@Service
public class DefaultLegoPieceService implements LegoPieceService {

    private static final Logger log =
            LoggerFactory.getLogger(DefaultLegoPieceService.class);

    private final LegoPieceRepository legoPieceRepository;
    private final LegoSetRepository legoSetRepository;

    public DefaultLegoPieceService(
            LegoPieceRepository legoPieceRepository,
            LegoSetRepository legoSetRepository
    ) {
        // Spring injects the repository implementations marked with @Repository.
        this.legoPieceRepository = legoPieceRepository;
        this.legoSetRepository = legoSetRepository;
    }

    @Override
    public List<LegoPiece> getAllLegoPieces() {
        return legoPieceRepository.getAll();
    }

    @Override
    public List<LegoPiece> searchLegoPieces(String name, String material) {

        log.debug(
                "Searching LEGO pieces with name='{}', material='{}'",
                name,
                material
        );

        return legoPieceRepository.getAll()
                .stream()
                // A blank name skips this filter; otherwise compare without
                // caring about uppercase/lowercase letters.
                .filter(piece ->
                        name.isBlank()
                                || piece.getName()
                                .toLowerCase()
                                .contains(name.toLowerCase()))
                // Material must match completely (for example, PLASTIC).
                // A blank material skips this filter as well.
                .filter(piece ->
                        material.isBlank()
                                || piece.getMaterial()
                                .name()
                                .equalsIgnoreCase(material))
                .toList();
    }

    // Stores a new LEGO piece through the repository.
    // The service doesn't save anything itself;
    // it passes the piece to the data layer.
    @Override
    public void addLegoPiece(LegoPiece legoPiece) {

        log.debug(
                "Adding LEGO piece '{}'",
                legoPiece.getName()
        );

        legoPieceRepository.add(legoPiece);
    }

    @Override
    public Optional<LegoPiece> getLegoPieceById(Integer id) {
        log.debug("Looking up LEGO piece with id {}", id);
        Optional<LegoPiece> legoPiece = legoPieceRepository.findById(id);
        // Load the sets this piece is used in (from the cross table in the
        // jdbc profile). addLegoSet uses contains(), so no duplicates.
        legoPiece.ifPresent(piece -> legoSetRepository.findByLegoPieceId(piece.getId())
                .forEach(piece::addLegoSet));
        return legoPiece;
    }

    @Override
    public void deleteLegoPiece(Integer id) {
        log.info("Deleting LEGO piece with id {}", id);
        legoPieceRepository.delete(id);
    }
}
