package com.createment.endproject.footbally.teams.entity.DTO;

import com.createment.endproject.footbally.images.entity.FileData;
import com.createment.endproject.footbally.teams.entity.Team;

public record CreateTeamDTO(String name, Integer yearOfFormation, String stadiumName, String stadiumCity, FileData image) {

}
