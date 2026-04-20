package com.shared_inbox.chat_service.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.shared_inbox.chat_service.model.Message;
import com.shared_inbox.chat_service.model.Agent;
import com.shared_inbox.chat_service.model.Chat;
import com.shared_inbox.chat_service.model.Client;
import com.shared_inbox.chat_service.repository.ChatRepository;
import com.shared_inbox.chat_service.repository.ClientRepository;
import com.shared_inbox.chat_service.repository.MessageRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ChatService {
    private final MessageRepository messageRepository;
    private final ClientRepository clientRepository;
    private final ChatRepository chatRepository;

    public void sendMessage(Agent agent, Chat chat, String content) {
        this.messageRepository.save(new Message(chat, agent, content));
    }

    @Value("spring.kafka.consumer.group-id")
    String groupId = "";

    @KafkaListener(topics = "chat", groupId = "chat")
    public void receiveMessage(String message) {

        String messageContent[] = message.split(":");
        int clientId = Integer.parseInt(messageContent[0]);
        String content = messageContent[1];

        Client client = clientRepository.findById(clientId).orElseThrow();
        Chat chat = chatRepository.findByClient_Id(clientId).orElseThrow();

        this.messageRepository.save(new Message(chat, client, content));
    }

}
