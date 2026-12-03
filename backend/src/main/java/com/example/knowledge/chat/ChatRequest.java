package com.example.knowledge.chat;
import jakarta.validation.constraints.NotBlank;
public record ChatRequest(@NotBlank String question) {}
