package com.createment.endproject.footbally.players.controller;

import com.createment.endproject.footbally.players.exceptions.PlayerCouldNotCreateException;
import com.createment.endproject.footbally.players.exceptions.PlayerCouldNotDeleteException;
import com.createment.endproject.footbally.players.exceptions.PlayerNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class PlayerExceptionHandler {

    @ExceptionHandler(PlayerNotFoundException.class)
    public ResponseEntity<String> playerNotFoundException(PlayerNotFoundException e){
        return new ResponseEntity<String>(e.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(PlayerCouldNotCreateException.class)
    public ResponseEntity<String> playerNotCreatedException(PlayerCouldNotCreateException e) {
        return new ResponseEntity<String>(e.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(PlayerCouldNotDeleteException.class)
    public ResponseEntity<String> playerNotDeletedException(PlayerCouldNotDeleteException e) {
        return new ResponseEntity<String>(e.getMessage(), HttpStatus.BAD_REQUEST);
    }


}
