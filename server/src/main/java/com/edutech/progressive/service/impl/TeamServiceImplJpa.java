package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Team;
import com.edutech.progressive.exception.TeamAlreadyExistsException;
import com.edutech.progressive.exception.TeamDoesNotExistException;
import com.edutech.progressive.repository.TeamRepository;
import com.edutech.progressive.service.TeamService;

@Service 
public class TeamServiceImplJpa  implements TeamService{
    @Autowired
    private TeamRepository teamRepository;
    
    public TeamServiceImplJpa(TeamRepository teamRepository) {
        this.teamRepository = teamRepository;
    }


    public List<Team> getAllTeams() throws SQLException {
        return teamRepository.findAll();
    }


    public int addTeam(Team team) throws SQLException {
        if(teamRepository.existsById(team.getTeamId())){
            throw new TeamAlreadyExistsException("");
        }
        Team t=teamRepository.save(team);
        return t.getTeamId();
    }


    public List<Team> getAllTeamsSortedByName() throws SQLException {
        List<Team> teams=teamRepository.findAll();
        teams.sort(Comparator.comparing(Team::getTeamName));
        return teams;
    }


    public void deleteTeam(int teamId) throws SQLException {
        if(teamRepository.existsById(teamId)){
            teamRepository.deleteById(teamId);
        }
    
    }


    public Team getTeamById(int teamId) throws SQLException {
        Team t=teamRepository.findByTeamId(teamId);
        if(t==null) throw new TeamDoesNotExistException("");
        return t;
        // if(teamRepository.existsById(teamId)){
        //     return teamRepository.findByTeamId(teamId);
        // }
        // throw new TeamDoesNotExistException("");
    }


    public void updateTeam(Team team) throws SQLException {
        if(teamRepository.existsById(team.getTeamId())){
            teamRepository.save(team);
        }
        else{
        throw new TeamAlreadyExistsException("");
    }
}
    

}