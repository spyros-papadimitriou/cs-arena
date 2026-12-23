package gr.unipi.csarena.controller;

import gr.unipi.csarena.dto.PlayerSearchCriteria;
import gr.unipi.csarena.dto.PlayerSearchResponse;
import gr.unipi.csarena.service.PlayerService;
import gr.unipi.csarena.service.PositionService;
import gr.unipi.csarena.service.TeamService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class PlayerController {

    private final PlayerService playerService;
    private final TeamService teamService;
    private final PositionService positionService;

    public PlayerController(PlayerService playerService, TeamService teamService, PositionService positionService) {
        this.playerService = playerService;
        this.teamService = teamService;
        this.positionService = positionService;
    }

    @GetMapping("/players")
    public String showPlayers(Model model, @ModelAttribute("criteria") PlayerSearchCriteria criteria) {
        PlayerSearchResponse response = playerService.search(criteria);

        model.addAttribute("criteria", criteria);
        model.addAttribute("players", response.getPlayers());
        model.addAttribute("pagination", response.getPagination());
        model.addAttribute("teams", teamService.getAllTeams());
        model.addAttribute("positions", positionService.getAllPositions());

        return "players";
    }
}
