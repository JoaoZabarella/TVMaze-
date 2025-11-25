package com.example.TVMaze.repository;

import com.example.TVMaze.domain.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {
    Optional<Person> findByExternalId(Long externalId);

    Optional<Person> findByName(String name);
}
