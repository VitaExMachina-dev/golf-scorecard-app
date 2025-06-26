package com.ses.golfscorecardapplication.web.scorecard.dto;

import jakarta.annotation.Nonnull;

import java.util.UUID;

public record ScorecardRequestDTO(
        @Nonnull UUID scoreCardId,
        @Nonnull UUID playerId,
        @Nonnull UUID golfClubId
        ) {
}
