package com.onurcetinkaya.stackadvisor.controller;

import com.onurcetinkaya.stackadvisor.service.RecommendationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class RecommendationController {

    private final RecommendationService recommendationService;

    public RecommendationController(RecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }


    @GetMapping("/api/recommendations")
    public String generateRecommendations() {

        return recommendationService.generateRecommendations();

    }

}
