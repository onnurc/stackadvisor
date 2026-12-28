package com.onurcetinkaya.stackadvisor.service;

import com.onurcetinkaya.stackadvisor.dto.RecommendationRequest;
import com.onurcetinkaya.stackadvisor.dto.RecommendationResponse;
import org.springframework.stereotype.Service;

@Service
public class RecommendationService {

    public RecommendationResponse generateRecommendations(RecommendationRequest request){
        String recommendedStack = "java, spring";

        return new RecommendationResponse(recommendedStack);
    }
}
