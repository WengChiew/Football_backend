package com.createment.endproject.footbally.teams.entity.DTO;

import com.createment.endproject.footbally.images.entity.FileData;

public record UpdateTeamDTO(String name, Integer yearOfFormation, String stadiumName, String stadiumCity, FileData image) {
}
