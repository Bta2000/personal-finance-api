package com.codewithbita.personalfinanceapi.exception.errorModel;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class ErrorResponse {

    @JsonProperty("message_fa")
    private List<String> messageFa;
    // عنوان فارسی خطا

    @JsonProperty("message_en")
    private List<String> messageEn;
    // عنوان انگلیسی خطا
}