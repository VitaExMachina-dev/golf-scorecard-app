package com.ses.golfscorecardapplication.domain.scorecard;

import com.ses.golfscorecardapplication.domain.core.golfclub.GolfClub;
import com.ses.golfscorecardapplication.domain.core.player.Player;
import org.springframework.stereotype.Component;

@Component
public class ScorecardFactory {

    public Scorecard createScorecard(Player player, GolfClub golfClub) {
        if (player == null || golfClub == null) {
            throw new IllegalArgumentException("Player and GolfClub must not be null");
        }

        return new Scorecard(player, golfClub);
    }
}
