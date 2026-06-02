package com.createment.endproject.footbally.players.service;

import com.createment.endproject.footbally.players.entity.Player;
import com.createment.endproject.footbally.players.entity.DTOs.PlayerCreateDTO;
import com.createment.endproject.footbally.players.entity.DTOs.PlayerDTO;
import com.createment.endproject.footbally.players.entity.DTOs.PlayerUpdateDTO;
import com.createment.endproject.footbally.players.repository.PlayerRepository;
import com.createment.endproject.footbally.teams.entity.Team;
import com.createment.endproject.footbally.teams.repository.TeamsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class PlayerService {

    @Autowired
    private PlayerRepository playerRepository;

    @Autowired
    private TeamsRepository teamsRepository;

    public Page<PlayerDTO> getPlayers(int pageNumber, int pageSize) {
        PageRequest pageRequest = PageRequest.of(pageNumber, pageSize, Sort.by("fullName"));
        Page<Player> players = playerRepository.findAll(pageRequest);
        List<Player> playerList = players.getContent();
        List<PlayerDTO> playerDTOlist = PlayerDTO.toPlayerDTOList(playerList);
        return new PageImpl<>(playerDTOlist);
//        return (Page<PlayerDTO>) PlayerDTO.toPlayerDTOList((List<Player>) players);
    }

    public PlayerDTO getPlayer(int id) {
        Optional<Player> player = playerRepository.findById(id);
        if (player.isPresent()) {
            return PlayerDTO.toPlayerDTO(player.get());
        } else {
            return null;
        }
    }

    public void deletePlayer(int id) {
        playerRepository.deleteById(id);
    }

    public PlayerDTO createPlayer(PlayerCreateDTO playerCreateDTO) {
        Team team = teamsRepository.findById(Long.valueOf(playerCreateDTO.teamId())).get();
        Player player = playerCreateDTO.toDomain(team);
        player = playerRepository.save(player);
        return PlayerDTO.toPlayerDTO(player);
    }

    public PlayerDTO updatePlayer(int id, PlayerUpdateDTO playerUpdateDTO) {
        Team team = teamsRepository.findById(Long.valueOf(playerUpdateDTO.getTeamId())).get();
        Player player = playerUpdateDTO.toUpdatedPlayer(id, team);
        player = playerRepository.save(player);
        return PlayerDTO.toPlayerDTO(player);
    }
}
