package com.createment.endproject.footbally.matches.entity.DTO;

import com.createment.endproject.footbally.matches.entity.Match;
import com.createment.endproject.footbally.teams.entity.Team;

public record UpdateMatchDTO(String date, Integer attendance, Integer homeTeamId, Integer awayTeamId, String referee, Integer gameWeek, Integer homeGoalCount, Integer awayGoalCount, String homeGoalTimings, String awayGoalTimings, Integer homeCornerCount, Integer awayCornerCount, Integer homeYellowCards, Integer homeRedCards, Integer awayYellowCards, Integer awayRedCards, Integer homeShotsOnTarget, Integer awayShotsOnTarget, Integer homeFouls, Integer awayFouls, Integer homePossession, Integer awayPossession, String stadiumName) {

    public Match toUpdatedMatch(Integer id, Team homeTeam,Team awayTeam) {
        return new Match(
                id, date(), attendance(),
                homeTeam, awayTeam,
                referee(), gameWeek(), homeGoalCount(),
                awayGoalCount(), homeGoalTimings(), awayGoalTimings(),
                homeCornerCount(), awayCornerCount(), homeYellowCards(),
                homeRedCards(), awayYellowCards(), awayRedCards(),
                homeShotsOnTarget(), awayShotsOnTarget(), homeFouls(),
                awayFouls(), homePossession(), awayPossession(),
                stadiumName()
        );
    }
}
