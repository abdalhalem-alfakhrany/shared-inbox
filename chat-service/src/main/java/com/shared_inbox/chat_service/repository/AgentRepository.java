package com.shared_inbox.chat_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shared_inbox.chat_service.model.Agent;

@Repository
public interface AgentRepository extends JpaRepository<Agent, Integer> {

}
