package com.codewithbita.personalfinanceapi.enums;


public enum MessageCode {

    // for general validate
    USER_NOT_FOUND,
    CATEGORY_NOT_FOUND,

    // for user
    FIRST_NAME_REQUIRED,
    LAST_NAME_REQUIRED,
    EMAIL_REQUIRED,
    PASSWORD_REQUIRED,
    EMAIL_NOT_VALID,
    PASSWORD_TOO_SHORT,

    // for Category
    CATEGORY_NAME_REQUIRED,
    CATEGORY_TYPE_REQUIRED,
    CATEGORY_USER_REQUIRED

}