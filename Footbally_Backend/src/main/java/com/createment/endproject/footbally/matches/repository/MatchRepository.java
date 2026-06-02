package com.createment.endproject.footbally.matches.repository;

import com.createment.endproject.footbally.matches.entity.Match;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface MatchRepository extends JpaRepository<Match, Long> {
    @Modifying
    @Query("UPDATE Match m SET m.homeTeam = null WHERE m.homeTeam.id = :teamId")
    void updateMatchesHomeTeamIdToNull( Integer teamId);
    @Modifying
    @Query("UPDATE Match m SET m.awayTeam = null WHERE m.awayTeam.id = :teamId")
    void updateMatchesAwayTeamIdToNull( Integer teamId);
}
