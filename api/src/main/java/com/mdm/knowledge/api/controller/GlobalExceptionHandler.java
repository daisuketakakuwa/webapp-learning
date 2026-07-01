package com.mdm.knowledge.api.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.mdm.knowledge.api.dto.ApiErrorResponse;
import com.mdm.knowledge.api.dto.ErrorReason;
import com.mdm.knowledge.api.exceptions.BusinessException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiErrorResponse> handleBusinessException(BusinessException exception) {
        return ResponseEntity
                .status(exception.getResponseStatus())
                .body(new ApiErrorResponse(exception.getMessage(), exception.getReasons()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleValidationException(MethodArgumentNotValidException exception) {
        List<ErrorReason> reasons = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(this::toReason)
                .toList();

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ApiErrorResponse("入力値を確認してください。", reasons));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleUnexpectedException(Exception exception) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiErrorResponse("サーバー内部でエラーが発生しました。"));
    }

    private ErrorReason toReason(FieldError fieldError) {
        return new ErrorReason(fieldError.getField(), fieldError.getDefaultMessage());
    }
}
