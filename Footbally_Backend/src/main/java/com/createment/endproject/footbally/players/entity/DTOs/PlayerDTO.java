package com.createment.endproject.footbally.players.entity.DTOs;

import com.createment.endproject.footbally.images.entity.FileData;
import com.createment.endproject.footbally.players.entity.Player;
import com.createment.endproject.footbally.teams.entity.DTO.TeamDTO;

import java.util.List;
import java.util.stream.Collectors;

import static com.createment.endproject.footbally.teams.entity.DTO.TeamDTO.toTeamDTO;

public record PlayerDTO(Integer id, String fullName, String dateofbirth, String nationality, String fieldPosition,
                        Integer minutesPlayed, Integer appearances, Integer goals,
                        TeamDTO teamDTO, FileData imagePath) {

    public static PlayerDTO toPlayerDTO(Player player) {
        if(player.getImage() != null) {
            return new PlayerDTO(player.getId(), player.getFullName(), player.getDateOfBirth(),
                    player.getNationality(), player.getFieldPosition(),
                    player.getMinutesPlayed(), player.getAppearances(), player.getGoals(),
                    toTeamDTO(player.getTeam()), player.getImage());
        } else {
            return new PlayerDTO(player.getId(), player.getFullName(), player.getDateOfBirth(),
                    player.getNationality(), player.getFieldPosition(),
                    player.getMinutesPlayed(), player.getAppearances(), player.getGoals(),
                    toTeamDTO(player.getTeam()), null);
        }
    }

    public static List<PlayerDTO> toPlayerDTOList(List<Player> players) {
        return players
                .stream()
                .map(PlayerDTO::toPlayerDTO)
                .collect(Collectors.toList());
    }
}
