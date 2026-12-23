package com.edutech.progressive.controller;

import com.edutech.progressive.entity.Match;
import com.edutech.progressive.service.MatchService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController 
@RequestMapping ("/match")
public class MatchController {
    @Autowired 
    private MatchService matchService;
    @GetMapping 
    public ResponseEntity<List<Match>> getAllMatches() {
        try{
        return ResponseEntity.ok(matchService.getAllMatches());
        }catch(Exception e){
            return ResponseEntity.status(500).body(null);
        }
    }
    @GetMapping ("/{matchId}")
    public ResponseEntity<Match> getMatchById(@PathVariable ("matchId") int matchId) {
        try{
        return ResponseEntity.ok(matchService.getMatchById(matchId));
        }catch(Exception e){
            return ResponseEntity.status(500).body(null);
        }
    }

    @PostMapping 
    public ResponseEntity<Integer> addMatch(@RequestBody Match match) {
        try{
            Integer id=matchService.addMatch(match);
            return ResponseEntity.status(201).body(id);
        }catch(Exception e){
            return ResponseEntity.status(500).body(null);
        }
    }
    @PutMapping ("/{matchId}")
    public ResponseEntity<Void> updateMatch(@PathVariable ("matchId")int matchId,@RequestBody Match match) {
        try{
            match.setMatchId(matchId);
            matchService.updateMatch(match);
        return ResponseEntity.status(200).body(null);
        }catch(Exception e){
            return ResponseEntity.status(500).body(null);
        }
    }
    @DeleteMapping ("/{matchId}")
    public ResponseEntity<Void> deleteMatch(@PathVariable ("matchId")int matchId) {
        try{
            matchService.deleteMatch(matchId);
        return ResponseEntity.status(204).body(null);
        }catch(Exception e){
            return ResponseEntity.status(500).body(null);
        }
    }
    @GetMapping ("/status/{status}")
    public ResponseEntity<List<Match>> getAllMatchesByStatus(@PathVariable ("status") String status) {
        try{
        return ResponseEntity.ok(matchService.getAllMatchesByStatus(status));
        }catch(Exception e){
            return ResponseEntity.status(500).body(null);
        }
    }
}
