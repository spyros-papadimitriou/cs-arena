package gr.unipi.csarena.service;

import gr.unipi.csarena.dto.PlayerDto;
import gr.unipi.csarena.mapper.PlayerMapper;
import gr.unipi.csarena.repository.PlayerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerService {

    private final PlayerRepository playerRepository;
    private final PlayerMapper playerMapper;

    public PlayerService(PlayerRepository playerRepository, PlayerMapper playerMapper) {
        this.playerRepository = playerRepository;
        this.playerMapper = playerMapper;
    }

    public List<PlayerDto> getAllPlayers() {
        return playerRepository.findAllPlayers()
                .stream()
                .map(playerMapper::toDto)
                .toList();
    }
}
