package com.springAI.ChatMemoryStorage.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class ChatServiceImpl implements ChatService{

    private ChatClient chatClient;

    @Value("classpath:/prompts/user-message.st")
    private Resource userMessage;

    @Value("classpath:/prompts/system-message.st")
    private Resource systemMessage;

    public  ChatServiceImpl(ChatClient chatClient){

        this.chatClient = chatClient;
    }


        public String chatTemplate(String query, String userId){

            return this.chatClient
                    .prompt()
//                    .advisors(new SimpleLoggerAdvisor())
//                    .advisors(a -> a
//                            .param(ChatMemory.CONVERSATION_ID, conversationId))
                    .advisors(advisorSpec -> advisorSpec.param(ChatMemory.CONVERSATION_ID,userId))
                    .system(system-> system.text(this.systemMessage))
                    .user(user->
                            user.text(this.userMessage).param("concept", query))
                            .call()
                            .content();
        }

    @Override
    public Flux<String> streamChat(String query, String userId) {


        return this.chatClient
                .prompt()
//                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, userId))
                .advisors(advisorSpec -> advisorSpec.param(ChatMemory.CONVERSATION_ID,userId))
                .system(system -> system.text(this.systemMessage))
                .user(user -> user.text(this.userMessage).param("concept",query))
                .stream()
                .content();
    }

}
