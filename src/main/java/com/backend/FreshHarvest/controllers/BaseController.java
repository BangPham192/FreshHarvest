package com.backend.FreshHarvest.controllers;

import com.backend.FreshHarvest.auth.AuthenticationManager;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BaseController {

    public static UserDetails getCurrentUser() {
        return AuthenticationManager.getCurrentUser();
    }
}
