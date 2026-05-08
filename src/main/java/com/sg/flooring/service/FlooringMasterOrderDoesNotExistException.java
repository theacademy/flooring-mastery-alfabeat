package com.sg.flooring.service;

public class FlooringMasterOrderDoesNotExistException extends Exception {

    public FlooringMasterOrderDoesNotExistException(String message) {
        super(message);
    }

    public FlooringMasterOrderDoesNotExistException(String message,
                                           Throwable cause) {
        super(message, cause);
    }
}