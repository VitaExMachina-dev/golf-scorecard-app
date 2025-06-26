package com.ses.golfscorecardapplication.service;

import com.ses.golfscorecardapplication.domain.core.golfclub.GolfClub;
import com.ses.golfscorecardapplication.domain.core.player.Player;
import com.ses.golfscorecardapplication.domain.scorecard.Scorecard;
import com.ses.golfscorecardapplication.domain.scorecard.ScorecardFactory;
import com.ses.golfscorecardapplication.repository.ScorecardRepository;
import com.ses.golfscorecardapplication.service.scorecard.ScorecardService;
import com.ses.golfscorecardapplication.service.shared.LookUpService;
import com.ses.golfscorecardapplication.web.scorecard.dto.ScorecardDTO;
import com.ses.golfscorecardapplication.web.scorecard.mapper.ScorecardMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ScorecardServiceTest {

    @Mock
    private ScorecardFactory scorecardFactory;
    @Mock
    private ScorecardRepository scorecardRepository;
    @Mock
    private LookUpService lookUpService;
    @Mock
    private Player player;
    @Mock
    GolfClub golfClub;
    @Mock
    private Scorecard scorecard;

    @InjectMocks private ScorecardService scorecardService;
    private final UUID scorecardId = UUID.randomUUID();

    @Test
    void requestScorecard_createNewScorecard_andAssignsToPlayer() {
        UUID playerId = UUID.randomUUID();
        UUID golfClubId = UUID.randomUUID();

        when(player.getId()).thenReturn(playerId);
        when(golfClub.getId()).thenReturn(golfClubId);
        when(lookUpService.findByPlayerId(playerId)).thenReturn(player);
        when(lookUpService.findByGolfClubId(golfClubId)).thenReturn(golfClub);

        Scorecard realScorecard = new Scorecard(player, golfClub);
        when(player.requestScorecard(golfClub)).thenReturn(realScorecard);

        ScorecardDTO expected = ScorecardMapper.toDTO(realScorecard);

        ScorecardDTO result = scorecardService.requestScorecard(playerId, golfClubId);

        assertEquals(expected.id(), result.id());
        assertEquals(expected.playerId(), result.playerId());
        assertEquals(expected.golfClubId(), result.golfClubId());
        assertEquals(expected.createdAt(), result.createdAt());

        verify(player).requestScorecard(golfClub);
    }

    @Test
    void addScore_updatesScorecardWithNewScoreAndComment() {
        int holeNumber = 3;
        int strokes = 5;
        String comment = "Windy Conditions";

        when(lookUpService.findScorecardById(scorecardId)).thenReturn(scorecard);

        scorecardService.addScore(scorecardId, holeNumber, strokes, comment);

        verify(scorecard).addScore(holeNumber, strokes);
        verify(scorecard).addComment(holeNumber, comment);
        verify(scorecardRepository).save(scorecard);
    }

    @Test
    void submitScorecard_shouldMarkScorecardAsFinalised_andSaveIt() {
        when(lookUpService.findScorecardById(scorecardId)).thenReturn(scorecard);

        scorecardService.submitScorecard(scorecardId);

        verify(scorecard).finaliseScore();
        verify(scorecardRepository).save(scorecard);
    }

    @Test
    void submitScorecard_shouldThrowException_IfAlreadyFinalised() {
        when(lookUpService.findScorecardById(scorecardId)).thenReturn(scorecard);
        doThrow(new IllegalStateException("Already Submitted")).when(scorecard).finaliseScore();

        assertThrows(IllegalStateException.class, () ->
                scorecardService.submitScorecard(scorecardId));

        verify(scorecardRepository, never()).save(scorecard);
    }

    @Test
    void addScore_shouldThrowException_whenScorecardIsFinalised() {
        when(lookUpService.findScorecardById(scorecardId)).thenReturn(scorecard);
        when(scorecard.isFinalised()).thenReturn(true);

        assertThrows(IllegalStateException.class, () ->
                scorecardService.addScore(scorecardId, 4, 5, "attempt after finalised"));

        verify(scorecard, never()).addScore(anyInt(), anyInt());
        verify(scorecardRepository, never()).save(any());
    }

    @Test
    void addScore_shouldThrowException_whenScorecardNotFound() {
        when(lookUpService.findScorecardById(scorecardId)).thenThrow(new IllegalArgumentException("Not Found"));

        assertThrows(IllegalArgumentException.class, () ->
                scorecardService.addScore(scorecardId, 1, 3, "ghost"));

        verify(scorecardRepository, never()).save(any());
    }
}
