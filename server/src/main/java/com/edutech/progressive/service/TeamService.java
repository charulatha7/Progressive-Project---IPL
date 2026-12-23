package com.edutech.progressive.service;

import com.edutech.progressive.entity.Team;
import com.edutech.progressive.exception.TeamDoesNotExistException;

import java.sql.SQLException;
import java.util.List;

public interface TeamService {

    List<Team> getAllTeams()throws SQLException;

    int addTeam(Team team)throws SQLException;

    List<Team> getAllTeamsSortedByName()throws SQLException;

    default void emptyArrayList() {
    }

    //Do not implement these methods in TeamServiceImplArrayList.java class
    default Team getTeamById(int teamId) throws SQLException,TeamDoesNotExistException{
        return null;
    }

    default void updateTeam(Team team) throws SQLException{}

    default void deleteTeam(int teamId) throws SQLException{}

}
