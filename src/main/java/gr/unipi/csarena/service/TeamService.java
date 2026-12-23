package gr.unipi.csarena.service;

import gr.unipi.csarena.dto.TeamDto;
import gr.unipi.csarena.dto.TeamSaveRequest;
import gr.unipi.csarena.exception.TeamNotFoundException;
import gr.unipi.csarena.mapper.TeamMapper;
import gr.unipi.csarena.model.Team;
import gr.unipi.csarena.repository.TeamRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeamService {

    private final TeamRepository teamRepository;
    private final TeamMapper teamMapper;

    public TeamService(TeamRepository teamRepository, TeamMapper teamMapper) {
        this.teamRepository = teamRepository;
        this.teamMapper = teamMapper;
    }

    public List<TeamDto> getAllTeams() {
        return teamRepository.findAll().stream()
                .map(team -> teamMapper.toDto(team))
                .toList();
    }

    public TeamSaveRequest findByIdForEdit(Integer id) {
        return teamMapper.toSaveRequest(teamRepository.findById(id).orElseThrow(() -> new TeamNotFoundException("Team not found")));
    }

    public TeamDto save(TeamSaveRequest request) {
        Team team = request.getId() == null ? new Team() : teamRepository.findById(request.getId()).orElseThrow(() -> new TeamNotFoundException("Team not found"));
        team.setName(request.getName());
        return teamMapper.toDto(teamRepository.save(team));
    }

    public TeamDto delete(Integer id) {
        Team team = teamRepository.findById(id).orElseThrow(() -> new TeamNotFoundException("Team not found"));
        teamRepository.deleteById(id);

        return teamMapper.toDto(team);
    }
}
