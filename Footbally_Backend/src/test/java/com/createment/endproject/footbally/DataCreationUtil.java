package com.createment.endproject.footbally;

import com.createment.endproject.footbally.matches.entity.DTO.CreateMatchDTO;
import com.createment.endproject.footbally.matches.entity.DTO.UpdateMatchDTO;
import com.createment.endproject.footbally.matches.entity.Match;
import com.createment.endproject.footbally.players.entity.DTOs.PlayerCreateDTO;
import com.createment.endproject.footbally.players.entity.DTOs.PlayerUpdateDTO;
import com.createment.endproject.footbally.players.entity.Player;
import com.createment.endproject.footbally.teams.entity.DTO.CreateTeamDTO;
import com.createment.endproject.footbally.teams.entity.DTO.PlayerWithoutTeamDataDTO;
import com.createment.endproject.footbally.teams.entity.DTO.TeamWithPlayerListDTO;
import com.createment.endproject.footbally.teams.entity.DTO.UpdateTeamDTO;
import com.createment.endproject.footbally.teams.entity.Team;

import java.util.ArrayList;
import java.util.List;

import static com.createment.endproject.footbally.teams.entity.DTO.PlayerWithoutTeamDataDTO.toPlayerWithoutTeamDataDTOList;

public class DataCreationUtil {

    public static Team createTeam() {
        return createTeam(1);
    }

    public static Team createTeam(Integer id) {
        return new Team(id, "Mock team",
                2023, "Mock Stadium", "Mock city", "mocklogo");
    }

    public static Team createTeam(Integer id, String name) {
        return new Team(id, name,
                2023, "Mock Stadium", "Mock city", "mocklogo");
    }

    public static Team updateTeam() {
        return new Team(1, "Updated Name",
                2023, "Mock Stadium", "Mock city", "mocklogo");
    }
    public static UpdateTeamDTO createUpdatedTeamDTO() {
        return new UpdateTeamDTO("Updated Name", 2023,
                "Mock Stadium", "Mock city","mocklogo");
    }
    public static List<PlayerWithoutTeamDataDTO> createPlayerList() {
        ArrayList<PlayerWithoutTeamDataDTO> players = new ArrayList<>();
        players.add(createPlayerWithoutTeamData());
        players.add(createPlayerWithoutTeamData());
        return players;
    }
    public static TeamWithPlayerListDTO createTeamWithPlayerList(){
        return new TeamWithPlayerListDTO(1,"team",2000,"stadium", "city","logopath", createPlayerList());
    }
    public static Player createPlayer() {
        return new Player(1, "Mock player", "1997-08-10", "Netherlands",
                "Midfielder", 200, 5, 2, createTeam(), null);
    }

    public static Player createUpdatedPlayer() {
        return new Player (1,"Updated player", "haha", "Netherlands", "Defense", 50, 2, 1, createTeam(), null);
    }

    public static PlayerCreateDTO createPlayerCreateDTO() {
        return new PlayerCreateDTO("Create player", "19970810",
                "England", "Keeper", 1);
    }

    public static PlayerUpdateDTO createUpdatePlayerDTO() {
        return new PlayerUpdateDTO("Updated player", "haha", "Netherlands", "Defense", 50, 2, 1, 1, null);
    }
    public static PlayerWithoutTeamDataDTO createPlayerWithoutTeamData() {
        return new PlayerWithoutTeamDataDTO(1, "Mock player", "1997-08-10", "Netherlands",
                "Midfielder", 200, 5, 2, "image");
    }



    public static Match createMatch() {
        return new Match(1,"Jan 01 2000 - 01:00pm",1000,
                createTeam(1,"mockTeam1"),createTeam(2,"mockTeam2"),"mockReferee",
                10,2,4,"10,20","30,40,50,55",
                2,3,6,4,7,
                5,20,30,9,11,
                40,30,"mockStadium");
    }

    public static Match updateMatch() {
        return new Match(1,"Dec 12 1999 - 01:00pm",1000,
                createTeam(1,"mockTeam1"),createTeam(2,"mockTeam2"),"mockReferee",
                10,2,4,"10,20","30,40,50,55",
                2,3,6,4,7,
                5,20,30,9,11,
                40,30,"mockStadium2");
    }

    public static UpdateMatchDTO createUpdatedMatchDTO() {
        return new UpdateMatchDTO("Dec 12 1999 - 01:00pm",1000,1,
                2,"mockReferee",10,
                2,4,"10,20","30,40,50,55",2,
                3,6,4,7,
                5,20,30,9,11,
                40,30,"mockStadium2");
    }

    public static CreateMatchDTO createCreateMatchDTO() {
        return new CreateMatchDTO("Jan 01 2000 - 01:00pm",1000,
                1,2,"mockReferee",
                10,2,4,"10,20","30,40,50,55",
                2,3,6,4,7,
                5,20,30,9,11,
                40,30,"mockStadium");
    }

    public static CreateTeamDTO createNewTeamDTO() {
        return new CreateTeamDTO("New team", 1999, "hoi", "hoi2", "hoilogo");
    }
}
