package com.course.SpringAImode.Memory;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.ChatMemoryRepository;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PersistentChatMemoryDemo {

    private final ChatMemory chatMemory;
    private final ChatClient chatClient;
    private final ChatMemoryRepository chatMemoryRepository;

    public PersistentChatMemoryDemo(ChatClient.Builder builder, ChatMemoryRepository chatMemoryRepository) {

        this.chatClient = builder.build();

        this.chatMemoryRepository = chatMemoryRepository;

        this.chatMemory = MessageWindowChatMemory.builder()
                .chatMemoryRepository(chatMemoryRepository)
                .maxMessages(10)
                .build();
    }


    @GetMapping("/persistent")
    public String chatMemoryfirst(@RequestParam String Message)
    {
        return chatClient.prompt()
                .user(Message)
                .advisors(a->
                        a.advisors(
                                        MessageChatMemoryAdvisor.builder(chatMemory).build())
                                .param(ChatMemory.CONVERSATION_ID,"shared"))
                .call()
                .content();
    }

    @GetMapping("/persistentnew")
    public String chatMemorysecond(@RequestParam String Message, @RequestParam String id)
    {
        return chatClient.prompt()
                .user(Message)
                .advisors(a->
                        a.advisors(
                                        MessageChatMemoryAdvisor.builder(chatMemory).build())
                                .param(ChatMemory.CONVERSATION_ID,id))
                .call()
                .content();
    }

    @GetMapping("/conservations")
    public List<String> convos()
    {
        return chatMemoryRepository.findConversationIds();
    }
}

