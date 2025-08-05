package com.ses.golfscorecardapplication.config;

import com.ses.golfscorecardapplication.domain.core.golfclub.GolfClub;
import com.ses.golfscorecardapplication.domain.core.player.Player;
import com.ses.golfscorecardapplication.domain.scorecard.ScorecardFactory;
import com.ses.golfscorecardapplication.repository.GolfClubRepository;
import com.ses.golfscorecardapplication.repository.PlayerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupDataLoader implements CommandLineRunner {

    private final PlayerRepository playerRepository;
    private final GolfClubRepository golfClubRepository;

    public StartupDataLoader(PlayerRepository playerRepository,
                             GolfClubRepository golfClubRepository) {
        this.playerRepository = playerRepository;
        this.golfClubRepository = golfClubRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Player player = new Player("ssmith", "Sean", "Smith");
        GolfClub golfClub = new GolfClub("Westbury Golf Club", new ScorecardFactory());

        playerRepository.save(player);
        golfClubRepository.save(golfClub);

        System.out.println("Test Player ID: " + player.getId());
        System.out.println("Test GolfClub ID: " + golfClub.getId());
    }
}
