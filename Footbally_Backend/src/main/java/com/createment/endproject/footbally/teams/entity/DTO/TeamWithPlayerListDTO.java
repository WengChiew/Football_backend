package com.createment.endproject.footbally.teams.entity.DTO;

import com.createment.endproject.footbally.images.entity.FileData;
import com.createment.endproject.footbally.players.entity.DTOs.PlayerDTO;
import com.createment.endproject.footbally.teams.entity.Team;

import java.util.List;

import static com.createment.endproject.footbally.players.entity.DTOs.PlayerDTO.toPlayerDTOList;
import static com.createment.endproject.footbally.teams.entity.DTO.PlayerWithoutTeamDataDTO.toPlayerWithoutTeamDataDTOList;

public record TeamWithPlayerListDTO(Integer id, String name, Integer yearOfFormation, String stadiumName, String stadiumCity, FileData image, List<PlayerWithoutTeamDataDTO> playerList) {

    public static TeamWithPlayerListDTO toTeamWithPlayerListDTO(Team team){
        return new TeamWithPlayerListDTO(team.getId(),team.getName(),team.getFormationYear(),team.getStadiumName(),team.getStadiumCity(),team.getImage(),toPlayerWithoutTeamDataDTOList(team.getPlayers()));
    }

}
