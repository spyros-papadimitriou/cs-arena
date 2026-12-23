package gr.unipi.csarena.service;

import gr.unipi.csarena.dto.PlayerDto;
import gr.unipi.csarena.dto.PlayerSearchCriteria;
import gr.unipi.csarena.dto.PlayerSearchResponse;
import gr.unipi.csarena.mapper.PaginationMapper;
import gr.unipi.csarena.mapper.PlayerMapper;
import gr.unipi.csarena.model.Player;
import gr.unipi.csarena.repository.PlayerRepository;
import gr.unipi.csarena.specification.PlayerSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerService {

    private final PlayerRepository playerRepository;
    private final PlayerMapper playerMapper;
    private final PaginationMapper paginationMapper;

    public PlayerService(PlayerRepository playerRepository, PlayerMapper playerMapper, PaginationMapper paginationMapper) {
        this.playerRepository = playerRepository;
        this.playerMapper = playerMapper;
        this.paginationMapper = paginationMapper;
    }

    public List<PlayerDto> getAllPlayers() {
        return playerRepository.findAllPlayers()
                .stream()
                .map(playerMapper::toDto)
                .toList();
    }

    public PlayerSearchResponse search(PlayerSearchCriteria criteria) {
        PlayerSearchResponse response = new PlayerSearchResponse();

        Specification<Player> specification = PlayerSpecification.createSpecification(criteria);
        Page<Player> playerPage = playerRepository.findAll(specification, PageRequest.of(criteria.getPage() - 1, criteria.getSize()));
        List<Player> players = playerPage.getContent();

        response.setPlayers(players.stream()
                .map(playerMapper::toDto)
                .toList());
        response.setPagination(paginationMapper.toPagination(playerPage));

        return response;
    }
}
