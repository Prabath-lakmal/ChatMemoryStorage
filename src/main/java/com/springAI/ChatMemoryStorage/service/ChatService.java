package com.springAI.ChatMemoryStorage.service;

import reactor.core.publisher.Flux;

public interface ChatService {

    public String chatTemplate(String query, String userId);

    Flux<String> streamChat(String query, String conversationId);
}
