package com.ses.golfscorecardapplication.domain.core.player;

import com.ses.golfscorecardapplication.domain.core.golfclub.GolfClub;
import com.ses.golfscorecardapplication.domain.scorecard.Scorecard;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {

    @Test
    public void testCreatePlayer_SetsNameCorrectly() {
        Player player = new Player("John", "Smith");
        assertEquals("John Smith", player.getFullName());
    }

    @Test
    public void testRequestScorecard_StoresCorrectly() {
        Player player = new Player("Edward", "O'Sullivan");
        GolfClub golfClub = new GolfClub("Putting Green");

        player.requestScorecard(golfClub);

        List<Scorecard> scorecards = player.getScorecards();
        assertEquals(1, scorecards.size());

        Scorecard createdCard = scorecards.getFirst();
        assertEquals(golfClub.getId(), createdCard.getGolfClubId());
        assertEquals(player.getId(), createdCard.getPlayerId());
    }

    @Test void testGetLatestScorecard_ReturnsMostRecent() throws InterruptedException {
        Player player = new Player("Alfred", "The Great");
        GolfClub golfClub = new GolfClub("Flushing Meadows");

        Scorecard card1 = player.requestScorecard(golfClub);
        Thread.sleep(10);
        Scorecard card2 = player.requestScorecard(golfClub);

        assertEquals(card2, player.getLatestScorecard());
    }

    @Test
    public void testGetScorecards_ReturnsUnmodifiableList() {
        Player player = new Player("Paddy", "Atkins");
        GolfClub golfClub = new GolfClub("Albatross Park");

        player.requestScorecard(golfClub);
        List<Scorecard> cards = player.getScorecards();

        assertThrows(UnsupportedOperationException.class, () -> {
            cards.add(new Scorecard(player, golfClub));
        });
    }
}
