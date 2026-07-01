package com.mdm.knowledge.api.exceptions;

import org.springframework.http.HttpStatus;

public class UnauthorizedException extends BusinessException {

    public UnauthorizedException() {
        super("認証情報が不正です。", HttpStatus.UNAUTHORIZED);
    }
}
