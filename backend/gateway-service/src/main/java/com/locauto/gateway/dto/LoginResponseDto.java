package com.locauto.gateway.dto;

public record LoginResponseDto(String token, UserDto user, String message) {
}
