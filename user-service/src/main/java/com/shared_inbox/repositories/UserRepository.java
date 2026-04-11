package com.shared_inbox.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shared_inbox.models.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

}
