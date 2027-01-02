package com.sheema.daylens.service;

import com.sheema.daylens.tool.ReviewTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ReviewService {

    private final ChatClient chatClient;
    private final ReviewTools tools;

    public ReviewService(ChatClient.Builder builder, ReviewTools tools) {
        this.chatClient = builder.build();
        this.tools = tools;
    }

    public String review() {
        return chatClient.prompt()
                .system("You review a person's day. Use the tools for all data. Never invent numbers.")
                .user("""
                      Write a short review: screen time, AI usage time,
                      finished tasks by me and by AI, what is left,
                      and a task list for tomorrow.
                      """)
                .tools(tools)
                .call()
                .content();
    }
}