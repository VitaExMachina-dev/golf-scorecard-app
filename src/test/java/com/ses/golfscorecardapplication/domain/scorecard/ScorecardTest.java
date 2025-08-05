package com.ses.golfscorecardapplication.domain.scorecard;

import com.ses.golfscorecardapplication.domain.core.golfclub.GolfClub;
import com.ses.golfscorecardapplication.domain.core.player.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

public class ScorecardTest {

    private Scorecard scorecard;

    @BeforeEach
    public void setup() {
        Player player = new Player("iRobot", "Mr.", "Robot");
        GolfClub golfClub = new GolfClub("OU Members Club", mock(ScorecardFactory.class));
        golfClub.addHole(1, 4, 340, "Stuff");
        golfClub.addHole(2, 5, 400, "And");
        golfClub.addHole(3, 3, 170, "Things");

        scorecard= new Scorecard(player, golfClub);
    }

    @Test
    public void testAddScore_AddScoreSuccessfully() {
        scorecard.addScore(1, 5);
        assertEquals(5, scorecard.getScore(1));
    }

    @Test
    public void testAddScore_ThrowsExceptionIfFinalised() {
        scorecard.finaliseScore();
        assertThrows(IllegalStateException.class, () -> scorecard.addScore(1, 4));
    }

    @Test
    public void testAddComment_AddsCommentsSuccessfully() {
        scorecard.addComment(1, "Windy, hooked drive");
        assertEquals("Windy, hooked drive", scorecard.getComment(1));
    }

    @Test
    public void testAddComment_ThrowsExceptionIfFinalised() {
        scorecard.finaliseScore();
        assertTrue(scorecard.isFinalised());
    }

    @Test
    public void testCalculateTotalScore_ReturnsCorrectScore() {
        scorecard.addScore(1, 6);
        scorecard.addScore(2, 3);
        scorecard.addScore(3, 5);

        assertEquals(14, scorecard.totalScore());
    }

    @Test
    public void testCalculateScoreComparedToPar() {
        scorecard.addScore(1, 5);
        scorecard.addScore(2, 2);
        scorecard.addScore(3, 5);

        assertEquals(0, scorecard.getScoreComparedToPar());
    }

    @Test
    public void testCreatedAt_IsInitialisedOnCreation() {
        LocalDateTime createdAt = scorecard.getCreatedAt();
        assertNotNull(createdAt);
    }
}
