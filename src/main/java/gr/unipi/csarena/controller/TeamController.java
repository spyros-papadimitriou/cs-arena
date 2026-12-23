package gr.unipi.csarena.controller;

import gr.unipi.csarena.dto.TeamDto;
import gr.unipi.csarena.dto.TeamSaveRequest;
import gr.unipi.csarena.service.TeamService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class TeamController {

    private final TeamService teamService;

    public TeamController(TeamService teamService) {
        this.teamService = teamService;
    }

    @GetMapping("/teams")
    public String getAllTeams(Model model) {
        model.addAttribute("teams", teamService.getAllTeams());
        return "teams";
    }

    @PostMapping("/teams/save")
    public String save(@ModelAttribute TeamSaveRequest request, RedirectAttributes redirectAttributes) {
        TeamDto team = teamService.save(request);
        redirectAttributes.addFlashAttribute("success", "Team '" + team.name() + "' saved successfully!");

        return "redirect:/teams";
    }

    @GetMapping("/teams/new")
    public String createForm(Model model) {
        model.addAttribute("request", new TeamSaveRequest());
        return "team-form";
    }

    @GetMapping("/teams/{id}/edit")
    public String updateForm(Model model, @PathVariable Integer id) {
        model.addAttribute("request", teamService.findByIdForEdit(id));
        return "team-form";
    }

    @PostMapping("/teams/{id}/delete")
    public String deleteTeam(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        TeamDto team = teamService.delete(id);
        redirectAttributes.addFlashAttribute("success", "Team '" + team.name() + "' deleted successfully!");
        return "redirect:/teams";
    }
}
