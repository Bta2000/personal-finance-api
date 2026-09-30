package com.codewithbita.personalfinanceapi.exception;

import com.codewithbita.personalfinanceapi.exception.errorModel.ErrorResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private final MessageSource messageSource;

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleArgumentNotValidException(
            MethodArgumentNotValidException exception) {

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(exception.getBody());
    }

    @ExceptionHandler(BindingException.class)
    public ResponseEntity<?> handleBindingException(
            BindingException exception) {


        List<String> messagesFa = new ArrayList<>();
        List<String> messagesEn = new ArrayList<>();

        exception.getMessageCodes().forEach(code -> {

            String messageFa = messageSource.getMessage(
                    code.name(),
                    null,
                    Locale.forLanguageTag("fa")
            );

            messagesFa.add(messageFa);

            String messageEn = messageSource.getMessage(
                    code.name(),
                    null,
                    Locale.ENGLISH
            );

            messagesEn.add(messageEn);

        });

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(messagesFa, messagesEn));
    }


    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<?> handleUserNotFoundException(
            UserNotFoundException exception) {

        String messageFa = messageSource.getMessage(
                exception.getMessageCode(),
                null,
                Locale.forLanguageTag("fa")
        );

        String messageEn = messageSource.getMessage(
                exception.getMessageCode(),
                null,
                Locale.ENGLISH
        );

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(Collections.singletonList(messageFa), Collections.singletonList(messageEn)));
    }
}