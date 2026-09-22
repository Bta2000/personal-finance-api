package com.codewithbita.personalfinanceapi.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(name = "UserModel")
public class UserModel {
    // شخص

    @Getter
    @Setter
    @Schema(name = "UserModel.CreateUserModel")
    public static class CreateUserModel {

        private String firstName;
        // نام شخص

        private String lastName;
        // فامیلی شخص

        private String email;
        // ایمیل کاربر

        private String phoneNumber;
        // شماره تماس کاربر

        private String password;
        // پسورد کاربر
    }

    @Getter
    @Setter
    @Schema(name = "UserModel.ResponseModel")
    public static class ResponseModel {

        private Long id;
        // شناسه کاربر

        private String firstName;
        // نام شخص

        private String lastName;
        // فامیلی شخص

        private String email;
        // ایمیل کاربر

        private String phoneNumber;
        // شماره تماس کاربر

    }
}