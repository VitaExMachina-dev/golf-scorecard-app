package com.ses.golfscorecardapplication.service.player;

import com.ses.golfscorecardapplication.domain.core.golfclub.GolfClub;
import com.ses.golfscorecardapplication.domain.core.player.Player;
import com.ses.golfscorecardapplication.repository.GolfClubRepository;
import com.ses.golfscorecardapplication.repository.PlayerRepository;

import java.util.UUID;

public class PlayerService {

    private final PlayerRepository playerRepository;
    private final GolfClubRepository golfClubRepository;

    public PlayerService(PlayerRepository players, GolfClubRepository golfClubs) {
        this.playerRepository = players;
        this.golfClubRepository = golfClubs;
    }

    public Player findPlayer(UUID playerId) {
        return playerRepository.findById(playerId).orElseThrow(() -> new RuntimeException("Player not Found"));
    }

    public GolfClub findGolfClub(UUID golfClubId) {
        return golfClubRepository.findById(golfClubId).orElseThrow(() -> new RuntimeException("Golf Club not Found"));
    }
}
