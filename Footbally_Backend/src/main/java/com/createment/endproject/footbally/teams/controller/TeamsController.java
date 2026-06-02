package com.createment.endproject.footbally.teams.controller;

//import com.createment.endproject.footbally.players.entity.DTO.PlayerCreateDTO;
//import com.createment.endproject.footbally.players.entity.DTO.PlayerDTO;
//import com.createment.endproject.footbally.players.service.PlayerService;
import com.createment.endproject.footbally.players.exceptions.PlayerCouldNotDeleteException;
import com.createment.endproject.footbally.teams.Exceptions.TeamsCouldNotCreateException;
import com.createment.endproject.footbally.teams.Exceptions.TeamsCouldNotUpdateException;
import com.createment.endproject.footbally.teams.Exceptions.TeamsNotFoundException;
import com.createment.endproject.footbally.teams.entity.DTO.CreateTeamDTO;
import com.createment.endproject.footbally.teams.entity.DTO.TeamWithPlayerListDTO;
import com.createment.endproject.footbally.teams.entity.DTO.UpdateTeamDTO;
//import com.createment.endproject.footbally.teams.entity.Team;
import com.createment.endproject.footbally.teams.service.TeamsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/teams")
public class TeamsController {
    @Autowired
    private TeamsService teamsService;

    @GetMapping("/")
    public Page<TeamWithPlayerListDTO> getListOfTeams(@RequestParam(required = false, defaultValue = "1") Integer page,
                                                      @RequestParam(required = false, defaultValue = "10") Integer size){
        Page<TeamWithPlayerListDTO> teamList = teamsService.getTeams(page, size);
        if (teamList.isEmpty()) {
            throw new TeamsNotFoundException("No teams were found");
        }
        return teamList;
    }

    @PostMapping("/")
    public void addTeam(@RequestBody CreateTeamDTO createTeamDTO)  {
        try {
            teamsService.createTeam(createTeamDTO);
        } catch (TeamsCouldNotCreateException e) {
            throw new TeamsCouldNotCreateException("Could not create team");
        }

    }

    @GetMapping("/{id}")
    public TeamWithPlayerListDTO findTeam(@PathVariable Long id) {
        try {
            return teamsService.findTeamById(id);
        } catch (TeamsNotFoundException e) {
            throw new TeamsNotFoundException("Could not find team");
        }
    }

    @PutMapping("/{id}")
    public void updateTeams(@PathVariable Integer id, @RequestBody UpdateTeamDTO updateTeamDTO) {
        try {
            teamsService.UpdateTeam(id, updateTeamDTO); }
        catch (TeamsCouldNotUpdateException e) {
            throw new TeamsCouldNotUpdateException("This team could not be updated");
        }
    }

    @DeleteMapping("/{id}")
    public void deleteTeam (@PathVariable Long id) {
        try {
            teamsService.findTeamById(id);
        }
        catch (TeamsNotFoundException e) {
            throw new TeamsNotFoundException("This team could not be found");
        }
        try {
            teamsService.deleteTeamById(id);
        }
        catch (PlayerCouldNotDeleteException e) {
            throw new PlayerCouldNotDeleteException("The team could not be deleted");
        }
    }
}
