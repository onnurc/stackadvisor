package com.onurcetinkaya.stackadvisor.service;

import com.onurcetinkaya.stackadvisor.dto.RecommendationRequestDto;
import com.onurcetinkaya.stackadvisor.dto.RecommendationResponseDto;
import org.springframework.stereotype.Service;
import org.springframework.ai.chat.client.ChatClient;


@Service
public class RecommendationService {

    private final ChatClient chatClient;

    public RecommendationService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public RecommendationResponseDto generateRecommendations(RecommendationRequestDto request){
        String recommendedStack = chatClient
                .prompt()
                .system("prompt")
                .user(request.projectDescription())
                .call()
                .content();

        return new RecommendationResponseDto(recommendedStack);
    }
}
