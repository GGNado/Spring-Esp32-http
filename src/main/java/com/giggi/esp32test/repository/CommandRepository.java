package com.giggi.esp32test.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.giggi.esp32test.entity.Command;
import org.springframework.stereotype.Repository;

@Repository
public interface CommandRepository extends JpaRepository<Command, Long> {
}