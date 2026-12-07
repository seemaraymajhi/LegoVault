package be.kdg.legoproject.controller;

import be.kdg.legoproject.domain.Theme;
import be.kdg.legoproject.service.ThemeService;
import be.kdg.legoproject.session.SessionHistory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Optional;

@Controller
@RequestMapping("/themes")
public class ThemeController {

    private static final Logger log =
            LoggerFactory.getLogger(ThemeController.class);

    private final ThemeService themeService;
    private final SessionHistory sessionHistory;

    public ThemeController(
            ThemeService themeService,
            SessionHistory sessionHistory
    ) {
        this.themeService = themeService;
        this.sessionHistory = sessionHistory;
    }

    // GET /themes - display all themes.
    @GetMapping
    public String showThemes(Model model) {
        log.debug("GET /themes called");
        sessionHistory.addVisit("/themes");
        model.addAttribute("themes", themeService.getAllThemes()
        );
        return "themes";
    }

    // GET /themes/{id} - show one theme and a table of its LEGO sets.
    @GetMapping("/{id}")
    public String showThemeDetails(@PathVariable Integer id, Model model) {
        log.debug("GET /themes/{} called", id);
        sessionHistory.addVisit("/themes/" + id);

        Optional<Theme> theme = themeService.getThemeById(id);
        if (theme.isEmpty()) {
            log.warn("Theme with id {} not found; redirecting to /themes", id);
            return "redirect:/themes";
        }

        model.addAttribute("theme", theme.get()
        );
        return "themedetails";
    }
}
