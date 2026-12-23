package com.edutech.progressive.repository;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.edutech.progressive.entity.Vote;

public interface VoteRepository extends JpaRepository<Vote,Integer>{
    public Long countByCategory(String category);
    @Modifying @Transactional 
    @Query("delete from Vote v where v.team.teamId=:teamId")
    public void deleteByTeamId(int teamId);
    @Modifying @Transactional 
    @Query("delete from Vote v where v.cricketer.cricketerId=:cricketerId")
    public void deleteByCricketerId(int cricketerId);
}
