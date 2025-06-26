package com.ses.golfscorecardapplication.domain.core.golfclub;

class Hole implements HoleInterface {
    private final int number;
    private int par;
    private int distance;
    private String description;

    public Hole(int number, int par, int distance, String description) {
        validateHoleNumber(number);
        this.number = number;
        this.par = par;
        this.distance = distance;
        this.description = description;
    }


    // Getters and Setters
    public int getNumber() {
        validateHoleNumber(number);
        return number;
    }

    public Hole update(int newPar, int newDistance, String newDescription) {
        this.setPar(newPar);
        this.setDistance(newDistance);
        this.setDescription(newDescription);
        return this;
    }

    public int getPar() {
        return par;
    }

    public void setPar(int par) {
        validatePar(par);
        this.par = par;
    }

    public int getDistance() {
        return distance;
    }

    public void setDistance(int distance) {
        validateDistance(distance);
        this.distance = distance;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        validateDescription(description);
        this.description = description;
    }

    // Helper Methods
    private void validateHoleNumber(int holeNumber) {
        if (holeNumber < 1 || holeNumber > 18) {
            throw new IllegalArgumentException("Hole Number must be between 1 and 18.");
        }
    }

    private void validatePar(int par) {
        if (par < 3 || par > 8) {
            throw new IllegalArgumentException("Par must be between 3 and 8.");
        }
    }

    private void validateDistance(int distance) {
        if (distance < 99 || distance > 800) {
            throw new IllegalArgumentException("Distance must be between 99 and 800");
        }
    }

    private void validateDescription(String description) {
        if (description.isBlank()) {
            throw new IllegalArgumentException("A new description must be provided");
        }
    }
}
