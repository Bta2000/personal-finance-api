package com.codewithbita.personalfinanceapi.exception;

import com.codewithbita.personalfinanceapi.enums.MessageCode;

import java.util.ArrayList;
import java.util.List;

public class BindingException extends RuntimeException {

    private final List<MessageCode> messageCodes = new ArrayList<>();

    public void addMessageCode(MessageCode messageCode) {
        messageCodes.add(messageCode);
    }

    public List<MessageCode> getMessageCodes() {
        return messageCodes;
    }
}