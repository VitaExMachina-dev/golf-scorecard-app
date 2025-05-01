package com.ses.golfscorecardapplication.service.player;

import com.ses.golfscorecardapplication.domain.core.golfclub.GolfClub;
import com.ses.golfscorecardapplication.domain.core.player.Player;
import com.ses.golfscorecardapplication.domain.scorecard.Scorecard;
import com.ses.golfscorecardapplication.repository.GolfClubRepository;
import com.ses.golfscorecardapplication.repository.PlayerRepository;
import com.ses.golfscorecardapplication.web.scorecard.dto.ScorecardDTO;
import com.ses.golfscorecardapplication.web.scorecard.mapper.ScorecardMapper;

import java.util.UUID;

public class PlayerService {

    private final PlayerRepository playerRepository;
    private final GolfClubRepository golfClubRepository;

    public PlayerService(PlayerRepository players, GolfClubRepository golfClubs) {
        this.playerRepository = players;
        this.golfClubRepository = golfClubs;
    }

    public ScorecardDTO requestScorecard(UUID playerId, UUID golfClubId) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new RuntimeException("Player not Found"));
        GolfClub golfClub = golfClubRepository.findById(golfClubId)
                .orElseThrow(() -> new RuntimeException("Golf Club not Found"));

        Scorecard scorecard = player.requestScorecard(golfClub);

        return ScorecardMapper.toDTO(scorecard);
    }
}
