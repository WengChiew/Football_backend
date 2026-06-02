package com.createment.endproject.footbally.players.entity.DTOs;

import com.createment.endproject.footbally.images.entity.FileData;
import com.createment.endproject.footbally.players.entity.Player;
import com.createment.endproject.footbally.teams.entity.Team;
import com.createment.endproject.footbally.teams.repository.TeamsRepository;
import org.springframework.beans.factory.annotation.Autowired;

public final class PlayerUpdateDTO {
    private final String fullName;
    private final String dob;
    private final String nationality;
    private final String fieldPosition;
    private final Integer minutesPlayed;
    private final Integer appearances;
    private final Integer goals;
    private final Integer teamId;
    private final FileData image;

    public PlayerUpdateDTO(String fullName, String dob, String nationality, String fieldPosition,
                           Integer minutesPlayed, Integer appearances, Integer goals,
                           Integer teamId, FileData imagePath) {
        this.fullName = fullName;
        this.dob = dob;
        this.nationality = nationality;
        this.fieldPosition = fieldPosition;
        this.minutesPlayed = minutesPlayed;
        this.appearances = appearances;
        this.goals = goals;
        this.teamId = teamId;
        this.image = imagePath;
    }

    public Player toUpdatedPlayer(int id, Team team) {
        return new Player(id, fullName, dob, nationality, fieldPosition,
                minutesPlayed, appearances, goals, team, image);
    }

    public Integer getTeamId() {
        return teamId;
    }

}
