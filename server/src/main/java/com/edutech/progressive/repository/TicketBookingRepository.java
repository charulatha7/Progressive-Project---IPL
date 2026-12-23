package com.edutech.progressive.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.edutech.progressive.entity.TicketBooking;

public interface TicketBookingRepository extends JpaRepository<TicketBooking,Integer>{
    public List<TicketBooking> findByEmail(String email);
    @Modifying @Transactional 
    @Query ("delete from TicketBooking t where t.match.firstTeam.teamId= :teamId OR t.match.secondTeam.teamId= :teamId")
    public void deleteByTeamId(@Param("teamId") int teamId);
    @Modifying @Transactional 
    @Query("delete from TicketBooking t where t.match.matchId=:matchId")
    public void deleteByMatchId(@Param("matchId") int matchId);
}
