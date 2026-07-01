package com.mdm.knowledge.api.dto;

import java.util.List;

public record ApiErrorResponse(String message, List<ErrorReason> reasons) {

    public ApiErrorResponse(String message) {
        this(message, List.of());
    }
}
