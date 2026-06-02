package com.createment.endproject.footbally.matches.entity;

import com.createment.endproject.footbally.teams.entity.Team;
import jakarta.persistence.*;

@Entity
@Table(name = "matches")
public class Match {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String date_GMT;
    private Integer attendance;
    @ManyToOne(cascade = CascadeType.DETACH)
    @JoinColumn(name="home_team_id")
    private Team homeTeam;
    @ManyToOne(cascade = CascadeType.DETACH)
    @JoinColumn(name="away_team_id")
    private Team awayTeam;
    private String referee;
    private Integer gameWeek;
    //private Double homePrematchPPG;
    //private Double awayPrematchPPG;
    //private Double homePPG;
    //private Double awayPPG;
    private Integer homeTeamGoalCount;
    private Integer awayTeamGoalCount;
    private String homeTeamGoalTimings;
    private String awayTeamGoalTimings;
    private Integer homeTeamCornerCount;
    private Integer awayTeamCornerCount;
    private Integer homeTeamYellowCards;
    private Integer homeTeamRedCards;
    private Integer awayTeamYellowCards;
    private Integer awayTeamRedCards;
    private Integer homeTeamShotsOnTarget;
    private Integer awayTeamShotsOnTarget;
    private Integer homeTeamFouls;
    private Integer awayTeamFouls;
    private Integer homeTeamPossession;
    private Integer awayTeamPossession;
    //private Double averageGoalsPerMatchPreMatch;
    //private Double oddsHomeTeamWin;
    //private Double oddsDraw;
    //private Double oddsAwayTeamWin;
    private String stadiumName;


    public Match(Integer id, String date_GMT, Integer attendance, Team homeTeam, Team awayTeam, String referee, Integer gameWeek, Integer homeGoalCount, Integer awayGoalCount, String homeGoalTimings, String awayGoalTimings, Integer homeCornerCount, Integer awayCornerCount, Integer homeYellowCards, Integer homeRedCards, Integer awayYellowCards, Integer awayRedCards, Integer homeShotsOnTarget, Integer awayShotsOnTarget, Integer homeFouls, Integer awayFouls, Integer homePossession, Integer awayPossession, String stadiumName) {
        this.id = id;
        this.date_GMT = date_GMT;
        this.attendance = attendance;
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.referee = referee;
        this.gameWeek = gameWeek;
        this.homeTeamGoalCount = homeGoalCount;
        this.awayTeamGoalCount = awayGoalCount;
        this.homeTeamGoalTimings = homeGoalTimings;
        this.awayTeamGoalTimings = awayGoalTimings;
        this.homeTeamCornerCount = homeCornerCount;
        this.awayTeamCornerCount = awayCornerCount;
        this.homeTeamYellowCards = homeYellowCards;
        this.homeTeamRedCards = homeRedCards;
        this.awayTeamYellowCards = awayYellowCards;
        this.awayTeamRedCards = awayRedCards;
        this.homeTeamShotsOnTarget = homeShotsOnTarget;
        this.awayTeamShotsOnTarget = awayShotsOnTarget;
        this.homeTeamFouls = homeFouls;
        this.awayTeamFouls = awayFouls;
        this.homeTeamPossession = homePossession;
        this.awayTeamPossession = awayPossession;
        this.stadiumName = stadiumName;
    }
    public Match(String date_GMT, Integer attendance, Team homeTeam, Team awayTeam, String referee, Integer gameWeek, Integer homeGoalCount, Integer awayGoalCount, String homeGoalTimings, String awayGoalTimings, Integer homeCornerCount, Integer awayCornerCount, Integer homeYellowCards, Integer homeRedCards, Integer awayYellowCards, Integer awayRedCards, Integer homeShotsOnTarget, Integer awayShotsOnTarget, Integer homeFouls, Integer awayFouls, Integer homePossession, Integer awayPossession, String stadiumName) {
        this.date_GMT = date_GMT;
        this.attendance = attendance;
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.referee = referee;
        this.gameWeek = gameWeek;
        this.homeTeamGoalCount = homeGoalCount;
        this.awayTeamGoalCount = awayGoalCount;
        this.homeTeamGoalTimings = homeGoalTimings;
        this.awayTeamGoalTimings = awayGoalTimings;
        this.homeTeamCornerCount = homeCornerCount;
        this.awayTeamCornerCount = awayCornerCount;
        this.homeTeamYellowCards = homeYellowCards;
        this.homeTeamRedCards = homeRedCards;
        this.awayTeamYellowCards = awayYellowCards;
        this.awayTeamRedCards = awayRedCards;
        this.homeTeamShotsOnTarget = homeShotsOnTarget;
        this.awayTeamShotsOnTarget = awayShotsOnTarget;
        this.homeTeamFouls = homeFouls;
        this.awayTeamFouls = awayFouls;
        this.homeTeamPossession = homePossession;
        this.awayTeamPossession = awayPossession;
        this.stadiumName = stadiumName;
    }

    public Match(){}


    public Integer getId() {
        return id;
    }

    public String getDate_GMT() {
        return date_GMT;
    }

    public Integer getAttendance() {
        return attendance;
    }

    public Team getHomeTeam() {
        return homeTeam;
    }

    public Team getAwayTeam() {
        return awayTeam;
    }

    public String getReferee() {
        return referee;
    }

    public Integer getGameWeek() {
        return gameWeek;
    }

    public Integer getHomeTeamGoalCount() {
        return homeTeamGoalCount;
    }

    public Integer getAwayTeamGoalCount() {
        return awayTeamGoalCount;
    }

    public String getHomeTeamGoalTimings() {
        return homeTeamGoalTimings;
    }

    public String getAwayTeamGoalTimings() {
        return awayTeamGoalTimings;
    }

    public Integer getHomeTeamCornerCount() {
        return homeTeamCornerCount;
    }

    public Integer getAwayTeamCornerCount() {
        return awayTeamCornerCount;
    }

    public Integer getHomeTeamYellowCards() {
        return homeTeamYellowCards;
    }

    public Integer getHomeTeamRedCards() {
        return homeTeamRedCards;
    }

    public Integer getAwayTeamYellowCards() {
        return awayTeamYellowCards;
    }

    public Integer getAwayTeamRedCards() {
        return awayTeamRedCards;
    }

    public Integer getHomeTeamShotsOnTarget() {
        return homeTeamShotsOnTarget;
    }

    public Integer getAwayTeamShotsOnTarget() {
        return awayTeamShotsOnTarget;
    }

    public Integer getHomeTeamFouls() {
        return homeTeamFouls;
    }

    public Integer getAwayTeamFouls() {
        return awayTeamFouls;
    }

    public Integer getHomeTeamPossession() {
        return homeTeamPossession;
    }

    public Integer getAwayTeamPossession() {
        return awayTeamPossession;
    }

    public String getStadiumName() {
        return stadiumName;
    }
}
