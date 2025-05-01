package com.ses.golfscorecardapplication.domain.core.golfclub;

import com.ses.golfscorecardapplication.domain.core.player.Player;
import com.ses.golfscorecardapplication.domain.scorecard.Scorecard;
import com.ses.golfscorecardapplication.domain.scorecard.ScorecardFactory;

import java.util.*;

public class GolfClub {

    private final UUID id;
    private String name;
    private final Map<Integer, Hole> golfCourse = new HashMap<>();

    public GolfClub(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Golf Club cannot be blank");
        }
        this.name = name;
        id = UUID.randomUUID();
    }

    public record Hole(int holeNumber, int par, int distance, String description) {
         public Hole {
             if (holeNumber < 1 || holeNumber > 18) {
                 throw new IllegalArgumentException("Hole Number must be between 1 and 18");
             } else if (par < 3 || par > 8) {
                 throw new IllegalArgumentException("Hole Par must be between 3 and 8.");
             } else if(distance < 100 || distance > 800) {
                 throw new IllegalArgumentException("Distance must be between 100 yards and 800 yards");
             } else if (description == null || description.isBlank()) {
                 throw new IllegalArgumentException("The hole must have a description");
             }
         }
    }

    public String getName() {
        return this.name;
    }

    private void updateName(String newName) {
        if (newName == null || newName.isBlank()) {
            throw new IllegalArgumentException("Club name cannot be blank");
        }
        this.name = newName;
    }

    public UUID getId() {
        return this.id;
    }

    public void addHole(int number, int par, int distance, String description) {
        this.checkHoleNumberValidity(number);
        if (golfCourse.containsKey(number)) {
            throw new IllegalArgumentException(String.format("Hole Number %d already exists", number));
        }

        golfCourse.put(number, new Hole(number, par, distance, description));
    }

    public void updateHole(int number, Integer newPar, Integer newDistance, String newDescription) {
        if (newPar == null && newDistance == null && (newDescription == null || newDescription.isBlank())) {
            throw new IllegalArgumentException("Must provide at least one updated field.");
        }
        Hole oldHole = this.checkHoleNumber(number);
        int newHolePar = (newPar != null) ? newPar : oldHole.par();
        int newHoleDistance = (newDistance != null) ? newDistance : oldHole.distance();
        String newHoleDescription = (newDescription != null && !newDescription.isBlank()) ?
                newDescription : oldHole.description();
        golfCourse.replace(number, new Hole(number, newHolePar, newHoleDistance, newHoleDescription));
    }

    public List<Hole> getGolfCourse() {
        return golfCourse.values().stream()
                .sorted(Comparator.comparingInt(Hole::holeNumber))
                .toList();
    }

    public Hole checkHoleNumber(int number) {
        this.checkHoleExists(number);
        return golfCourse.get(number);
    }

    public Scorecard generateScorecard(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Player must not be null.");
        }
        return ScorecardFactory.createScorecard(player, this);
    }

    private void checkHoleExists(int holeNumber) {
        if (!golfCourse.containsKey(holeNumber)) {
            throw new NoSuchElementException(String.format("Hole Number: %d does not exist.", holeNumber));
        }
    }

    private void checkHoleNumberValidity(int number) {
        if (number < 1 || number > 18) {
            throw new IllegalArgumentException("Hole Number must be between 1 and 18.");
        }
    }

    public int getHoleCount() {
        return this.golfCourse.size();
    }
}
