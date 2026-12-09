package be.kdg.legoproject.domain;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// DOMAIN: plain data class with no Spring or console code.
// JPA entity (week 9): Hibernate maps it to the table "lego_pieces".
@Entity
@Table(name = "lego_pieces")
public class LegoPiece {

    private static final Logger log =
            LoggerFactory.getLogger(LegoPiece.class);

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 50)
    private String color;

    // STRING stores 'PLASTIC' instead of the position number 0.
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Material material;

    // Inverse side of LegoSet.legoPieces (many-to-many).
    @ManyToMany(mappedBy = "legoPieces")
    private List<LegoSet> legoSets = new ArrayList<>();

    // Needed by JPA: it creates an empty object first and then fills the fields.
    protected LegoPiece() {
    }

    public LegoPiece(String name, String color, Material material) {
        this.name = name;
        this.color = color;
        this.material = material;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public Material getMaterial() {
        return material;
    }

    public List<LegoSet> getLegoSets() {
        return legoSets;
    }

    public void addLegoSet(LegoSet legoSet) {
        // Update both sides of the many-to-many relationship. contains()
        // prevents the two add methods from calling each other forever.
        if (!legoSets.contains(legoSet)) {
            legoSets.add(legoSet);
            log.debug(
                    "LEGO piece '{}' is now used in set '{}'",
                    name,
                    legoSet.getName()
            );
            legoSet.addLegoPiece(this);
        }
    }

    public void removeLegoSet(LegoSet legoSet) {
        // Remove both sides of the many-to-many link (see LegoSet.removeLegoPiece).
        if (legoSets.remove(legoSet)) {
            log.debug(
                    "LEGO piece '{}' is no longer used in set '{}'",
                    name,
                    legoSet.getName()
            );
            legoSet.removeLegoPiece(this);
        }
    }

    @Override
    public String toString() {
        return name + " (" + color + ", " + material + ")";
    }
}
