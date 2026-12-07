package be.kdg.legoproject.domain;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

// DOMAIN: plain data class with no Spring or console code.
public class LegoSet {

    private static final Logger log =
            LoggerFactory.getLogger(LegoSet.class);

    private final UUID id;
    private final String name;
    private final int pieceCount;
    private final double price;
    private final LocalDate releaseDate;
    private final Difficulty difficulty;
    private final boolean retired;
    private final String imageUrl;
    private Theme theme;
    private final List<LegoPiece> legoPieces = new ArrayList<>();

    public LegoSet(String name, int pieceCount, double price, LocalDate releaseDate,
                   Difficulty difficulty, boolean retired, String imageUrl) {
        // New set: generate a fresh id.
        this(UUID.randomUUID(), name, pieceCount, price, releaseDate,
                difficulty, retired, imageUrl);
    }

    public LegoSet(UUID id, String name, int pieceCount, double price, LocalDate releaseDate,
                   Difficulty difficulty, boolean retired, String imageUrl) {
        // Existing set (e.g. loaded from the database): keep its id.
        this.id = id;
        this.name = name;
        this.pieceCount = pieceCount;
        this.price = price;
        this.releaseDate = releaseDate;
        this.difficulty = difficulty;
        this.retired = retired;
        this.imageUrl = imageUrl;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPieceCount() {
        return pieceCount;
    }

    public double getPrice() {
        return price;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public boolean isRetired() {
        return retired;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public Theme getTheme() {
        return theme;
    }

    void setTheme(Theme theme) {
        // Package-private: Theme.addLegoSet controls this relationship.
        this.theme = theme;
    }

    public List<LegoPiece> getLegoPieces() {
        return legoPieces;
    }

    public void addLegoPiece(LegoPiece legoPiece) {
        // Update both sides of the many-to-many relationship. contains()
        // prevents the two add methods from calling each other forever.
        if (!legoPieces.contains(legoPiece)) {
            legoPieces.add(legoPiece);
            log.debug(
                    "LEGO set '{}' now contains piece '{}'",
                    name,
                    legoPiece.getName()
            );
            legoPiece.addLegoSet(this);
        }
    }

    public void removeLegoPiece(LegoPiece legoPiece) {
        // Remove both sides of the many-to-many link. remove() returns false
        // the second time, which stops the two methods calling each other.
        if (legoPieces.remove(legoPiece)) {
            log.debug(
                    "LEGO set '{}' no longer contains piece '{}'",
                    name,
                    legoPiece.getName()
            );
            legoPiece.removeLegoSet(this);
        }
    }

    @Override
    public String toString() {
        return name + " [" + pieceCount + " pieces, EUR " + price + ", "
                + difficulty + (retired ? ", retired" : "") + "]";
    }
}
