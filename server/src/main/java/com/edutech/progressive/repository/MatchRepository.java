package com.edutech.progressive.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

import com.edutech.progressive.entity.Match;

public interface MatchRepository extends JpaRepository<Match,Integer>{
    public List<Match> findAllByStatus(String status);
    public Match findByMatchId(int matchId);
    @Modifying @Transactional 
    public void deleteByMatchId(int matchId);
}
