package com.example.TVMaze.repository;

import com.example.TVMaze.domain.CastParticipation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CastParticipationRepository extends JpaRepository<CastParticipation, Long> {
}
