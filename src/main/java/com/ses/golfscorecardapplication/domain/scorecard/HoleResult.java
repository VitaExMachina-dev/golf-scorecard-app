package com.ses.golfscorecardapplication.domain.scorecard;

import com.ses.golfscorecardapplication.domain.core.golfclub.GolfClub;

public class HoleResult {

    private int holeNumber;
    private int par;
    private int distance;
    private String holeDescription;
    private int strokes;
    private String comment;

    public HoleResult(GolfClub.Hole hole) {
        this.holeNumber = hole.holeNumber();
        this.par = hole.par();
        this.distance = hole.distance();
        this.holeDescription = hole.description();
    }

    public int getHoleNumber() {
        return holeNumber;
    }

    public int getPar() {
        return par;
    }

    public int getDistance() {
        return distance;
    }

    public String getHoleDescription() {
        return holeDescription;
    }

    public int getStrokes() {
        return strokes;
    }

    public void setStrokes(int strokes) {
        this.strokes = strokes;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}
