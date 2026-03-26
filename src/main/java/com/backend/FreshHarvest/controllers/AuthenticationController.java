package com.backend.FreshHarvest.controllers;

import com.backend.FreshHarvest.dtos.AuthTokenDto;
import com.backend.FreshHarvest.interfaces.IAuthenticationController;
import com.backend.FreshHarvest.request.LoginRequest;
import com.backend.FreshHarvest.services.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthenticationController implements IAuthenticationController {

    @Autowired
    private AuthenticationManager authenticationManager;
    private JwtService jwtService;

    public AuthenticationController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    public AuthTokenDto login(LoginRequest loginRequest) {
        try {
            authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));
            AuthTokenDto tokenDto = new AuthTokenDto();
            tokenDto.setAccessToken(jwtService.generateToken(loginRequest.getUsername(), 5 * 60 * 1000)); // 5 minutes
            tokenDto.setRefreshToken(jwtService.generateToken(loginRequest.getUsername(), 7L * 24 * 60 * 60 * 1000)); // 7 days
            return tokenDto;
        } catch (Exception e) {
            throw new RuntimeException("Error during login: " + e.getMessage());
        }
    }
}
