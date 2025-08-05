package com.ses.golfscorecardapplication.repository;

import com.ses.golfscorecardapplication.domain.core.golfclub.GolfClub;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface GolfClubRepository extends JpaRepository<GolfClub, UUID> {
    Optional<GolfClub> findById(UUID id);
    Optional<GolfClub> findByName(String name);
}
