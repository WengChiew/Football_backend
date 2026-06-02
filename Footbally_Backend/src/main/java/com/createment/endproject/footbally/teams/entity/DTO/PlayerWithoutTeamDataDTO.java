package com.createment.endproject.footbally.teams.entity.DTO;

import com.createment.endproject.footbally.images.entity.FileData;
import com.createment.endproject.footbally.players.entity.Player;

import java.util.List;
import java.util.stream.Collectors;

public record PlayerWithoutTeamDataDTO(Integer id, String fullName, String dateofbirth, String nationality, String fieldPosition,
                                       Integer minutesPlayed, Integer appearances, Integer goals,
                                       FileData image) {

    public static PlayerWithoutTeamDataDTO toPlayerWithoutTeamDataDTO(Player player) {
        if(player.getImage() != null) {
            return new PlayerWithoutTeamDataDTO(player.getId(), player.getFullName(), player.getDateOfBirth(),
                    player.getNationality(), player.getFieldPosition(),
                    player.getMinutesPlayed(), player.getAppearances(), player.getGoals(),
                    player.getImage());
        } else {
            return new PlayerWithoutTeamDataDTO(player.getId(), player.getFullName(), player.getDateOfBirth(),
                    player.getNationality(), player.getFieldPosition(),
                    player.getMinutesPlayed(), player.getAppearances(), player.getGoals(),
                    null);
        }
    }

    public static List<PlayerWithoutTeamDataDTO> toPlayerWithoutTeamDataDTOList(List<Player> players) {
        return players
                .stream()
                .map(PlayerWithoutTeamDataDTO::toPlayerWithoutTeamDataDTO)
                .collect(Collectors.toList());
    }
}
