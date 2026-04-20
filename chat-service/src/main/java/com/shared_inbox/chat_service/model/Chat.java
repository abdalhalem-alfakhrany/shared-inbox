package com.shared_inbox.chat_service.model;

import java.util.List;
import java.util.stream.Collectors;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Getter
@Setter
public class Chat {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Integer id;

    @OneToOne
    private Client client;

    @ManyToMany(fetch = FetchType.EAGER)
    private List<Agent> agents;

    public Chat(Client client, List<Agent> agents) {
        this.client = client;
        this.agents = agents;
    }

    @Override
    public String toString() {
        return agents.stream().map(Agent::getId).map(String::valueOf).collect(Collectors.joining(", ")) + " -> "
                + String.valueOf(client.getId());
    }
}
