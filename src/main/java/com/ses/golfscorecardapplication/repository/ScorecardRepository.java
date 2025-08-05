package com.ses.golfscorecardapplication.repository;

import com.ses.golfscorecardapplication.domain.scorecard.Scorecard;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ScorecardRepository extends JpaRepository<Scorecard, UUID> {
    Optional<Scorecard> findById(UUID id);
    void delete(Scorecard scorecard);
}
