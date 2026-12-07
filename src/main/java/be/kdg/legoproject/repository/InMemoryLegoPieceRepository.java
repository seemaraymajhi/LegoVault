package be.kdg.legoproject.repository;

import be.kdg.legoproject.domain.LegoPiece;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;
import java.util.Optional;

// DATA ACCESS LAYER: in-memory implementation that reads the lists
// filled by DataFactory.
@Repository
@Profile("collections")
public class InMemoryLegoPieceRepository implements LegoPieceRepository {

    private static final Logger log =
            LoggerFactory.getLogger(InMemoryLegoPieceRepository.class);

    @Override
    public List<LegoPiece> getAll() {
        // This repository uses the seeded in-memory list instead of a database.
        log.debug(
                "Reading all LEGO pieces from memory, count={}",
                DataFactory.legoPieces.size()
        );
        return DataFactory.legoPieces;
    }

    @Override
    public void add(LegoPiece legoPiece) {
        log.debug(
                "Adding LEGO piece '{}' to memory",
                legoPiece.getName()
        );
        // Next id = highest existing id + 1 (like auto-increment in a database).
        int nextId = DataFactory.legoPieces.stream()
                .mapToInt(LegoPiece::getId)
                .max()
                .orElse(0) + 1;
        legoPiece.setId(nextId);
        DataFactory.legoPieces.add(legoPiece);
    }

    @Override
    public Optional<LegoPiece> findById(Integer id) {
        log.debug("Looking up LEGO piece with id {} in memory", id);
        return DataFactory.legoPieces.stream()
                .filter(legoPiece -> legoPiece.getId().equals(id))
                .findFirst();
    }

    @Override
    public List<LegoPiece> findByLegoSetId(UUID legoSetId) {
        log.debug("Finding LEGO pieces of set {} in memory", legoSetId);
        // Keep the pieces that are used in a set with this id.
        return DataFactory.legoPieces.stream()
                .filter(legoPiece -> legoPiece.getLegoSets().stream()
                        .anyMatch(legoSet -> legoSet.getId().equals(legoSetId)))
                .toList();
    }

    @Override
    public void delete(Integer id) {
        findById(id).ifPresent(legoPiece -> {
            log.debug("Deleting LEGO piece '{}' from memory", legoPiece.getName());
            // First remove the links (copy the list: we change it while looping).
            List.copyOf(legoPiece.getLegoSets()).forEach(legoPiece::removeLegoSet);
            DataFactory.legoPieces.remove(legoPiece);
        });
    }
}
