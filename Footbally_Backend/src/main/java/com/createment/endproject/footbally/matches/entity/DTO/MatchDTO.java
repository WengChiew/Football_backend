package com.createment.endproject.footbally.matches.entity.DTO;

import com.createment.endproject.footbally.matches.entity.Match;
import com.createment.endproject.footbally.teams.entity.DTO.TeamDTO;

import java.util.List;

public record MatchDTO(Integer id, String date, Integer attendance, TeamDTO homeTeam, TeamDTO awayTeam,
                       String referee, Integer gameWeek, Integer homeGoalCount, Integer awayGoalCount,
                       String homeGoalTimings, String awayGoalTimings, Integer homeCornerCount,
                       Integer awayCornerCount, Integer homeYellowCards, Integer homeRedCards,
                       Integer awayYellowCards, Integer awayRedCards, Integer homeShotsOnTarget,
                       Integer awayShotsOnTarget, Integer homeFouls, Integer awayFouls,
                       Integer homePossession, Integer awayPossession, String stadiumName){

    public static MatchDTO toDTO(Match match) {
        if(match.getAwayTeam() == null && match.getHomeTeam() == null){
            return new MatchDTO(
                    match.getId(), match.getDate_GMT(), match.getAttendance(),
                    null, null,
                    match.getReferee(), match.getGameWeek(), match.getHomeTeamGoalCount(),
                    match.getAwayTeamGoalCount(), match.getHomeTeamGoalTimings(), match.getAwayTeamGoalTimings(),
                    match.getHomeTeamCornerCount(), match.getAwayTeamCornerCount(), match.getHomeTeamYellowCards(),
                    match.getHomeTeamRedCards(), match.getAwayTeamYellowCards(), match.getAwayTeamRedCards(),
                    match.getHomeTeamShotsOnTarget(), match.getAwayTeamShotsOnTarget(), match.getHomeTeamFouls(),
                    match.getAwayTeamFouls(), match.getHomeTeamPossession(), match.getAwayTeamPossession(),
                    match.getStadiumName()
            );
        } else if(match.getAwayTeam() == null){
            return new MatchDTO(
                    match.getId(), match.getDate_GMT(), match.getAttendance(),
                    match.getHomeTeam().toDTO(), null,
                    match.getReferee(), match.getGameWeek(), match.getHomeTeamGoalCount(),
                    match.getAwayTeamGoalCount(), match.getHomeTeamGoalTimings(), match.getAwayTeamGoalTimings(),
                    match.getHomeTeamCornerCount(), match.getAwayTeamCornerCount(), match.getHomeTeamYellowCards(),
                    match.getHomeTeamRedCards(), match.getAwayTeamYellowCards(), match.getAwayTeamRedCards(),
                    match.getHomeTeamShotsOnTarget(), match.getAwayTeamShotsOnTarget(), match.getHomeTeamFouls(),
                    match.getAwayTeamFouls(), match.getHomeTeamPossession(), match.getAwayTeamPossession(),
                    match.getStadiumName()
            );
        } else if (match.getHomeTeam()==null) {
            return new MatchDTO(
                    match.getId(), match.getDate_GMT(), match.getAttendance(),
                    null, match.getAwayTeam().toDTO(),
                    match.getReferee(), match.getGameWeek(), match.getHomeTeamGoalCount(),
                    match.getAwayTeamGoalCount(), match.getHomeTeamGoalTimings(), match.getAwayTeamGoalTimings(),
                    match.getHomeTeamCornerCount(), match.getAwayTeamCornerCount(), match.getHomeTeamYellowCards(),
                    match.getHomeTeamRedCards(), match.getAwayTeamYellowCards(), match.getAwayTeamRedCards(),
                    match.getHomeTeamShotsOnTarget(), match.getAwayTeamShotsOnTarget(), match.getHomeTeamFouls(),
                    match.getAwayTeamFouls(), match.getHomeTeamPossession(), match.getAwayTeamPossession(),
                    match.getStadiumName()
            );
        } else{
            return new MatchDTO(
                    match.getId(), match.getDate_GMT(), match.getAttendance(),
                    match.getHomeTeam().toDTO(), match.getAwayTeam().toDTO(),
                    match.getReferee(), match.getGameWeek(), match.getHomeTeamGoalCount(),
                    match.getAwayTeamGoalCount(), match.getHomeTeamGoalTimings(), match.getAwayTeamGoalTimings(),
                    match.getHomeTeamCornerCount(), match.getAwayTeamCornerCount(), match.getHomeTeamYellowCards(),
                    match.getHomeTeamRedCards(), match.getAwayTeamYellowCards(), match.getAwayTeamRedCards(),
                    match.getHomeTeamShotsOnTarget(), match.getAwayTeamShotsOnTarget(), match.getHomeTeamFouls(),
                    match.getAwayTeamFouls(), match.getHomeTeamPossession(), match.getAwayTeamPossession(),
                    match.getStadiumName()
            );
        }

    }

    public static List<MatchDTO> toDTOList(List<Match> matches) {
        return matches.stream().map(MatchDTO::toDTO).toList();
    }
}
