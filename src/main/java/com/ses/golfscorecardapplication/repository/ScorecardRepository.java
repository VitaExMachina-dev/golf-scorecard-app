package com.ses.golfscorecardapplication.repository;

import com.ses.golfscorecardapplication.domain.scorecard.Scorecard;
import com.ses.golfscorecardapplication.web.scorecard.dto.ScorecardDTO;

import java.util.Optional;
import java.util.UUID;

public interface ScorecardRepository {
    Optional<Scorecard> findById(UUID id);
    ScorecardDTO save(Scorecard scorecard);
    void delete(Scorecard scorecard);
}
