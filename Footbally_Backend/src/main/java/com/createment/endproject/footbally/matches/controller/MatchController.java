package com.createment.endproject.footbally.matches.controller;

import com.createment.endproject.footbally.matches.entity.DTO.CreateMatchDTO;
import com.createment.endproject.footbally.matches.entity.DTO.MatchDTO;
import com.createment.endproject.footbally.matches.entity.DTO.UpdateMatchDTO;
import com.createment.endproject.footbally.matches.exceptions.MatchCouldNotCreateException;
import com.createment.endproject.footbally.matches.exceptions.MatchCouldNotDeleteException;
import com.createment.endproject.footbally.matches.exceptions.MatchNotFoundException;
import com.createment.endproject.footbally.matches.service.MatchService;
import com.createment.endproject.footbally.players.entity.DTOs.PlayerCreateDTO;
import com.createment.endproject.footbally.players.entity.DTOs.PlayerDTO;
import com.createment.endproject.footbally.players.entity.DTOs.PlayerUpdateDTO;
import com.createment.endproject.footbally.players.exceptions.PlayerCouldNotCreateException;
import com.createment.endproject.footbally.players.exceptions.PlayerCouldNotDeleteException;
import com.createment.endproject.footbally.players.exceptions.PlayerNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/matches")
public class MatchController {

    @Autowired
    private MatchService matchService;



    @GetMapping("/")
    public Page<MatchDTO> getListOfMatches(@RequestParam(required = false, defaultValue = "0") Integer page, @RequestParam(required = false, defaultValue = "10") Integer size) {
        Page<MatchDTO> matchPage = matchService.getMatches(page, size);
        if (matchPage.isEmpty()) {
            throw new MatchNotFoundException("No matches were found");
        }
        return matchPage;
    }

    @GetMapping("/{id}")
    public MatchDTO findMatch (@PathVariable Integer id) {
        MatchDTO match = matchService.getMatchById(id);
        if (match == null) {
            throw new MatchNotFoundException("This match could not be found");
        } return match;
    }

    @PostMapping("")
    public void addMatch (@RequestBody CreateMatchDTO createMatchDTO)  {
        try {
            matchService.createMatch(createMatchDTO);
        } catch (MatchCouldNotCreateException e) {
            throw new MatchCouldNotCreateException("Could not create match");
        }
    }

    @DeleteMapping("/{id}")
    public void deleteMatch (@PathVariable Integer id) {
        MatchDTO matchToBeDeleted = matchService.getMatchById(id);
        if (matchToBeDeleted==null) {
            throw new MatchNotFoundException("This match could not be found");
        }
        try {
            matchService.deleteMatch(id);
        } catch(MatchCouldNotDeleteException e) {
            throw new MatchCouldNotDeleteException("The match could not be deleted");
        }

    }

    @PutMapping("/{id}")
    public void updateMatch(@PathVariable Integer id, @RequestBody UpdateMatchDTO match) {
        try {
            matchService.updateMatch(id, match);
        } catch(MatchCouldNotCreateException e) {
            throw new MatchCouldNotCreateException("Match could not be updated");
        }
    }



}
