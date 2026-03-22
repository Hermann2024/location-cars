package com.locauto.auth.dto;

public record LoginResponse(String token, UserProfileDto user, String message) {
}
