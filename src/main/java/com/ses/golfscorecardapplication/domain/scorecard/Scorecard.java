package com.ses.golfscorecardapplication.domain.scorecard;

import com.ses.golfscorecardapplication.domain.core.golfclub.GolfClub;
import com.ses.golfscorecardapplication.domain.core.player.Player;
import com.ses.golfscorecardapplication.web.golfclub.dto.HoleDTO;
import com.ses.golfscorecardapplication.web.scorecard.dto.ScorecardDTO;
import com.ses.golfscorecardapplication.web.scorecard.mapper.ScorecardMapper;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Entity
public class Scorecard {

    @Id
    @GeneratedValue
    private final UUID id;
    @ManyToOne
    @JoinColumn(name = "player_id")
    private final Player player;
    @ManyToOne
    @JoinColumn(name = "golfclub_id")
    private final GolfClub golfClub;
    @ElementCollection
    @CollectionTable(name = "hole_results", joinColumns = @JoinColumn(name = "scorecard_id"))
    private final List<HoleResult> scores = new ArrayList<>(18);
    private boolean finalised = false;
    private final LocalDateTime createdAt;

    public Scorecard(Player player, GolfClub golfClub) {

        if (player == null || golfClub == null) {
            throw new IllegalArgumentException("Player and Golf Club cannot be null");
        }

        this.id = UUID.randomUUID();
        this.player = player;
        this.golfClub = golfClub;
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
        return player.getId();
    }

    public UUID getGolfClubId() {
        return golfClub.getId();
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

    @Override
    public boolean equals(Object o) {
        if (this==o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Scorecard that = (Scorecard) o;
        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
