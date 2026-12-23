package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Match;
import com.edutech.progressive.exception.NoMatchesFoundException;
import com.edutech.progressive.repository.MatchRepository;
import com.edutech.progressive.service.MatchService;

@Service 
public class MatchServiceImplJpa implements MatchService {
    @Autowired 
    private MatchRepository matchRepository;
    

    public MatchServiceImplJpa(MatchRepository matchRepository) {
        this.matchRepository = matchRepository;
    }

    public List<Match> getAllMatches() throws SQLException {
        return matchRepository.findAll();
        
    }

    public Match getMatchById(int matchId) throws SQLException {
        return matchRepository.findByMatchId(matchId);
    }
    
    public Integer addMatch(Match match) throws SQLException {
        return matchRepository.save(match).getMatchId();
    }

    public void updateMatch(Match match) throws SQLException {
         if(matchRepository.existsById(match.getMatchId())){
            matchRepository.save(match);
         }
    }

    public void deleteMatch(int matchId) throws SQLException {
        if(matchRepository.existsById(matchId)){
            matchRepository.deleteById(matchId);
         }
    }
    public List<Match> getAllMatchesByStatus(String status){
        List<Match> l= matchRepository.findAllByStatus(status);
        if(l.isEmpty()) throw new NoMatchesFoundException("");
        return l;
    }
    
}