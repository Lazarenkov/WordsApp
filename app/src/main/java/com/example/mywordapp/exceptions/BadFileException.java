package com.example.mywordapp.exceptions;

public class BadFileException extends RuntimeException {
    public BadFileException(String message) {
        super(message);
    }
}