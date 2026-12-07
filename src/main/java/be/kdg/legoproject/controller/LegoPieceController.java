package be.kdg.legoproject.controller;

import be.kdg.legoproject.domain.LegoPiece;
import be.kdg.legoproject.domain.Material;
import be.kdg.legoproject.service.LegoPieceService;
import be.kdg.legoproject.session.SessionHistory;
import be.kdg.legoproject.web.LegoPieceViewModel;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/legopieces")
public class LegoPieceController {

    private static final Logger log =
            LoggerFactory.getLogger(LegoPieceController.class);

    private final LegoPieceService legoPieceService;
    private final SessionHistory sessionHistory;

    public LegoPieceController(
            LegoPieceService legoPieceService,
            SessionHistory sessionHistory
    ) {
        this.legoPieceService = legoPieceService;
        this.sessionHistory = sessionHistory;
    }

    // Makes the material values available before every controller request.
    @ModelAttribute("materials")
    public Material[] materials() {
        return Material.values();
    }

    // GET /legopieces - display all LEGO pieces.
    @GetMapping
    public String showLegoPieces(Model model) {
        log.debug("GET /legopieces called");
        sessionHistory.addVisit("/legopieces");
        return renderLegoPieces("", "", model);
    }

    // GET /legopieces/search - both filters are optional.
    @GetMapping("/search")
    public String searchLegoPieces(
            @RequestParam(name = "name", required = false, defaultValue = "") String name,
            @RequestParam(name = "material", required = false, defaultValue = "") String material,
            Model model
    ) {
        log.debug("GET /legopieces/search called with name='{}', material='{}'",
                name, material);
        sessionHistory.addVisit("/legopieces/search");
        return renderLegoPieces(name, material, model);
    }

    // GET /legopieces/{id} - show one LEGO piece and the sets it is used in.
    @GetMapping("/{id}")
    public String showLegoPieceDetails(@PathVariable Integer id, Model model) {
        log.debug("GET /legopieces/{} called", id);
        sessionHistory.addVisit("/legopieces/" + id);

        Optional<LegoPiece> legoPiece = legoPieceService.getLegoPieceById(id);
        if (legoPiece.isEmpty()) {
            log.warn("LEGO piece with id {} not found; redirecting to /legopieces", id);
            return "redirect:/legopieces";
        }

        model.addAttribute("legoPiece", legoPiece.get());
        return "legopiecedetails";
    }

    // GET /legopieces/add - show an empty form.
    @GetMapping("/add")
    public String showAddLegoPieceForm(Model model) {
        log.debug("GET /legopieces/add called");
        sessionHistory.addVisit("/legopieces/add");
        model.addAttribute("legoPieceForm", new LegoPieceViewModel()
        );
        return "addlegopiece";
    }

    // POST /legopieces/add - save the new piece, then redirect (PRG).
    @PostMapping("/add")
    public String processAddLegoPiece(
            @Valid
            @ModelAttribute("legoPieceForm") LegoPieceViewModel form,
            BindingResult errors

    ) {
        if (errors.hasErrors()) {
            errors.getAllErrors()
                    .forEach(error -> log.warn("Validation error: {}", error)
                    );
            return "addlegopiece";
        }
        log.debug("POST /legopieces/add called with name='{}', color='{}', material={}",
                form.getName(), form.getColor(), form.getMaterial()
        );

        LegoPiece legoPiece = new LegoPiece(
                form.getName(),
                form.getColor(),
                form.getMaterial()
        );
        legoPieceService.addLegoPiece(legoPiece);

        log.info("LEGO piece '{}' added, redirecting to /legopieces", form.getName()
        );
        return "redirect:/legopieces";
    }

    // Shared helper: fills the model for legopieces.html.
    private String renderLegoPieces(String name, String material, Model model) {
        log.debug("Showing LEGO pieces with name substring '{}' and material '{}'",
                name, material);

        model.addAttribute("legoPieces", legoPieceService.searchLegoPieces(name, material)
        );
        model.addAttribute("name", name);
        model.addAttribute("material", material);

        return "legopieces";
    }

    // POST /legopieces/{id}/delete - delete the piece, then redirect (PRG).
    // POST, not GET: a link or a search engine must never delete data.
    @PostMapping("/{id}/delete")
    public String deleteLegoPiece(@PathVariable Integer id) {
        log.debug("POST /legopieces/{}/delete called", id);
        legoPieceService.deleteLegoPiece(id);
        return "redirect:/legopieces";
    }
}
