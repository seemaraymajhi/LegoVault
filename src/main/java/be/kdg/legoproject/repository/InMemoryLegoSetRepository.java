package be.kdg.legoproject.repository;

import be.kdg.legoproject.domain.LegoSet;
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
public class InMemoryLegoSetRepository implements LegoSetRepository {

    private static final Logger log =
            LoggerFactory.getLogger(InMemoryLegoSetRepository.class);


    @Override
    public List<LegoSet> getAll() {
        // This repository uses the seeded in-memory list instead of a database.
        log.debug(
                "Reading all LEGO sets from memory, count={}",
                DataFactory.legoSets.size()
        );
        return DataFactory.legoSets;
    }

    @Override
    public void add(LegoSet legoSet) {
        log.debug(
                "Adding LEGO set '{}' to memory",
                legoSet.getName()
        );
        DataFactory.legoSets.add(legoSet);
    }

    @Override
    public Optional<LegoSet> findById(UUID id) {
        log.debug("Looking up LEGO set with id {} in memory", id);
        return DataFactory.legoSets.stream()
                .filter(legoSet -> legoSet.getId().equals(id))
                .findFirst();
    }

    @Override
    public List<LegoSet> findByLegoPieceId(Integer legoPieceId) {
        log.debug("Finding LEGO sets with piece {} in memory", legoPieceId);
        // Keep the sets that contain a piece with this id.
        return DataFactory.legoSets.stream()
                .filter(legoSet -> legoSet.getLegoPieces().stream()
                        .anyMatch(legoPiece -> legoPiece.getId().equals(legoPieceId)))
                .toList();
    }

    @Override
    public List<LegoSet> findByThemeId(Integer themeId) {
        log.debug("Finding LEGO sets of theme {} in memory", themeId);
        return DataFactory.legoSets.stream()
                .filter(legoSet -> legoSet.getTheme() != null
                        && legoSet.getTheme().getId().equals(themeId))
                .toList();
    }

    @Override
    public void delete(UUID id) {
        findById(id).ifPresent(legoSet -> {
            log.debug("Deleting LEGO set '{}' from memory", legoSet.getName());
            // First remove the links (copy the list: we change it while looping).
            List.copyOf(legoSet.getLegoPieces()).forEach(legoSet::removeLegoPiece);
            if (legoSet.getTheme() != null) {
                legoSet.getTheme().removeLegoSet(legoSet);
            }
            DataFactory.legoSets.remove(legoSet);
        });
    }
}
