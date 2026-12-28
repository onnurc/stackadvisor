package com.onurcetinkaya.stackadvisor.controller;

import com.onurcetinkaya.stackadvisor.dto.RecommendationRequestDto;
import com.onurcetinkaya.stackadvisor.dto.RecommendationResponseDto;
import com.onurcetinkaya.stackadvisor.service.RecommendationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class RecommendationController {

    private final RecommendationService recommendationService;


    public RecommendationController(RecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }


    @PostMapping("/api/recommendations")
    public RecommendationResponseDto generateRecommendations(@RequestBody RecommendationRequestDto request) {

        return recommendationService.generateRecommendations(request);

    }


}
