package com.sg.flooring.service;

public class FlooringMasterDataValidationException  extends Exception {

    public FlooringMasterDataValidationException(String message) {
        super(message);
    }

    public FlooringMasterDataValidationException(String message,
                                                 Throwable cause) {
        super(message, cause);
    }
}
