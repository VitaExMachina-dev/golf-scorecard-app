package com.ses.golfscorecardapplication.service;

import com.ses.golfscorecardapplication.domain.core.golfclub.GolfClub;
import com.ses.golfscorecardapplication.domain.core.player.Player;
import com.ses.golfscorecardapplication.domain.scorecard.Scorecard;
import com.ses.golfscorecardapplication.repository.GolfClubRepository;
import com.ses.golfscorecardapplication.repository.PlayerRepository;
import com.ses.golfscorecardapplication.service.player.PlayerService;
import com.ses.golfscorecardapplication.web.scorecard.dto.ScorecardDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class PlayerServiceTest {

    private PlayerRepository playerRepository;
    private GolfClubRepository golfClubRepository;
    private PlayerService playerService;

    @BeforeEach
    void setUp() {
        playerRepository = mock(PlayerRepository.class);
        golfClubRepository = mock(GolfClubRepository.class);
        playerService = new PlayerService(playerRepository, golfClubRepository);
    }

    @Test
    void requestScorecard_ReturnsScorecardDTO_WhenValidIdsProvided() {
        UUID playerId = UUID.randomUUID();
        UUID golfClubId = UUID.randomUUID();

        Player player = mock(Player.class);
        GolfClub golfClub = mock(GolfClub.class);
        Scorecard scorecard = mock(Scorecard.class);

        when(playerRepository.findById(playerId)).thenReturn(Optional.of(player));
        when(golfClubRepository.findById(golfClubId)).thenReturn(Optional.of(golfClub));
        when(player.requestScorecard(golfClub)).thenReturn(scorecard);

        ScorecardDTO result = playerService.requestScorecard(playerId, golfClubId);
        assertNotNull(result);

        verify(player).requestScorecard(golfClub);
    }

    @Test
    void requestScorecard_ThrowsWhenPlayerNotFound() {
        UUID playerId = UUID.randomUUID();
        UUID golfClubId = UUID.randomUUID();

        when(playerRepository.findById(playerId)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () ->
                playerService.requestScorecard(playerId, golfClubId));

        assertEquals("Player not Found", ex.getMessage());
    }

    @Test
    void requestScorecard_ThrowsWhenGolfClubNotFound() {
        UUID playerId = UUID.randomUUID();
        UUID golfClubId = UUID.randomUUID();

        Player player = mock(Player.class);

        when(playerRepository.findById(playerId)).thenReturn(Optional.of(player));
        when(golfClubRepository.findById(golfClubId)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () ->
                playerService.requestScorecard(playerId, golfClubId));

        assertEquals("Golf Club not Found", ex.getMessage());
    }
}
