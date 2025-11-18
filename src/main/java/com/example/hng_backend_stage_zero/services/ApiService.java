package com.example.hng_backend_stage_zero.services;

import com.example.hng_backend_stage_zero.dtos.CatFactResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ApiService {

    private final RestTemplate restTemplate = new RestTemplate();

    public String getFact() {
        String url = "https://catfact.ninja/fact";
        CatFactResponse response = restTemplate.getForObject(url, CatFactResponse.class);
        return response != null ? response.getFact() : "No fact available";
    }
}