package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import com.edutech.progressive.dao.TeamDAO;
import com.edutech.progressive.entity.Team;
import com.edutech.progressive.service.TeamService;

public class TeamServiceImplJdbc implements TeamService {
    private TeamDAO teamDAO;
    

    public TeamServiceImplJdbc(TeamDAO teamDAO) {
        this.teamDAO = teamDAO;
    }

    @Override
    public List<Team> getAllTeams() throws SQLException {
        return teamDAO.getAllTeams();
    }

    @Override
    public int addTeam(Team team) throws SQLException {
        return teamDAO.addTeam(team);
    }

    @Override
    public List<Team> getAllTeamsSortedByName() throws SQLException{
        List<Team> team=teamDAO.getAllTeams();
        Collections.sort(team, new Comparator<Team>() {

            @Override
            public int compare(Team t1, Team t2) {
                return t1.compareTo(t2);
            }
            
        });
        return team;
    }

    public Team getTeamById(int teamId) throws SQLException{
        return teamDAO.getTeamById(teamId);
    }

    public void updateTeam(Team team) throws SQLException{
        teamDAO.updateTeam(team);
    }
    public void deleteTeam(int teamId) throws SQLException{
        teamDAO.deleteTeam(teamId);
    }

}