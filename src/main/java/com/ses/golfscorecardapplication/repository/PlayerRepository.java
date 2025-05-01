package com.ses.golfscorecardapplication.repository;

import com.ses.golfscorecardapplication.domain.core.player.Player;

import java.util.Optional;
import java.util.UUID;

public interface PlayerRepository {
    Optional<Player> findById(UUID id);
}
