package com.example.demo;

// Import required Spring and REST classes
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

// Marks this class as a REST controller
@RestController
// Sets the base URL path for this controller
@RequestMapping("/api/chat")
public class ChatController {

    // Injects the OpenAiChatService bean
    @Autowired
    private OpenAiChatService openAiChatService;

    // Handles POST requests to /api/chat
    @PostMapping
    public String chat(@RequestBody String prompt) {
        // Calls the service to get a response from OpenAI
        return openAiChatService.chat(prompt);
    }
}