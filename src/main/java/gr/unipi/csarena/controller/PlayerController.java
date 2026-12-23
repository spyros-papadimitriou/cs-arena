package gr.unipi.csarena.controller;

import gr.unipi.csarena.dto.PlayerDto;
import gr.unipi.csarena.service.PlayerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PlayerController {

    private final PlayerService playerService;

    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    @GetMapping("/players")
    public ResponseEntity<List<PlayerDto>> showPlayers() {
        return ResponseEntity.ok(playerService.getAllPlayers());
    }
}
