package com.createment.endproject.footbally.players.controller;

import com.createment.endproject.footbally.players.entity.DTOs.PlayerCreateDTO;
import com.createment.endproject.footbally.players.entity.DTOs.PlayerDTO;
import com.createment.endproject.footbally.players.entity.DTOs.PlayerUpdateDTO;
import com.createment.endproject.footbally.players.exceptions.PlayerCouldNotCreateException;
import com.createment.endproject.footbally.players.exceptions.PlayerCouldNotDeleteException;
import com.createment.endproject.footbally.players.exceptions.PlayerNotFoundException;
import com.createment.endproject.footbally.players.service.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController

@CrossOrigin(origins = "http://localhost:4200")

public class PlayerController {

    @Autowired
    private PlayerService playerService;

    @GetMapping("/players")
    public Page<PlayerDTO> getListOfPlayers(@RequestParam (required = false, defaultValue = "0") Integer page, @RequestParam(required = false, defaultValue = "10") Integer size){
        Page<PlayerDTO> playerList = playerService.getPlayers(page, size);
        if (playerList.isEmpty()) {
            throw new PlayerNotFoundException("No players were found");
        }
        return playerList;
    }

    @PostMapping("/players")
    public PlayerDTO addPlayer (@RequestBody PlayerCreateDTO player)  {
        try {
            return playerService.createPlayer(player);
        } catch (PlayerCouldNotCreateException e) {
            throw new PlayerCouldNotCreateException("Could not create player");
        }

    }

    @GetMapping("/players/{id}")
    public PlayerDTO findPlayer (@PathVariable Integer id) {
        PlayerDTO player = playerService.getPlayer(id);
        if (player.equals(null)) {
            throw new PlayerNotFoundException("This player could not be found");
        } return player;
    }

    @DeleteMapping("/players/{id}")
    public void deletePlayer (@PathVariable Integer id) {
        PlayerDTO playerToBeDeleted = playerService.getPlayer(id);
        if (playerToBeDeleted.equals(null)) {
            throw new PlayerNotFoundException("This player could not be found");
        }
        try {
            playerService.deletePlayer(id);
        } catch(PlayerCouldNotDeleteException e) {
            throw new PlayerCouldNotDeleteException("The player could not be deleted");
        }

    }

    @PutMapping("/players/{id}")
    public PlayerDTO updatePlayer(@PathVariable Integer id, @RequestBody PlayerUpdateDTO player) {
        try {
            return playerService.updatePlayer(id, player);
        } catch(PlayerCouldNotCreateException e) {
            throw new PlayerNotFoundException("Player could not be updated");
        }
    }
}
