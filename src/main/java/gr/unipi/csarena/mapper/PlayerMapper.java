package gr.unipi.csarena.mapper;

import gr.unipi.csarena.dto.PlayerDto;
import gr.unipi.csarena.model.Player;
import org.springframework.stereotype.Component;

@Component
public class PlayerMapper {

    private final TeamMapper teamMapper;
    private final PositionMapper positionMapper;

    public PlayerMapper(TeamMapper teamMapper, PositionMapper positionMapper) {
        this.teamMapper = teamMapper;
        this.positionMapper = positionMapper;
    }

    public PlayerDto toDto(Player player) {
        if (player == null) return null;
        return new PlayerDto(
                player.getGivenName(),
                player.getFamilyName(),
                teamMapper.toDto(player.getTeam()),
                positionMapper.toDto(player.getPosition()));
    }
}
