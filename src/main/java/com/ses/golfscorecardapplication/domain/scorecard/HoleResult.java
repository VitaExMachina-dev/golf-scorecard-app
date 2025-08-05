package com.ses.golfscorecardapplication.domain.scorecard;

import com.ses.golfscorecardapplication.domain.core.golfclub.HoleInterface;
import com.ses.golfscorecardapplication.web.golfclub.dto.HoleDTO;
import jakarta.persistence.Embeddable;

@Embeddable
public class HoleResult implements HoleInterface {

    private int holeNumber;
    private int par;
    private int distance;
    private String holeDescription;
    private int strokes;
    private String comment;

    protected HoleResult() {

    }

    public HoleResult(HoleDTO hole) {
        this.holeNumber = hole.number();
        this.par = hole.par();
        this.distance = hole.distance();
        this.holeDescription = hole.description();
    }

    public int getNumber() {
        return holeNumber;
    }

    public int getPar() {
        return par;
    }

    public int getDistance() {
        return distance;
    }

    public String getDescription() {
        return holeDescription;
    }

    public int getStrokes() {
        return strokes;
    }

    void setStrokes(int strokes) {
        this.strokes = strokes;
    }

    public boolean hasScore() {
        return strokes > 0;
    }

    public String getComment() {
        return comment;
    }

    void setComment(String comment) {
        this.comment = comment;
    }
}
