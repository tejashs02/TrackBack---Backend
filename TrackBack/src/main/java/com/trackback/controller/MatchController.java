package com.trackback.controller;

import com.trackback.dto.MatchDto;
import com.trackback.service.MatchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matches")
@CrossOrigin(origins = "*")
public class MatchController {

    @Autowired
    private MatchService matchService;

    @PostMapping("/find/{itemId}")
    public ResponseEntity<List<MatchDto>> findMatches(@PathVariable Long itemId) {
        List<MatchDto> matches = matchService.findPotentialMatches(itemId);
        return ResponseEntity.ok(matches);
    }

    @GetMapping("/user")
    public ResponseEntity<List<MatchDto>> getUserMatches(Authentication authentication) {
        Long userId = Long.valueOf(authentication.getName());
        List<MatchDto> matches = matchService.getUserMatches(userId);
        return ResponseEntity.ok(matches);
    }

    @PutMapping("/{matchId}/confirm")
    public ResponseEntity<MatchDto> confirmMatch(
            @PathVariable Long matchId,
            Authentication authentication) {
        Long userId = Long.valueOf(authentication.getName());
        MatchDto match = matchService.confirmMatch(matchId, userId);
        return ResponseEntity.ok(match);
    }

    @PutMapping("/{matchId}/reject")
    public ResponseEntity<MatchDto> rejectMatch(
            @PathVariable Long matchId,
            Authentication authentication) {
        Long userId = Long.valueOf(authentication.getName());
        MatchDto match = matchService.rejectMatch(matchId, userId);
        return ResponseEntity.ok(match);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<MatchDto>> getAllMatches() {
        List<MatchDto> matches = matchService.getAllMatches();
        return ResponseEntity.ok(matches);
    }
}