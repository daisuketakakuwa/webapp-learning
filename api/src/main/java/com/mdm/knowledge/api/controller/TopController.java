package com.mdm.knowledge.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mdm.knowledge.api.annotations.LoginRequired;
import com.mdm.knowledge.api.components.SessionInfoManager;
import com.mdm.knowledge.api.dto.TopResponse;
import com.mdm.knowledge.api.model.AuthenticatedUser;
import com.mdm.knowledge.api.service.TopService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/top")
public class TopController {

    private final TopService topService;
    private final SessionInfoManager sessionInfoManager;

    public TopController(TopService topService, SessionInfoManager sessionInfoManager) {
        this.topService = topService;
        this.sessionInfoManager = sessionInfoManager;
    }

    @LoginRequired
    @GetMapping
    public TopResponse top(HttpServletRequest request) {
        AuthenticatedUser user = sessionInfoManager.getCurrentUser(request);
        return topService.buildTop(user);
    }
}
