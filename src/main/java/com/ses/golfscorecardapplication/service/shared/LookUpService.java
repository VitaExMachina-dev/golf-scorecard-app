package com.ses.golfscorecardapplication.service.shared;

import com.ses.golfscorecardapplication.domain.core.golfclub.GolfClub;
import com.ses.golfscorecardapplication.domain.core.player.Player;
import com.ses.golfscorecardapplication.domain.scorecard.Scorecard;
import com.ses.golfscorecardapplication.repository.GolfClubRepository;
import com.ses.golfscorecardapplication.repository.PlayerRepository;
import com.ses.golfscorecardapplication.repository.ScorecardRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class LookUpService {

    private final PlayerRepository playerRepo;
    private final GolfClubRepository clubRepo;
    private final ScorecardRepository scorecardRepo;

    public LookUpService(PlayerRepository playerRepo, GolfClubRepository clubRepo, ScorecardRepository scorecardRepo) {
        this.playerRepo = playerRepo;
        this.clubRepo = clubRepo;
        this.scorecardRepo = scorecardRepo;
    }

    public Player findByPlayerId(UUID playerId) {
        return playerRepo.findById(playerId).orElseThrow(() ->
                new RuntimeException("Player not Found"));
    }

    public Player findByUsername(String username) {
        return playerRepo.findByUsername(username).orElseThrow(() ->
                new RuntimeException("Player not Found"));
    }

    public GolfClub findByGolfClubId(UUID golfClubId) {
        return clubRepo.findById(golfClubId).orElseThrow(() ->
                new RuntimeException("Golf Club not Found"));
    }

    public GolfClub findByGolfClubName(String name) {
        return clubRepo.findByName(name).orElseThrow(() ->
                new RuntimeException("Golf Club not Found"));
    }

    public Scorecard findScorecardById(UUID scorecardId) {
        return scorecardRepo.findById(scorecardId).orElseThrow(() ->
                new RuntimeException("Scorecard not Found"));
    }
}
