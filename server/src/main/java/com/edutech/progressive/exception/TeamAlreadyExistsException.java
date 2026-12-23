package com.edutech.progressive.exception;

public class TeamAlreadyExistsException extends RuntimeException{
    public TeamAlreadyExistsException(String msg){
        super(msg);
    }
}