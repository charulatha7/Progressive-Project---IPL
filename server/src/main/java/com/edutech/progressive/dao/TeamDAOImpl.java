package com.edutech.progressive.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.edutech.progressive.config.DatabaseConnectionManager;
import com.edutech.progressive.entity.Team;
 
public class TeamDAOImpl implements TeamDAO{
private Connection connection;
    public TeamDAOImpl() throws SQLException{
        this.connection = DatabaseConnectionManager.getConnection();
    }
    @Override
    public int addTeam(Team team) throws SQLException{
        String sql="insert into team(Team_name,location,owner_name,establishment_year,) values(?,?,?,?)";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1,team.getTeamName());
        ps.setString(2,team.getLocation());
        ps.setString(3,team.getOwnerName());
        ps.setInt(4,team.getEstablishmentYear());
        int affectedRows=ps.executeUpdate();
        if(affectedRows>0){
            try(ResultSet rs=ps.getGeneratedKeys()){
                if(rs.next()){
                    return rs.getInt(1);
                }
            }
        }
        return -1;
    }

    @Override
    public Team getTeamById(int teamId) throws SQLException{
        String sql="select * from team where team_id=?";
        try(PreparedStatement ps=connection.prepareStatement(sql)){
            ps.setInt(1,teamId);
            try(ResultSet rs=ps.executeQuery()){
                if(rs.next()){
                    Team c=new Team(rs.getInt(1),rs.getString(2), rs.getString(3), rs.getString(4), rs.getInt(5));
                    return c;
                }
            }
        }
        return null;
    }

    @Override
    public void updateTeam(Team team) throws SQLException{
        String sql="Update team SET team_name=?,location=?,owner_name=?,establishment_year=? where team_id=?";
        try(PreparedStatement ps=connection.prepareStatement(sql)){
        ps.setString(1,team.getTeamName());
        ps.setString(2,team.getLocation());
        ps.setString(3,team.getOwnerName());
        ps.setInt(4,team.getEstablishmentYear());
        ps.setInt(5,team.getTeamId());
        ps.executeUpdate();
        }
    }

    @Override
    public void deleteTeam(int teamId) throws SQLException{
        String sql="delete from team where team_id=?";
        try(PreparedStatement ps=connection.prepareStatement(sql)){
            ps.setInt(1,teamId);
            ps.executeUpdate();
        }
    }

    @Override
    public List<Team> getAllTeams() throws SQLException{
        List<Team> team=new ArrayList<>();
        String sql="select * from team";
        try(Statement st=connection.createStatement();
            ResultSet rs=st.executeQuery(sql)){
                while(rs.next()){
                    Team c=new Team(rs.getInt(1),rs.getString(2), rs.getString(3), rs.getString(4), rs.getInt(5));
                    team.add(c);
                }
                
            }
        return team;
    }
    
}




