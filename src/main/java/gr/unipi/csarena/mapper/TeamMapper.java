package gr.unipi.csarena.mapper;

import gr.unipi.csarena.dto.TeamDto;
import gr.unipi.csarena.dto.TeamSaveRequest;
import gr.unipi.csarena.model.Team;
import org.springframework.stereotype.Component;

@Component
public class TeamMapper {

    public TeamDto toDto(Team team) {
        if (team == null) return null;
        return new TeamDto(team.getId(), team.getName());
    }

    public TeamSaveRequest toSaveRequest(Team team) {
        if (team == null) return null;
        return new TeamSaveRequest(team.getId(), team.getName());
    }
}
