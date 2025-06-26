package com.ses.golfscorecardapplication.domain.core.golfclub;

import com.ses.golfscorecardapplication.domain.scorecard.ScorecardFactory;
import com.ses.golfscorecardapplication.web.golfclub.dto.HoleDTO;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

public class GolfClubTest {

    @Test
    public void testAddHole_AndGetGolfCourse() {
        GolfClub club = new GolfClub("The OU Golf Club", mock(ScorecardFactory.class));

        club.addHole(1, 4, 360, "4 bunkers");
        club.addHole(2, 3, 170, "Water Hazard");

        List<HoleDTO> golfCourse = club.getGolfCourse();

        assertEquals(2, golfCourse.size());

        HoleDTO firstHole = golfCourse.get(0);
        assertEquals(1, firstHole.number());
        assertEquals(4, firstHole.par());
        assertEquals(360, firstHole.distance());
        assertEquals("4 bunkers", firstHole.description());

        HoleDTO secondHole = golfCourse.get(1);
        assertEquals(2, secondHole.number());
        assertEquals(3, secondHole.par());
        assertEquals(170, secondHole.distance());
        assertEquals("Water Hazard", secondHole.description());
    }

    @Test
    public void testAddHole_DuplicateHoleThrowsException() {
        GolfClub golfClub = new GolfClub("OU Members Club", mock(ScorecardFactory.class));

        golfClub.addHole(1, 4, 150, "Big Par 4");

        assertThrows(IllegalArgumentException.class, () ->
                golfClub.addHole(1, 3, 150, "Duplicate Hole"));
    }

    @Test
    public void testUpdateHole_ValidParameters_UpdatesSucessfully() {
        GolfClub club = GolfClub.testGolfClubWithHole(3, 4,49, "Test",
                mock(ScorecardFactory.class));
        club.updateHole(3, 5, 400, "Updated Hole");
        HoleDTO hole = club.getGolfCourse().get(0);
        assertEquals(3, hole.number());
        assertEquals(5, hole.par());
        assertEquals(400, hole.distance());
        assertEquals("Updated Hole", hole.description());

    }

    @Test
    public void testUpdateHole_ThrowsIfHoleDoesNotExist() {
        GolfClub golfClub = new GolfClub("Shady Acres", mock(ScorecardFactory.class));

        assertThrows(NoSuchElementException.class, () ->
                golfClub.updateHole(1, 4, 400, "Non-existent Hole"));
    }

    @Test
    public void testUpdateHole_ThrowsIfInvalidPar() {
        GolfClub golfClub = new GolfClub("Golders Green", mock(ScorecardFactory.class));
        golfClub.addHole(1, 3, 150, "Invalid Par");

        assertThrows(IllegalArgumentException.class, () ->
                golfClub.updateHole(1, 2, 150, "Invalid Par"));

        assertThrows(IllegalArgumentException.class, () ->
                golfClub.updateHole(1, 9, 150, "Invalid Par"));
    }

    @Test
    public void testUpdateHole_ThrowsIfInvalidDistance() {
        GolfClub golfClub = new GolfClub("Golders Green", mock(ScorecardFactory.class));
        golfClub.addHole(1, 3, 150, "Invalid Distance");

        assertThrows(IllegalArgumentException.class, () ->
                golfClub.updateHole(1, 3, 98, "Invalid Distance"));

        assertThrows(IllegalArgumentException.class, () ->
                golfClub.updateHole(1, 3, 801, "Invalid Distance"));
    }

    @Test
    public void testUpdateHole_ThrowsIfInvalidDescription() {
        GolfClub golfClub = new GolfClub("Golders Green", mock(ScorecardFactory.class));
        golfClub.addHole(1, 3, 150, "Invalid Description");

        assertThrows(IllegalArgumentException.class, () ->
                golfClub.updateHole(1, 2, 150, ""));
    }

    @Test
    public void testAddHole_InvalidNumber_ThrowsException() {
        GolfClub golfClub = new GolfClub("Top Golf", mock(ScorecardFactory.class));

        assertThrows(IllegalArgumentException.class, () ->
                golfClub.addHole(0, 4, 400, "Invalid Hole Number"));

        assertThrows((IllegalArgumentException.class), () ->
                golfClub.addHole(19, 4, 200, "invalid Hole Number"));
    }


    @Test
    public void testGetHoleCount() {
        GolfClub golfClub = new GolfClub("Meadow Valley", mock(ScorecardFactory.class));

        golfClub.addHole(1, 4, 304, "Water hazard");
        golfClub.addHole(2, 3, 180, "Narrow fairway");

        assertEquals(2, golfClub.getHoleCount());
    }

    @Test
    public void testGetGolfCourse_ReturnsUnmodifiableList() {
        GolfClub club = new GolfClub("OU Golf Members", mock(ScorecardFactory.class));
        club.addHole(1, 4, 370, "Boot shaped.");

        List<HoleDTO> holes = club.getGolfCourse();

        assertThrows(UnsupportedOperationException.class, () -> {
            holes.add(new HoleDTO(2, 5, 520, "Water hazard"));
        });
    }

    @Test
    public void testGetName_ReturnsCorrectName() {
        GolfClub club = new GolfClub("Wiltshire Golf Club", mock(ScorecardFactory.class));
        assertEquals("Wiltshire Golf Club", club.getName());
    }



}
