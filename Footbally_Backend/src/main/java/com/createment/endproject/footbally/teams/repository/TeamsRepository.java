package com.createment.endproject.footbally.teams.repository;

import com.createment.endproject.footbally.teams.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeamsRepository extends JpaRepository<Team, Long> {
}
