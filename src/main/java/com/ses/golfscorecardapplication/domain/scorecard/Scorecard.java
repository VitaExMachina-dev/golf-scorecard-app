package com.ses.golfscorecardapplication.domain.scorecard;

import com.ses.golfscorecardapplication.domain.core.golfclub.GolfClub;
import com.ses.golfscorecardapplication.domain.core.player.Player;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Scorecard {

    private final Player player;
    private final GolfClub golfClub;
    private final List<HoleResult> scores = new ArrayList<>(18);
    private boolean finalised = false;
    private final LocalDateTime timestamp;

    public Scorecard(Player player, GolfClub golfClub) {

        if (player == null || golfClub == null) {
            throw new IllegalArgumentException("Player and Golf Club cannot be null");
        }

        this.player = player;
        this.golfClub = golfClub;
        this.timestamp = LocalDateTime.now();

        for (GolfClub.Hole hole : golfClub.getGolfCourse()) {
            scores.add(new HoleResult(hole));
        }
    }

    public void addScore(int holeNumber, int strokes) {
        if (finalised) throw new IllegalStateException("Scorecard is finalised");

        scores.get(holeNumber -1).setStrokes(strokes);
    }

    public int getScore(int holeNumber) {
        return scores.get(holeNumber - 1).getStrokes();
    }

    public void addComment(int holeNumber, String comment) {
        scores.get(holeNumber - 1).setComment(comment);
    }

    public String getComment(int holeNumber) {
        return scores.get(holeNumber - 1).getComment();
    }

    public void finaliseScore() {
        this.finalised = true;
    }

    public boolean isFinalised() {
        return this.finalised;
    }

    public int totalScore() {
        return scores.stream().mapToInt(HoleResult::getStrokes).sum();
    }

    public int getScoreComparedToPar() {
        return scores.stream().mapToInt(s -> s.getStrokes() - s.getPar()).sum();
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public Player getPlayer() {
        return player;
    }

    public GolfClub getGolfClub() {
        return golfClub;
    }

    public List<HoleResult> getScores() {
        return scores;
    }
}
