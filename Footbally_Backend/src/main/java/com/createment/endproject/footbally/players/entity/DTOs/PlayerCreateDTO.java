package com.createment.endproject.footbally.players.entity.DTOs;

import com.createment.endproject.footbally.players.entity.Player;
import com.createment.endproject.footbally.teams.entity.Team;
import com.createment.endproject.footbally.teams.repository.TeamsRepository;
import org.springframework.beans.factory.annotation.Autowired;

public final class PlayerCreateDTO {
    private final String fullName;
    private final String dob;
    private final String nationality;
    private final String fieldPosition;
    private final Integer teamId;

    public PlayerCreateDTO(String fullName, String dob, String nationality, String fieldPosition, Integer teamId) {
        this.fullName = fullName;
        this.dob = dob;
        this.nationality = nationality;
        this.fieldPosition = fieldPosition;
        this.teamId = teamId;
    }

    public Player toDomain(Team team) {
        return new Player(fullName, dob, nationality, team);
    }

    public String fullName() {
        return fullName;
    }

    public String dob() {
        return dob;
    }

    public String nationality() {
        return nationality;
    }

    public Integer teamId() {
        return teamId;
    }

    public String getFieldPosition() {
        return fieldPosition;
    }
}
