package com.edutech.progressive.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.config.DatabaseConnectionManager;
import com.edutech.progressive.entity.Match;

public class MatchDAOImpl implements MatchDAO{
    private Connection connection;
    public MatchDAOImpl() throws SQLException{
        this.connection = DatabaseConnectionManager.getConnection();
    }
    
    public MatchDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public int addMatch(Match match) throws SQLException{
        String sql="insert into matches(first_team_id,second_team_id,match_date,venue,result,status,winner_team_id) values(?,?,?,?,?,?,?)";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1,match.getFirstTeamId());
        ps.setInt(2,match.getSecondTeamId());
        ps.setDate(3,(Date) match.getMatchDate());
        ps.setString(4,match.getVenue());
        ps.setString(5,match.getResult());
        ps.setString(6,match.getStatus());
        ps.setInt(7, match.getWinnerTeamId());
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
    public Match getMatchById(int matchId) throws SQLException {
        String sql="select * from matches where match_id=?";
        try(PreparedStatement ps=connection.prepareStatement(sql)){
            ps.setInt(1,matchId);
            try(ResultSet rs=ps.executeQuery()){
                if(rs.next()){
                    Match c=new Match(rs.getInt(1), rs.getInt(2), rs.getInt(3), rs.getDate(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getInt(8));
                    return c;
                }
            }
        }
        return null;
    }

    @Override
    public void updateMatch(Match match) throws SQLException{
        String sql="Update matches SET first_team_id=?,second_team_id=?,match_date=?,venue=?,result=?,status=?,winner_team_id=?, where match_id=?";
        try(PreparedStatement ps=connection.prepareStatement(sql)){
        ps.setInt(1,match.getFirstTeamId());
        ps.setInt(2,match.getSecondTeamId());
        ps.setDate(3,(Date) match.getMatchDate());
        ps.setString(4,match.getVenue());
        ps.setString(5,match.getResult());
        ps.setString(6,match.getStatus());
        ps.setInt(7, match.getWinnerTeamId());
        ps.executeUpdate();
        }
    }

    @Override
    public void deleteMatch(int matchId) throws SQLException {
        String sql="delete from matches where match_id=?";
        try(PreparedStatement ps=connection.prepareStatement(sql)){
            ps.setInt(1,matchId);
            ps.executeUpdate();
        }
    }

    @Override
    public List<Match> getAllMatches() throws SQLException{
        List<Match> list=new ArrayList<>();
        String sql="select * from matches";
        try(Statement st=connection.createStatement();
            ResultSet rs=st.executeQuery(sql)){
                while(rs.next()){
                    Match m=new Match(rs.getInt(1), rs.getInt(2), rs.getInt(3), rs.getDate(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getInt(8)); 
                    list.add(m);
                }
                
            }
            return list;
    }
}


