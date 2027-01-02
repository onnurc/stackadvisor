package com.onurcetinkaya.stackadvisor.service;

import com.anthropic.models.messages.OutputConfig;
import com.onurcetinkaya.stackadvisor.domain.Recommendation;
import com.onurcetinkaya.stackadvisor.dto.RecommendationRequestDto;
import com.onurcetinkaya.stackadvisor.dto.RecommendationResponseDto;
import org.springframework.ai.anthropic.AnthropicChatOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.ai.chat.client.ChatClient;


@Service
public class RecommendationService {

    private final ChatClient chatClient;
   @Value("classpath:prompts/recommendation-v1.st")
   private Resource systemPrompt;

    public RecommendationService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }



    public RecommendationResponseDto generateRecommendations(RecommendationRequestDto request){
        Recommendation recommendedStack = chatClient
                .prompt()
                .system(systemPrompt)
                .options(AnthropicChatOptions.builder()
                        .thinkingAdaptive()
                        .effort(OutputConfig.Effort.MEDIUM))
                .user(request.projectDescription())
                .call()
                .entity(Recommendation.class,
                        spec -> spec.useProviderStructuredOutput());

        return new RecommendationResponseDto(recommendedStack);
    }
}
