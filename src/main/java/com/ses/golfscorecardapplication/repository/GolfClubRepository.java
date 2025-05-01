package com.ses.golfscorecardapplication.repository;

import com.ses.golfscorecardapplication.domain.core.golfclub.GolfClub;

import java.util.Optional;
import java.util.UUID;

public interface GolfClubRepository {
    Optional<GolfClub> findById(UUID id);
}
