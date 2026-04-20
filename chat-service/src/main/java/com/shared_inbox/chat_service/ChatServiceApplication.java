package com.shared_inbox.chat_service;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.web.bind.annotation.RestController;

import com.shared_inbox.chat_service.model.Agent;
import com.shared_inbox.chat_service.model.Chat;
import com.shared_inbox.chat_service.model.Client;
import com.shared_inbox.chat_service.repository.AgentRepository;
import com.shared_inbox.chat_service.repository.ChatRepository;
import com.shared_inbox.chat_service.repository.ClientRepository;

import lombok.RequiredArgsConstructor;

@EnableKafka
@SpringBootApplication
@RestController
@RequiredArgsConstructor
public class ChatServiceApplication {

    private final ChatRepository chatRepository;
    private final AgentRepository agentRepository;
    private final ClientRepository clientRepository;

    public static void main(String[] args) {
        SpringApplication.run(ChatServiceApplication.class);
    }

    @Bean
    public CommandLineRunner initData() {
        return args -> {
            Agent agent1 = agentRepository.save(new Agent("agent 1"));
            Agent agent2 = agentRepository.save(new Agent("agent 2"));
            Agent agent3 = agentRepository.save(new Agent("agent 3"));

            Client client1 = clientRepository.save(new Client("client 1", "01023453578"));

            List<Agent> agents = List.of(agent1, agent2, agent3);

            Chat chat = new Chat(client1, agents);
            chatRepository.save(chat);
        };
    }
}
