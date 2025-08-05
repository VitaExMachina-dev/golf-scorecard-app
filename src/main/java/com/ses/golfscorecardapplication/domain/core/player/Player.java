package com.ses.golfscorecardapplication.domain.core.player;

import com.ses.golfscorecardapplication.domain.core.golfclub.GolfClub;
import com.ses.golfscorecardapplication.domain.scorecard.Scorecard;
import jakarta.persistence.*;

import java.util.*;

@Entity
public class Player {

    @Id
    private final UUID id;
    @Column (unique = true, nullable = false)
    private final String username;
    private String firstName;
    private String lastName;
    @OneToMany(mappedBy = "player", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<Scorecard> scorecards = new ArrayList<>();

    @Deprecated
    public Player() {
        this.username = null;
        this.firstName = null;
        this.lastName = null;
        this.id = UUID.randomUUID();
    }
    public Player(String username, String firstName, String lastName) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Player must have a username");
        }
        if (firstName == null || firstName.isBlank() || lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Player must have a first and last name.");
        }
        this.username = username;
        this.firstName = firstName;
        this.lastName = lastName;
        this.id = UUID.randomUUID();
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFullName() {
        return String.join(" ", getFirstName(), getLastName());
    }

    public UUID getId() {
        return id;
    }

    public Scorecard requestScorecard(GolfClub golfClub) {
        Scorecard scorecard = golfClub.generateScorecard(this);
        this.addScorecard(scorecard);

        return scorecard;
    }

    private void addScorecard(Scorecard scorecard) {
        if (scorecard == null) {
            throw new IllegalArgumentException("Scorecard cannot be null");
        }
        this.scorecards.add(scorecard);
    }

    public List<Scorecard> getScorecards() {
        return Collections.unmodifiableList(scorecards);
    }

    public Scorecard getLatestScorecard() {
        return scorecards.stream().max(Comparator.comparing(Scorecard::getCreatedAt))
                .orElse(null);
    }
}
