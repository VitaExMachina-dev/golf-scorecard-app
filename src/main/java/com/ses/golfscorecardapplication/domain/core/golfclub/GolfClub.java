package com.ses.golfscorecardapplication.domain.core.golfclub;

import com.ses.golfscorecardapplication.domain.core.player.Player;
import com.ses.golfscorecardapplication.domain.scorecard.Scorecard;
import com.ses.golfscorecardapplication.domain.scorecard.ScorecardFactory;
import com.ses.golfscorecardapplication.web.golfclub.dto.HoleDTO;
import com.ses.golfscorecardapplication.web.golfclub.mapper.HoleMapper;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;

import java.util.*;

@Entity
public class GolfClub {

    @Id
    private final UUID id;
    private String name;
    @Transient
    private final Map<Integer, Hole> golfCourse = new HashMap<>();
    @Transient
    private final ScorecardFactory factory;

    @Deprecated
    public GolfClub() {
        this.id = UUID.randomUUID();
        this.name = null;
        this.factory = null;
    }
    public GolfClub(String name, ScorecardFactory scorecardFactory) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Golf Club cannot be blank");
        }
        this.name = name;
        this.id = UUID.randomUUID();
        this.factory = scorecardFactory;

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
        this.checkHoleExists(number);
        Hole holeToUpdate = golfCourse.get(number);
        holeToUpdate.update(newPar, newDistance, newDescription);
    }

    public List<HoleDTO> getGolfCourse() {
        return golfCourse.values()
                .stream()
                .map(HoleMapper::toDTO)
                .toList();
    }


    public Scorecard generateScorecard(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Player must not be null.");
        }
        return factory.createScorecard(player, this);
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

    public static GolfClub testGolfClubWithHole(int number, int par, int distance, String description,
                                                ScorecardFactory factory) {
        GolfClub golfClub = new GolfClub("Test Club", factory);
        golfClub.addHole(number, par, distance, description);
        return golfClub;
    }
}
