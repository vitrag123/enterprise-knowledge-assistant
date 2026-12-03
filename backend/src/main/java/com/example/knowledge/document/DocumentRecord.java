package com.example.knowledge.document;
import java.time.Instant;
import java.util.List;
public record DocumentRecord(String id, String fileName, Instant uploadedAt, List<String> chunks) {}
