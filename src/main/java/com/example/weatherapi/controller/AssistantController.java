package com.example.weatherapi.controller;

import com.example.weatherapi.dto.AskRequest;
import com.example.weatherapi.dto.AskResponse;
import com.example.weatherapi.service.AssistantService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/assistant")
public class AssistantController {
    private final AssistantService assistantService;

    public AssistantController(AssistantService assistantService) {
        this.assistantService = assistantService;
    }

    @PostMapping("/ask")
    public AskResponse ask(@Valid @RequestBody AskRequest request) {
        return new AskResponse(assistantService.ask(request.question()));
    }
}
