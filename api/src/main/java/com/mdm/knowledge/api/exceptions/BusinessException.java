package com.mdm.knowledge.api.exceptions;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;

import com.mdm.knowledge.api.dto.ErrorReason;

public class BusinessException extends RuntimeException {

    private final HttpStatus responseStatus;
    private final List<ErrorReason> reasons = new ArrayList<>();

    public BusinessException(String message, HttpStatus responseStatus) {
        super(message);
        this.responseStatus = responseStatus;
    }

    public BusinessException(String message, HttpStatus responseStatus, List<ErrorReason> reasons) {
        super(message);
        this.responseStatus = responseStatus;
        this.reasons.addAll(reasons);
    }

    public HttpStatus getResponseStatus() {
        return responseStatus;
    }

    public List<ErrorReason> getReasons() {
        return reasons;
    }
}
