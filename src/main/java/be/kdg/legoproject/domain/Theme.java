package be.kdg.legoproject.domain;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

// DOMAIN: plain data class with no Spring or console code.
public class Theme {

    private static final Logger log =
            LoggerFactory.getLogger(Theme.class);

    private Integer id;
    private final String name;
    private final String ageRange;
    private final String description;


    private final List<LegoSet> legoSets = new ArrayList<>();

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
