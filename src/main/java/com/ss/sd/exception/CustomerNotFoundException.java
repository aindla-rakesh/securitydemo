package com.ss.sd.exception;

public class CustomerNotFoundException  extends  RuntimeException{
    public CustomerNotFoundException(String message) {
        super(message);
    }
}

