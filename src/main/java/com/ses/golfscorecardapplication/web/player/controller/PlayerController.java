package com.ses.golfscorecardapplication.web.player.controller;

import com.ses.golfscorecardapplication.domain.core.player.Player;
import com.ses.golfscorecardapplication.service.shared.LookUpService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("players")
@RequiredArgsConstructor
public class PlayerController {

    private final LookUpService lookUpService;

    @GetMapping("/id")
    public ResponseEntity<UUID> getPlayerIdByName(@RequestParam String username) {
        Player player = lookUpService.findByUsername(username);
        return ResponseEntity.ok(player.getId());
    }
}
