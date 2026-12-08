package be.kdg.legoproject.domain;

import jakarta.persistence.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

// DOMAIN: plain data class with no Spring or console code.
// JPA entity (week 9): Hibernate maps it to the table "lego_sets".
@Entity
@Table(name = "lego_sets")
public class LegoSet {

    private static final Logger log =
            LoggerFactory.getLogger(LegoSet.class);

    // No @GeneratedValue: the UUID is created in Java (see the constructor).
    @Id
    private UUID id;

    @Column(nullable = false, length = 100)
    private String name;

    private int pieceCount;
    private double price;
    private LocalDate releaseDate;

    // STRING stores 'EXPERT' instead of the position number 3.
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Difficulty difficulty;

    private boolean retired;
    private String imageUrl;

    // Owning side of the one-to-many with Theme: lego_sets has the FK theme_id.
    @ManyToOne
    @JoinColumn(name = "theme_id")
    private Theme theme;

    // Owning side of the many-to-many with LegoPiece: the cross table.
    // No cascade REMOVE: deleting a set must not delete its pieces.
    @ManyToMany
    @JoinTable(name = "lego_set_pieces",
            joinColumns = @JoinColumn(name = "lego_set_id"),
            inverseJoinColumns = @JoinColumn(name = "lego_piece_id"))
    private List<LegoPiece> legoPieces = new ArrayList<>();

    // Needed by JPA: it creates an empty object first and then fills the fields.
    protected LegoSet() {
    }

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
