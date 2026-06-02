package com.createment.endproject.footbally.teams.service;

import com.createment.endproject.footbally.players.entity.Player;
import com.createment.endproject.footbally.teams.entity.DTO.CreateTeamDTO;
import com.createment.endproject.footbally.teams.entity.DTO.TeamWithPlayerListDTO;
import com.createment.endproject.footbally.teams.entity.DTO.UpdateTeamDTO;
import com.createment.endproject.footbally.teams.entity.Team;
import com.createment.endproject.footbally.teams.repository.TeamsRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static com.createment.endproject.footbally.teams.entity.DTO.TeamWithPlayerListDTO.toTeamWithPlayerListDTO;

@Service
public class TeamsService {
    private TeamsRepository teamsRepository;

    public TeamsService(TeamsRepository teamsRepository) {
        this.teamsRepository = teamsRepository;
    }

    public void createTeam(CreateTeamDTO createTeamDTO){
        teamsRepository.save(new Team(createTeamDTO.name(), createTeamDTO.yearOfFormation(), createTeamDTO.stadiumName(), createTeamDTO.stadiumCity(), createTeamDTO.image()));
    }
    public TeamWithPlayerListDTO findTeamById(Long teamId) {
        Team team = teamsRepository.findById(teamId).get();
//        TeamDTO teamDTO = new TeamDTO(team.getId(), team.getName(), team.getFormationYear(), team.getStadiumName(), team.getStadiumCity(), team.getLogo());
//        return teamDTO;
        TeamWithPlayerListDTO teamWithPlayerListDTO = toTeamWithPlayerListDTO(team);
        return teamWithPlayerListDTO;
    }
    public Page<TeamWithPlayerListDTO> getTeams(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        Page<Team> teams = teamsRepository.findAll(pageRequest);
        List<TeamWithPlayerListDTO> teamDTOs = teams.stream().map(team -> toTeamWithPlayerListDTO(team)).toList();
        return new PageImpl<>(teamDTOs);
    }
    public void UpdateTeam(Integer id, UpdateTeamDTO updateTeamDTO){
        teamsRepository.save(new Team(id, updateTeamDTO.name(), updateTeamDTO.yearOfFormation(), updateTeamDTO.stadiumName(), updateTeamDTO.stadiumCity(), updateTeamDTO.image()));
    }
    public void deleteTeamById(Long id) {
        teamsRepository.deleteById(id);
    }
}


