package com.rahbek;
public class InvalidRomanNumeralException extends RuntimeException{
    public InvalidRomanNumeralException(String message) { 
        super(message);
    }

    public InvalidRomanNumeralException(String message, Throwable cause) { 
        super(message, cause); 
    }
    
}
