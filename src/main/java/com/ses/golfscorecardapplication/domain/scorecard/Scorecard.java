package com.ses.golfscorecardapplication.domain.scorecard;

import com.ses.golfscorecardapplication.domain.core.golfclub.GolfClub;
import com.ses.golfscorecardapplication.domain.core.player.Player;
import com.ses.golfscorecardapplication.web.golfclub.dto.HoleDTO;
import com.ses.golfscorecardapplication.web.scorecard.dto.ScorecardDTO;
import com.ses.golfscorecardapplication.web.scorecard.mapper.ScorecardMapper;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Scorecard {

    private final UUID id;
    private final UUID playerId;
    private final UUID golfClubId;
    private final List<HoleResult> scores = new ArrayList<>(18);
    private boolean finalised = false;
    private final LocalDateTime createdAt;

    public Scorecard(Player player, GolfClub golfClub) {

        if (player == null || golfClub == null) {
            throw new IllegalArgumentException("Player and Golf Club cannot be null");
        }

        this.id = UUID.randomUUID();
        this.playerId = player.getId();
        this.golfClubId = golfClub.getId();
        this.createdAt = LocalDateTime.now();

        for (HoleDTO hole : golfClub.getGolfCourse()) {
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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public UUID getId() {
        return this.id;
    }

    public UUID getPlayerId() {
        return playerId;
    }

    public UUID getGolfClubId() {
        return golfClubId;
    }

    public List<HoleResult> getScores() {
        return scores;
    }

    public boolean isComplete() {
        return scores.stream().allMatch(HoleResult::hasScore);
    }

    public ScorecardDTO toDTO() {
        return ScorecardMapper.toDTO(this);
    }
}
