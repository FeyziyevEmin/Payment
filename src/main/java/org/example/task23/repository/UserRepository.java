package org.example.task23.repository;

import org.example.task23.dto.User;
import org.springframework.data.jpa.repository.JpaRepository;

public abstract class UserRepository implements JpaRepository<User, Long> {
}
