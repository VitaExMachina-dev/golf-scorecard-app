package com.ses.golfscorecardapplication.web.golfclub.dto;

public record HoleDTO (
        int number,
        int par,
        int distance,
        String description) { }
