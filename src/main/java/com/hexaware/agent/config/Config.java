package com.hexaware.agent.config;

// Import the Gemini chat model class from LangChain4j
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;

// Import Spring annotations for configuration and value injection
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// This class tells Spring that it contains bean definitions (like a setup file)
@Configuration
public class Config {

    // This reads the API key from application.properties or environment variable
    // If not found, it uses an empty string as default
    @Value("${google.ai.api.key:}")
    private String apiKey;

    // This method creates and returns a Gemini chat model bean
    // Spring will manage this bean and inject it wherever needed
    @Bean
    public GoogleAiGeminiChatModel chatModel() {
        // If the API key is missing or empty, throw an error and stop the app
        if (apiKey == null || apiKey.trim().isEmpty()) {
            throw new IllegalArgumentException("Google AI API key is required. Set the GOOGLE_AI_API_KEY environment variable.");
        }

        // Build and return the Gemini chat model using the provided API key and model name
        return GoogleAiGeminiChatModel.builder()
                .apiKey(apiKey)
                .modelName("gemini-2.5-flash") // You can change this to another model if needed
                .build();
    }
}
