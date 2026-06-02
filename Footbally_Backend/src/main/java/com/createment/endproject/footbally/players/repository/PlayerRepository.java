package com.createment.endproject.footbally.players.repository;

import com.createment.endproject.footbally.players.entity.Player;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PlayerRepository extends JpaRepository<Player, Integer> {

    @Modifying
    @Query("UPDATE Player p SET p.team = null WHERE p.team.id = :teamId")
    void updatePlayersTeamToNull(Integer teamId);
}
