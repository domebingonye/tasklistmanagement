package com.activeedgesolution.tasklistmanagement.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public enum ResponseCode {
    SUCCESS("00", "SUCCESS"),
    FAILURE("01", "FAILURE");

    @Getter
    private String code;

    @Getter
    private String message;
}
