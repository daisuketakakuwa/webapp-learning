package com.mdm.knowledge.api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mdm.knowledge.api.dto.TopResponse;
import com.mdm.knowledge.api.dto.UserDto;
import com.mdm.knowledge.api.model.AuthenticatedUser;

@Service
public class TopService {

    public TopResponse buildTop(AuthenticatedUser user) {
        return new TopResponse(
                "TOP API から返した内容です。SWR のキャッシュ対象として利用できます。",
                UserDto.from(user),
                List.of(
                        "Aspect で JWT 認証を共通化",
                        "AuthContext でログインユーザーを保持",
                        "Snackbar で API メッセージを集約表示"));
    }
}
