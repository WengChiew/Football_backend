package com.createment.endproject.footbally.teams.controller;

import com.createment.endproject.footbally.teams.Exceptions.TeamsCouldNotCreateException;
import com.createment.endproject.footbally.teams.Exceptions.TeamsCouldNotDeleteException;
import com.createment.endproject.footbally.teams.Exceptions.TeamsNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class TeamsExceptionHandler {

    @ExceptionHandler(TeamsNotFoundException.class)
    public ResponseEntity<String> teamNotFoundException(TeamsNotFoundException e){
        return new ResponseEntity<String>(e.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(TeamsCouldNotCreateException.class)
    public ResponseEntity<String> teamNotCreatedException(TeamsCouldNotCreateException e) {
        return new ResponseEntity<String>(e.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(TeamsCouldNotDeleteException.class)
    public ResponseEntity<String> teamNotDeletedException(TeamsCouldNotDeleteException e) {
        return new ResponseEntity<String>(e.getMessage(), HttpStatus.BAD_REQUEST);
    }


}
