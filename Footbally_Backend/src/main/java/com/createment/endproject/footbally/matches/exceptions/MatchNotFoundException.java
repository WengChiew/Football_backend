package com.createment.endproject.footbally.matches.exceptions;

public class MatchNotFoundException extends RuntimeException {

    public MatchNotFoundException(String message) {
        super(message);
    }
}