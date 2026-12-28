package com.onurcetinkaya.stackadvisor.service;

import com.onurcetinkaya.stackadvisor.dto.RecommendationRequestDto;
import com.onurcetinkaya.stackadvisor.dto.RecommendationResponseDto;
import org.springframework.stereotype.Service;

@Service
public class RecommendationService {

    public RecommendationResponseDto generateRecommendations(RecommendationRequestDto request){
        String recommendedStack = "java, spring";

        return new RecommendationResponseDto(recommendedStack);
    }
}
