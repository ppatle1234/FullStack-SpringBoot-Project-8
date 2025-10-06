package com.fullstack.exception;

public class RecordNoFoundException extends RuntimeException {
    public RecordNoFoundException(String message)
    {
        super(message);
    }
}
