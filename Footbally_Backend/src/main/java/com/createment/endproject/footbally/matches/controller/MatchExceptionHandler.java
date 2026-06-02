package com.createment.endproject.footbally.matches.controller;

import com.createment.endproject.footbally.matches.exceptions.MatchCouldNotCreateException;
import com.createment.endproject.footbally.matches.exceptions.MatchCouldNotDeleteException;
import com.createment.endproject.footbally.matches.exceptions.MatchNotFoundException;
import com.createment.endproject.footbally.players.exceptions.PlayerCouldNotCreateException;
import com.createment.endproject.footbally.players.exceptions.PlayerCouldNotDeleteException;
import com.createment.endproject.footbally.players.exceptions.PlayerNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class MatchExceptionHandler {

    @ExceptionHandler(MatchNotFoundException.class)
    public ResponseEntity<String> matchNotFoundException(MatchNotFoundException e){
        return new ResponseEntity<String>(e.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MatchCouldNotCreateException.class)
    public ResponseEntity<String> matchNotCreatedException(MatchCouldNotCreateException e) {
        return new ResponseEntity<String>(e.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MatchCouldNotDeleteException.class)
    public ResponseEntity<String> matchNotDeletedException(MatchCouldNotDeleteException e) {
        return new ResponseEntity<String>(e.getMessage(), HttpStatus.BAD_REQUEST);
    }


}
