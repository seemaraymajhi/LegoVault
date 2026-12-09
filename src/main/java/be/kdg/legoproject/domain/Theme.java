package be.kdg.legoproject.domain;

import jakarta.persistence.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

// DOMAIN: plain data class with no Spring or console code.
// JPA entity (week 9): Hibernate maps it to the table "themes".
@Entity
@Table(name = "themes")
public class Theme {

    private static final Logger log =
            LoggerFactory.getLogger(Theme.class);

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 10)
    private String ageRange;

    private String description;

    // Inverse side of LegoSet.theme (one-to-many).
    @OneToMany(mappedBy = "theme")
    private List<LegoSet> legoSets = new ArrayList<>();

    // Needed by JPA: it creates an empty object first and then fills the fields.
    protected Theme() {
    }

    public Theme(String name, String ageRange, String description) {
        this.name = name;
        this.ageRange = ageRange;
        this.description = description;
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

    public String getAgeRange() {
        return ageRange;
    }

    public String getDescription() {
        return description;
    }

    public List<LegoSet> getLegoSets() {
        return legoSets;
    }

    public void addLegoSet(LegoSet legoSet) {
        // Maintain both sides: Theme knows its sets and each set knows its Theme.
        if (!legoSets.contains(legoSet)) {
            legoSets.add(legoSet);
            log.debug(
                    "Theme '{}' now has set '{}'",
                    name,
                    legoSet.getName()
            );
            legoSet.setTheme(this);
        }
    }

    public void removeLegoSet(LegoSet legoSet) {
        // The set no longer belongs to this theme.
        if (legoSets.remove(legoSet)) {
            log.debug(
                    "Theme '{}' no longer has set '{}'",
                    name,
                    legoSet.getName()
            );
            legoSet.setTheme(null);
        }
    }

    @Override
    public String toString() {
        return name + " (" + ageRange + ") - " + description;
    }
}
