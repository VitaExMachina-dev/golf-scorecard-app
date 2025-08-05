package com.ses.golfscorecardapplication.web.golfclub.controller;

import com.ses.golfscorecardapplication.domain.core.golfclub.GolfClub;
import com.ses.golfscorecardapplication.service.shared.LookUpService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("golfclubs")
@RequiredArgsConstructor
public class golfClubController {

    private final LookUpService lookUpService;

    @GetMapping("/id")
    public ResponseEntity<UUID> getGolfClubByName(@RequestParam String name) {
        GolfClub golfClub = lookUpService.findByGolfClubName(name);
        return ResponseEntity.ok(golfClub.getId());
    }
}
