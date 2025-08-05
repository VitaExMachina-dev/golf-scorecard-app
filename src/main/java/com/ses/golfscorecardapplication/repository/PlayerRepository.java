package com.ses.golfscorecardapplication.repository;

import com.ses.golfscorecardapplication.domain.core.player.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface PlayerRepository extends JpaRepository<Player, UUID> {
    Optional<Player> findById(UUID id);
    Optional<Player> findByUsername(String username);
}
