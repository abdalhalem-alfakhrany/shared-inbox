package com.shared_inbox.chat_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shared_inbox.chat_service.model.Client;

@Repository
public interface ClientRepository extends JpaRepository<Client, Integer> {
    
}
