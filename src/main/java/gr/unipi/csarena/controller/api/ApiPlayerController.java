package gr.unipi.csarena.controller.api;

import gr.unipi.csarena.dto.PlayerSearchCriteria;
import gr.unipi.csarena.dto.PlayerSearchResponse;
import gr.unipi.csarena.service.PlayerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/")
public class ApiPlayerController {

    private final PlayerService playerService;

    public ApiPlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    @GetMapping("/players")
    public ResponseEntity<PlayerSearchResponse> search(@ModelAttribute PlayerSearchCriteria criteria) {
        return ResponseEntity.ok(playerService.search(criteria));
    }
}
