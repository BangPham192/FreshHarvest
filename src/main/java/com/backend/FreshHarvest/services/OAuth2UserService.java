package com.backend.FreshHarvest.services;

import com.backend.FreshHarvest.models.User;
import com.backend.FreshHarvest.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OAuth2UserService extends DefaultOAuth2UserService {

    private final UserRepository userRepository;

    @Autowired
    public OAuth2UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oAuth2User = super.loadUser(userRequest);

        String email = oAuth2User.getAttribute("email");
        String name = oAuth2User.getAttribute("name");
        String googleId = oAuth2User.getAttribute("sub");

        User user = userRepository.findByEmail(email);
        if (user == null) {
            // Register new user from Google
            user = new User();
            user.setPublicId(UUID.randomUUID());
            user.setEmail(email);
            user.setName(name);
            user.setProvider("google");
            user.setProviderId(googleId);
            userRepository.save(user);
        } else {
            // Update provider info if not set yet
            boolean updated = false;
            if (user.getProvider() == null) {
                user.setProvider("google");
                updated = true;
            }
            if (user.getProviderId() == null) {
                user.setProviderId(googleId);
                updated = true;
            }
            if (updated) {
                userRepository.save(user);
            }
        }

        return oAuth2User;
    }
}

