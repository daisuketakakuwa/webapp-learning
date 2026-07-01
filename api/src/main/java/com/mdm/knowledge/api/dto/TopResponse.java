package com.mdm.knowledge.api.dto;

import java.util.List;

public record TopResponse(String message, UserDto user, List<String> announcements) {
}
