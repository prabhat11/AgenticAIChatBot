package com.example.demo;

// Import OpenAI and Spring classes for API interaction and service annotation
import com.theokanning.openai.service.OpenAiService;
import com.theokanning.openai.completion.CompletionRequest;
import com.theokanning.openai.completion.CompletionResult;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

// Marks this class as a Spring service component
@Service
public class OpenAiChatService {

    // Injects the OpenAI API key from application.properties
    @Value("${openai.api.key}")
    private String openAiApiKey;

    // Method to send a prompt to OpenAI and get a response
    public String chat(String prompt) {
        // Creates an OpenAiService instance using the API key (updated import)
        OpenAiService service = new OpenAiService(openAiApiKey);
        // Builds a completion request with the prompt and model details
        CompletionRequest request = CompletionRequest.builder()
                .prompt(prompt) // Sets the prompt text
                .model("gpt-3.5-turbo") // Updated to recommended model
                .maxTokens(150) // Sets the maximum number of tokens in the response
                .build(); // Builds the CompletionRequest object
        // Sends the request and gets the result
        CompletionResult result = service.createCompletion(request);
        // Returns the text of the first choice in the result
        return result.getChoices().get(0).getText();
    }
}