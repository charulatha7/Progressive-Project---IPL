package com.edutech.progressive.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.entity.Team;

public interface CricketerRepository extends JpaRepository<Cricketer,Integer>{
    public Cricketer findByCricketerId(int teamId);
    public List<Cricketer> findByTeam_TeamId(int teamId);
    @Modifying @Transactional 
    public void deleteByTeam_TeamId(int teamId);
}
