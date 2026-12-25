package com.example.weatherapi.dto;

import jakarta.validation.constraints.NotBlank;

public record AskRequest(@NotBlank(message = "La pregunta es obligatoria") String question) {}
