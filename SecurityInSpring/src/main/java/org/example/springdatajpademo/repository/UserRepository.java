package org.example.springdatajpademo.repository;

import org.example.springdatajpademo.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
