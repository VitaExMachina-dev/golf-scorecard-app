package com.ses.golfscorecardapplication.domain.core.golfclub;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class GolfClubTest {

    @Test
    public void testAddHole_AndGetGolfCourse() {
        GolfClub club = new GolfClub("The OU Golf Club");

        club.addHole(1, 4, 360, "4 bunkers");
        club.addHole(2, 3, 170, "Water Hazard");

        List<GolfClub.Hole> golfCourse = club.getGolfCourse();

        assertEquals(2, golfCourse.size());

        GolfClub.Hole firstHole = golfCourse.get(0);
        assertEquals(1, firstHole.holeNumber());
        assertEquals(4, firstHole.par());
        assertEquals(360, firstHole.distance());
        assertEquals("4 bunkers", firstHole.description());

        GolfClub.Hole secondHole = golfCourse.get(1);
        assertEquals(2, secondHole.holeNumber());
        assertEquals(3, secondHole.par());
        assertEquals(170, secondHole.distance());
        assertEquals("Water Hazard", secondHole.description());
    }

    @Test
    public void testAddHole_DuplicateHoleThrowsException() {
        GolfClub golfClub = new GolfClub("OU Members Club");

        golfClub.addHole(1, 4, 150, "Big Par 4");

        assertThrows(IllegalArgumentException.class, () ->
                golfClub.addHole(1, 3, 150, "Duplicate Hole"));
    }

    @Test
    public void testUpdateHole_OnlyParChanged() {
        GolfClub golfClub = new GolfClub("St. Georges");

        golfClub.addHole(1, 4, 450, "Downhill");

        golfClub.updateHole(1, 5, null, null);

        GolfClub.Hole updatedHole = golfClub.getGolfCourse().get(0);
        assertEquals(5, updatedHole.par());
        assertEquals(450, updatedHole.distance());
        assertEquals("Downhill", updatedHole.description());
    }

    @Test
    public void testUpdateHole_OnlyDescriptionChanged() {
        GolfClub golfClub = new GolfClub("King Alfreds Club");

        golfClub.addHole(1, 4, 450, "Old Description");

        golfClub.updateHole(1, null, null, "New Description");

        GolfClub.Hole updatedHole = golfClub.getGolfCourse().get(0);
        assertEquals(4, updatedHole.par());
        assertEquals(450, updatedHole.distance());
        assertEquals("New Description", updatedHole.description());
    }

    @Test
    public void testUpdateHole_ThrowsIfHoleDoesNotExist() {
        GolfClub golfClub = new GolfClub("Shady Acres");

        assertThrows(NoSuchElementException.class, () ->
                golfClub.updateHole(1, 4, 400, "Non-existent Hole"));
    }

    @Test
    public void testAddHole_InvalidNumber_ThrowsException() {
        GolfClub golfClub = new GolfClub("Top Golf");

        assertThrows(IllegalArgumentException.class, () ->
                golfClub.addHole(0, 4, 400, "Invalid Hole Number"));

        assertThrows((IllegalArgumentException.class), () ->
                golfClub.addHole(19, 4, 200, "invalid Hole Number"));
    }

    @Test
    public void testUpdateHole_InvalidUpdateRequest_ThrowsException() {
        GolfClub golfClub = new GolfClub("Fairlop Waters");

        golfClub.addHole(1, 4, 499, "Deceptive hills");

        assertThrows(IllegalArgumentException.class, () ->
                golfClub.updateHole(1, null, null, null));

        GolfClub.Hole hole = golfClub.getGolfCourse().get(0);
        assertEquals(4, hole.par());
        assertEquals(499, hole.distance());
        assertEquals("Deceptive hills", hole.description());
    }

    @Test
    public void testGetHoleCount() {
        GolfClub golfClub = new GolfClub("Meadow Valley");

        golfClub.addHole(1, 4, 304, "Water hazard");
        golfClub.addHole(2, 3, 180, "Narrow fairway");

        assertEquals(2, golfClub.getHoleCount());
    }

    @Test
    public void testGetGolfCourse_ReturnsUnmodifiableList() {
        GolfClub club = new GolfClub("OU Golf Members");
        club.addHole(1, 4, 370, "Boot shaped.");

        List<GolfClub.Hole> holes = club.getGolfCourse();

        assertThrows(UnsupportedOperationException.class, () -> {
            holes.add(new GolfClub.Hole(2, 5, 520, "Water hazard"));
        });
    }

    @Test
    public void testGetName_ReturnsCorrectName() {
        GolfClub club = new GolfClub("Wiltshire Golf Club");
        assertEquals("Wiltshire Golf Club", club.getName());
    }



}
