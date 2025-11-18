package com.example.hng_backend_stage_zero.controllers;

import com.example.hng_backend_stage_zero.dtos.User;
import com.example.hng_backend_stage_zero.dtos.UserResponse;
import com.example.hng_backend_stage_zero.services.ApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
@RequestMapping("/me")
public class MeController {

    @Autowired
    private ApiService apiService;

    @GetMapping("/")
    public UserResponse getMe() {
        // Create user object
        User user = new User(
                "oluwafemi.t.olatunji@gmail.com",
                "Olatunji Oluwafemi Temitope",
                "Spring Boot/Java"
        );

        // Get cat fact
        String catFact = apiService.getFact();

        // Get current timestamp in ISO format (UTC)
        String timestamp = Instant.now().toString();

        // Return response
        return new UserResponse("success", user, timestamp, catFact);
    }
}
