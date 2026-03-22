package com.javatechie.service;

import com.javatechie.tools.ITSupportTicketTool;
import com.javatechie.tools.RealtimeDataTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class OpenAIChatService {

    private final ChatClient chatClient;

    private final RealtimeDataTool realtimeDataTool;
    private final ITSupportTicketTool itSupportTicketTool;

    public OpenAIChatService(ChatClient chatClient,
                             RealtimeDataTool realtimeDataTool,
                             ITSupportTicketTool itSupportTicketTool) {
        this.chatClient = chatClient;
        this.realtimeDataTool = realtimeDataTool;
        this.itSupportTicketTool = itSupportTicketTool;
    }


    public String askToAI(String message) {
        return chatClient
                .prompt(message)
                .system("""
                     You are an IT support assistant.
                     Help users create, update, and manage support tickets.
                     Extract details like email, issue, and ticket id from user input.
                 """)
                .tools(realtimeDataTool, itSupportTicketTool)
                .call()
                .content();
    }


}
