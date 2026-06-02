package com.createment.endproject.footbally.teams.entity.DTO;

import com.createment.endproject.footbally.images.entity.FileData;
import com.createment.endproject.footbally.players.entity.DTOs.PlayerDTO;
import com.createment.endproject.footbally.teams.entity.Team;

import java.util.List;

public record TeamDTO(Integer id, String name, Integer yearOfFormation, String stadiumName, String stadiumCity, FileData image) {

    public static TeamDTO toTeamDTO(Team team){
        if (team != null) {
            if(team.getImage() != null) {
                return new TeamDTO(team.getId(), team.getName(), team.getFormationYear(), team.getStadiumName(), team.getStadiumCity(), team.getImage());
            } else {
                return new TeamDTO(team.getId(), team.getName(), team.getFormationYear(), team.getStadiumName(), team.getStadiumCity(), null);
            }
        } else{
            return new TeamDTO(null, null, null, null ,null ,null);
        }
    }


}
