package com.springAI.ChatMemoryStorage.controller;

import com.springAI.ChatMemoryStorage.service.ChatService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping

public class ChatController {

    private static final Logger log = LoggerFactory.getLogger(ChatController.class);

    private ChatService chatService;

    public ChatController(ChatService chatService) {

        this.chatService = chatService;
    }


    @GetMapping("/chat")
//    public ResponseEntity<String> chatTemplate(@RequestParam(value = "q", required = true)String q){
    public ResponseEntity<String> chatTemplate(@RequestParam(value = "q", required = false)String q,
                                               @RequestHeader("userId") String userId) {

        log.info("Question: {}, Answer: {}",q,chatService.chatTemplate(q, userId));
        return ResponseEntity.ok(chatService.chatTemplate(q, userId));
    }

    @GetMapping("/stream-chat")
    public ResponseEntity<Flux<String>> streamChat(@RequestParam("q") String query,
                                                   @RequestParam(value = "conversationId", defaultValue = "default")String conversationId){

        return ResponseEntity.ok(this.chatService.streamChat(query, conversationId));
    }
}
