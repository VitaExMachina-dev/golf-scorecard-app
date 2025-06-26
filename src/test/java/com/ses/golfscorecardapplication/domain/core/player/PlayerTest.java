package com.ses.golfscorecardapplication.domain.core.player;

import com.ses.golfscorecardapplication.domain.core.golfclub.GolfClub;
import com.ses.golfscorecardapplication.domain.scorecard.Scorecard;
import com.ses.golfscorecardapplication.domain.scorecard.ScorecardFactory;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class PlayerTest {

    @Test
    public void testCreatePlayer_SetsNameCorrectly() {
        Player player = new Player("John", "Smith");
        assertEquals("John Smith", player.getFullName());
    }

    @Test
    public void testRequestScorecard_StoresCorrectly() {
        Player player = new Player("Edward", "O'Sullivan");
        ScorecardFactory factory = mock(ScorecardFactory.class);
        GolfClub golfClub = new GolfClub("Putting Green", factory);
        Scorecard scorecard = new Scorecard(player, golfClub);

        when(factory.createScorecard(player, golfClub)).thenReturn(scorecard);
        player.requestScorecard(golfClub);

        List<Scorecard> scorecards = player.getScorecards();
        assertEquals(1, scorecards.size());

        Scorecard createdCard = scorecards.getFirst();
        assertEquals(golfClub.getId(), createdCard.getGolfClubId());
        assertEquals(player.getId(), createdCard.getPlayerId());
    }

    @Test void testGetLatestScorecard_ReturnsMostRecent() throws InterruptedException {
        Player player = new Player("Alfred", "The Great");
        ScorecardFactory factory = mock(ScorecardFactory.class);
        GolfClub golfClub = new GolfClub("Flushing Meadows", factory);

        Scorecard card1 = new Scorecard(player, golfClub);
        Scorecard card2 = new Scorecard(player, golfClub);

        when(factory.createScorecard(player, golfClub))
                .thenReturn(card1)
                .thenReturn(card2);

        Scorecard result1 = player.requestScorecard(golfClub);
        Thread.sleep(10);
        Scorecard result2 = player.requestScorecard(golfClub);

        assertEquals(result2, player.getLatestScorecard());
    }

    @Test
    public void testGetScorecards_ReturnsUnmodifiableList() {
        Player player = new Player("Paddy", "Atkins");
        ScorecardFactory factory = mock(ScorecardFactory.class);
        GolfClub golfClub = new GolfClub("Albatross Park", factory);
        Scorecard scorecard = new Scorecard(player, golfClub);

        when(factory.createScorecard(player, golfClub)).thenReturn(scorecard);

        player.requestScorecard(golfClub);
        List<Scorecard> cards = player.getScorecards();

        assertThrows(UnsupportedOperationException.class, () -> {
            cards.add(new Scorecard(player, golfClub));
        });
    }
}
