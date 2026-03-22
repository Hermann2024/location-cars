package com.locauto.gateway.client;

import com.locauto.gateway.dto.LoginRequestDto;
import com.locauto.gateway.dto.LoginResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "authClient", url = "${services.auth.url}")
public interface AuthClient {

    @PostMapping("/api/auth/login")
    LoginResponseDto login(@RequestBody LoginRequestDto request);
}
