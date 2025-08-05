package com.ses.golfscorecardapplication.web.scorecard.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;
import java.util.UUID;

public record ScorecardDTO(
        @JsonProperty("scorecardId") UUID id,
        UUID playerId,
        UUID golfClubId,
        LocalDateTime createdAt) {}
