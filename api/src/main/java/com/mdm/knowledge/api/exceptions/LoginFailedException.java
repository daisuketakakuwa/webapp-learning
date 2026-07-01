package com.mdm.knowledge.api.exceptions;

import org.springframework.http.HttpStatus;

public class LoginFailedException extends BusinessException {

    public LoginFailedException() {
        super("メールアドレスまたはパスワードが正しくありません。", HttpStatus.BAD_REQUEST);
    }
}
