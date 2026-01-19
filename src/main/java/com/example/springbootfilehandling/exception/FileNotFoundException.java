package com.example.springbootfilehandling.exception;

public class FileNotFoundException extends RuntimeException
{
    public FileNotFoundException(String message)
    {
        super(message);
    }
}
