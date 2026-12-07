package be.kdg.legoproject.web;

import be.kdg.legoproject.domain.Difficulty;
import jakarta.validation.constraints.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Holds what the user typed in the "Add LEGO Set" form.
// Spring creates it with the empty constructor and fills it using the setters.
public class LegoSetViewModel {

    private static final Logger log =
            LoggerFactory.getLogger(LegoSetViewModel.class);

    @NotBlank(message = "{legoset.name.notBlank}")
    @Size(max = 100, message = "{legoset.name.size}")
    private String name;

    @NotNull(message = "{legoset.pieceCount.notNull}")
    @Positive(message = "{legoset.pieceCount.positive}")
    @Max(value = 20000, message = "{legoset.pieceCount.max}")
    private Integer pieceCount;

    @NotNull(message = "{legoset.price.notNull}")
    @Positive(message = "{legoset.price.positive}")
    private Double price;

    // The date picker sends text like "2021-11-01"; this tells Spring how to read it.
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @NotNull(message = "{legoset.releaseDate.notNull}")
    @PastOrPresent(message = "{legoset.releaseDate.pastOrPresent}")
    private LocalDate releaseDate;

    @NotNull(message = "{legoset.difficulty.notNull}")
    private Difficulty difficulty;
    private boolean retired;

    @NotBlank(message = "{legoset.imageUrl.notBlank}")
    @Pattern(regexp = "https?://.+", message = "{legoset.imageUrl.pattern}")
    private String imageUrl;

    // The ids of the chosen LEGO pieces (for the many-to-many links).
    // One checkbox per piece; every ticked checkbox adds its id to this list.
    @NotEmpty(message = "{legoset.pieceIds.notEmpty}")
    private List<Integer> pieceIds = new ArrayList<>();

    public LegoSetViewModel() {
        log.debug("Created a LegoSetViewModel backing object");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getPieceCount() {
        return pieceCount;
    }

    public void setPieceCount(Integer pieceCount) {
        this.pieceCount = pieceCount;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public boolean isRetired() {
        return retired;
    }

    public void setRetired(boolean retired) {
        this.retired = retired;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public List<Integer> getPieceIds() {
        return pieceIds;
    }

    public void setPieceIds(List<Integer> pieceIds) {
        this.pieceIds = pieceIds;
    }
}
