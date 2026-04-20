package com.shared_inbox.chat_service.model;

import com.shared_inbox.chat_service.enums.MessageSender;

import io.micrometer.common.lang.Nullable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    public Message(Chat chat, Client client,
            String body) {
        this.chat = chat;
        this.body = body;

        this.senderId = client.getId();
        this.sender = MessageSender.Client;
    }

    public Message(Chat chat, Agent agent, String body) {
        this.chat = chat;
        this.body = body;
        this.senderId = agent.getId();
        this.sender = MessageSender.Agent;
    }

    @ManyToOne
    private Chat chat;

    @Enumerated(EnumType.ORDINAL)
    private MessageSender sender;

    @Nullable
    @Column
    private Integer senderId;

    @Column
    private String body;
}
