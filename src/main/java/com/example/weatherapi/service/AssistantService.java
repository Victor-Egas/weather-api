package com.example.weatherapi.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;

@Service
public class AssistantService {
    private final ChatClient chatClient;
    private final ToolCallbackProvider mcpTools;

    public AssistantService(ChatClient.Builder chatClientBuilder, ToolCallbackProvider mcpTools) {
        this.chatClient = chatClientBuilder
                .defaultSystem("Eres un asistente de clima y vestimenta. Responde en español. " +
                        "Si preguntan por el clima, consulta getWeather. " +
                        "Si preguntan qué ropa usar, consulta getWeather y luego suggestClothing " +
                        "con la ciudad y temperatura obtenidas. No inventes datos meteorológicos; " +
                        "utiliza los resultados de las tools. Si falta la ciudad, pregunta cuál es.")
                .build();
        this.mcpTools = mcpTools;
    }

    public String ask(String question) {
        return chatClient.prompt()
                .user(question)
                .toolCallbacks(mcpTools)
                .call()
                .content();
    }
}
