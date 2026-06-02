package com.createment.endproject.footbally.matches.service;

import com.createment.endproject.footbally.matches.entity.DTO.CreateMatchDTO;
import com.createment.endproject.footbally.matches.entity.DTO.MatchDTO;
import com.createment.endproject.footbally.matches.entity.DTO.UpdateMatchDTO;
import com.createment.endproject.footbally.matches.entity.Match;
import com.createment.endproject.footbally.matches.repository.MatchRepository;
import com.createment.endproject.footbally.players.entity.DTOs.PlayerDTO;
import com.createment.endproject.footbally.players.entity.Player;
import com.createment.endproject.footbally.teams.entity.Team;
import com.createment.endproject.footbally.teams.repository.TeamsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MatchService {

    @Autowired
    private MatchRepository matchRepository;
    @Autowired
    private TeamsRepository teamsRepository;

    public Page<MatchDTO> getMatches(int pageNumber, int pageSize){
        PageRequest pageRequest = PageRequest.of(pageNumber, pageSize);
        Page<Match> matches = matchRepository.findAll(pageRequest);
        List<MatchDTO> matchDTOs = MatchDTO.toDTOList(matches.getContent());
        return new PageImpl<>(matchDTOs);
    }

    public MatchDTO getMatchById(long id){
        Optional<Match> match = matchRepository.findById(id);
        if (match.isPresent()) {
            return MatchDTO.toDTO(match.get());
        } else {
            return null;
        }
    }

    public void createMatch(CreateMatchDTO createMatchDTO){
        Team homeTeam = teamsRepository.findById(Long.valueOf(createMatchDTO.homeTeamId())).get();
        Team awayTeam = teamsRepository.findById(Long.valueOf(createMatchDTO.awayTeamId())).get();
        Match match = createMatchDTO.toDomain(homeTeam,awayTeam);
        matchRepository.save(match);
    }

    public void updateMatch(int id, UpdateMatchDTO updateMatchDTO){
        Team homeTeam = teamsRepository.findById(Long.valueOf(updateMatchDTO.homeTeamId())).get();
        Team awayTeam = teamsRepository.findById(Long.valueOf(updateMatchDTO.awayTeamId())).get();
        Match match = updateMatchDTO.toUpdatedMatch(id, homeTeam,awayTeam);
        matchRepository.save(match);
    }

    public void deleteMatch(long id){
        matchRepository.deleteById(id);
    }



}
