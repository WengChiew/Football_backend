package com.createment.endproject.footbally.players.entity;

import com.createment.endproject.footbally.images.entity.FileData;
import com.createment.endproject.footbally.teams.entity.Team;
import jakarta.persistence.*;

@Entity
@Table(name = "players")
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String fullName;
    private String dateOfBirth;
    private String nationality;
    @ManyToOne(cascade = CascadeType.DETACH)
    @JoinColumn(name="team_id")
    protected Team team;
    private String fieldPosition;
    private Integer minutesPlayed;
    private Integer appearances;
    private Integer goals;
    @ManyToOne(cascade = CascadeType.DETACH)
    @JoinColumn(name="image_id")
    protected FileData image;



    public Player(Integer id, String fullName, String dateOfBirth, String nationality, String fieldPosition,
                  Integer minutesPlayed, Integer appearances, Integer goals, Team team, FileData imagePath) {
        this.id = id;
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.nationality = nationality;
        this.fieldPosition = fieldPosition;
        this.minutesPlayed = minutesPlayed;
        this.appearances = appearances;
        this.goals = goals;
        this.team = team;
        this.image = imagePath;
    }

    public Player(Integer id, String fullName, String dateOfBirth, String nationality, Team team) {
        this.id = id;
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.nationality = nationality;
        this.team = team;
    }

    public Player(String fullName, String dateOfBirth, String nationality, Team team) {
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.nationality = nationality;
        this.team = team;
    }

    public Player() {
    }

    public Integer getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public String getNationality() {
        return nationality;
    }

    public String getFieldPosition() {
        return fieldPosition;
    }

    public Integer getMinutesPlayed() {
        return minutesPlayed;
    }

    public Integer getAppearances() {
        return appearances;
    }

    public Integer getGoals() {
        return goals;
    }

    public Team getTeam() {
        if (team == null) {
            return null;
        }
        return team;
    }

    public FileData getImage() {
        return image;
    }
}
