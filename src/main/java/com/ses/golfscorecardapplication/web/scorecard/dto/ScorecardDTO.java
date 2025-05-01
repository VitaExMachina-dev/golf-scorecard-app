package com.ses.golfscorecardapplication.web.scorecard.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record ScorecardDTO(UUID id, UUID playerId, UUID golfClubId, LocalDateTime createdAtf) {}
