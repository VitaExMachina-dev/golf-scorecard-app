package com.ses.golfscorecardapplication.web.scorecard.controller;

import com.ses.golfscorecardapplication.service.scorecard.ScorecardService;
import com.ses.golfscorecardapplication.web.scorecard.dto.ScoreEntryDTO;
import com.ses.golfscorecardapplication.web.scorecard.dto.ScorecardDTO;
import com.ses.golfscorecardapplication.web.scorecard.dto.ScorecardRequestDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/scorecards")
public class ScorecardController {

    private final ScorecardService scorecardService;

    public ScorecardController(ScorecardService scorecardService) {
        this.scorecardService = scorecardService;
    }

    @PostMapping("/request")
    public ResponseEntity<ScorecardDTO> requestScorecard(@RequestBody ScorecardRequestDTO dto) {
        ScorecardDTO scorecard = scorecardService.requestScorecard(dto.playerId(), dto.golfClubId());
        return ResponseEntity.ok(scorecard);
    }

    @PostMapping("/{scorecardId}/score")
    public ResponseEntity<Void> addScore(@PathVariable("scorecardId") UUID scorecardId,
                                         @RequestBody ScoreEntryDTO scoreEntry) {
        scorecardService.addScore(scorecardId, scoreEntry.holeNumber(),
                scoreEntry.strokes(), scoreEntry.comment());
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{scorecardId}/submit")
    public ResponseEntity<Void> submitScorecard(@PathVariable("scorecardId") UUID scorecardId) {
        scorecardService.submitScorecard(scorecardId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{scorecardId}")
    public ResponseEntity<ScorecardDTO> getScorecard(@PathVariable("scorecardId") UUID scorecardId) {
        ScorecardDTO dto = scorecardService.getScorecard(scorecardId);
        return ResponseEntity.ok(dto);
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<String> handleIllegalState(IllegalStateException e) {
        System.out.println("Caught IllegalStateException: " + e.getMessage());
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
    }
}
