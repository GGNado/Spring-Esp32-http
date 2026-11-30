package com.giggi.esp32test.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.giggi.esp32test.entity.Command;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;

@Repository
@RepositoryRestResource(exported = false)
public interface CommandRepository extends JpaRepository<Command, Long> {
}