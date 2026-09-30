package com.codewithbita.personalfinanceapi.exception;

import com.codewithbita.personalfinanceapi.enums.MessageCode;

public class UserNotFoundException extends RuntimeException {
    
    private final String messageCode;
    
    public UserNotFoundException(MessageCode messageCode) {
        this.messageCode = String.valueOf(messageCode);
    }

    public String getMessageCode() {
        return messageCode;
    }
}