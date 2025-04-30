package com.ses.golfscorecardapplication.domain.core.player;

import com.ses.golfscorecardapplication.domain.core.golfclub.GolfClub;
import com.ses.golfscorecardapplication.domain.scorecard.Scorecard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Player {

    private long id;
    private String firstName;
    private String lastName;
    private final List<Scorecard> scorecards = new ArrayList<>();

    public Player(String firstName, String lastName) {
        if (firstName == null || firstName.isBlank() || lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Player must have a first and last name.");
        }
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFullName() {
        return String.format("%s %s", firstName, lastName);
    }

    public long getId() {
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
        return scorecards.stream().max(Comparator.comparing(Scorecard::getTimestamp))
                .orElse(null);
    }
}
