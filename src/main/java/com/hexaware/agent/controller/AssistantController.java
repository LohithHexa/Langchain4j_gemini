package com.hexaware.agent.controller;

// Import classes needed to talk to Gemini and handle web requests
import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.model.output.Response;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// This class handles HTTP requests at /assistant
@RestController
@RequestMapping("/assistant")
public class AssistantController {

    // This is the Gemini chat model that will answer questions
    private final GoogleAiGeminiChatModel chatModel;

    // Spring will automatically give us the chat model when this controller is created
    public AssistantController(GoogleAiGeminiChatModel chatModel) {
        this.chatModel = chatModel;
    }

    // This method runs when someone sends a GET request to /assistant/ask?q=your-question
    @GetMapping("/ask")
    public String ask(@RequestParam String q) {
        try {
            // If the question is empty, return an error message
            if (q == null || q.trim().isEmpty()) {
                return "Error: Please provide a question using the 'q' parameter.";
            }

            // Print the question to the console (for debugging)
            System.out.println("Received query: " + q);

            // Wrap the question in a UserMessage object
            UserMessage userMessage = UserMessage.from(q);

            // Send the message to Gemini and get the response
            Response<AiMessage> response = chatModel.generate(List.of(userMessage));

            // If Gemini didn't return anything, show an error
            if (response == null || response.content() == null) {
                return "Error: Gemini did not return a response.";
            }

            // Get the text of the AI's reply
            String reply = response.content().text();

            // Print the reply to the console (for debugging)
            System.out.println("Gemini reply: " + reply);

            // Return the reply to the user
            return reply;

        } catch (Exception e) {
            // If something goes wrong, print the error and return a message
            e.printStackTrace();
            return "Error: " + e.getClass().getSimpleName() + " - " + e.getMessage();
        }
    }
}
