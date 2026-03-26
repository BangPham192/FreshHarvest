package com.backend.FreshHarvest.interfaces;

import com.backend.FreshHarvest.dtos.AuthTokenDto;
import com.backend.FreshHarvest.request.LoginRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public interface IAuthenticationController {

    @PostMapping("/login")
    AuthTokenDto login(@RequestBody LoginRequest loginRequest);
}
