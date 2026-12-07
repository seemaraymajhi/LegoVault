package be.kdg.legoproject.service;

import be.kdg.legoproject.domain.LegoPiece;
import be.kdg.legoproject.domain.LegoSet;
import be.kdg.legoproject.repository.LegoPieceRepository;
import be.kdg.legoproject.repository.LegoSetRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

// BUSINESS LAYER: applies LEGO set filtering and business rules,
// using the repositories to retrieve and store the data.
@Service
public class DefaultLegoSetService implements LegoSetService {

    private static final Logger log =
            LoggerFactory.getLogger(DefaultLegoSetService.class);

    private final LegoSetRepository legoSetRepository;
    private final LegoPieceRepository legoPieceRepository;

    public DefaultLegoSetService(
            LegoSetRepository legoSetRepository,
            LegoPieceRepository legoPieceRepository
    ) {
        // Spring injects the repository implementations marked with @Repository.
        this.legoSetRepository = legoSetRepository;
        this.legoPieceRepository = legoPieceRepository;
    }

    @Override
    public List<LegoSet> getAllLegoSets() {
        return legoSetRepository.getAll();
    }

    @Override
    public List<LegoSet> getLegoSetsWithMinimumPieces(
            int minimumPieces
    ) {
        log.debug("Filtering LEGO sets with minimum piece count {} pieces",
                minimumPieces
        );

        // Stream through all sets, keep matching sets, and collect a new list.
        return legoSetRepository.getAll()
                .stream()
                .filter(legoSet -> legoSet.getPieceCount() >= minimumPieces)
                .toList();
    }

    @Override
    public Optional<LegoSet> getLegoSetById(UUID id) {
        log.debug("Looking up LEGO set with id {}", id);

        Optional<LegoSet> legoSet = legoSetRepository.findById(id);
        // Load the related pieces (from the cross table in the jdbc profile).
        // addLegoPiece uses contains(), so pieces already linked in memory
        // are not added twice.
        legoSet.ifPresent(set -> legoPieceRepository.findByLegoSetId(set.getId())
                .forEach(set::addLegoPiece));
        return legoSet;
    }

    @Override
    public void addLegoSet(
            LegoSet legoSet,
            List<Integer> pieceIds
    ) {
        // 1. Find every chosen piece; fail clearly if an id doesn't exist.
        List<LegoPiece> selectedPieces = pieceIds.stream()
                .map(id -> legoPieceRepository.findById(id)
                        .orElseThrow(() -> new IllegalArgumentException(
                                "Unknown LEGO piece id: " + id)))
                .toList();

        log.debug("Adding LEGO set '{}' with {} related piece(s)",
                legoSet.getName(),
                selectedPieces.size());

        // 2. Link set and pieces (also updates each piece's list of sets).
        selectedPieces.forEach(legoSet::addLegoPiece);

        // 3. Save the new set (the jdbc version also saves the links).
        legoSetRepository.add(legoSet);
    }

    @Override
    public void deleteLegoSet(UUID id) {
        log.info("Deleting LEGO set with id {}", id);
        legoSetRepository.delete(id);
    }
}
