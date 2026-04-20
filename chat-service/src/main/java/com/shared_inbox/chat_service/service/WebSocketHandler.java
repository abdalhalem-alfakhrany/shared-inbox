package com.shared_inbox.chat_service.service;

import org.springframework.stereotype.Service;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.AbstractWebSocketHandler;

import com.shared_inbox.chat_service.model.Agent;
import com.shared_inbox.chat_service.model.Chat;
import com.shared_inbox.chat_service.repository.AgentRepository;
import com.shared_inbox.chat_service.repository.ChatRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class WebSocketHandler extends AbstractWebSocketHandler {

    private Agent agent;
    private final ChatService chatService;
    private final ChatRepository chatRepository;
    private final AgentRepository agentRepository;

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        int agentId = Integer.parseInt(session.getHandshakeHeaders().get("AGENT_ID").get(0));
        this.agent = agentRepository.findById(agentId).orElseThrow();
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) {

        String messageContent[] = message.getPayload().split(":");

        int receiverId = Integer.parseInt(messageContent[0]);
        // Client receiver = clientRepository.findById(receiverId).orElseThrow();
        String content = messageContent[1];
        Chat chat = chatRepository.findByClient_Id(receiverId).orElseThrow();

        chatService.sendMessage(agent, chat, content);
    }
}
