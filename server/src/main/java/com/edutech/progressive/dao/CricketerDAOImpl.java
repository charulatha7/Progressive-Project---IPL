package com.edutech.progressive.dao;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.config.DatabaseConnectionManager;
import com.edutech.progressive.entity.Cricketer;

public class CricketerDAOImpl implements CricketerDAO{
    private Connection connection;
    public CricketerDAOImpl() throws SQLException{
        this.connection = DatabaseConnectionManager.getConnection();
    }

    public CricketerDAOImpl(Connection connection){
        this.connection=connection;
    }
    @Override
    public int addCricketer(Cricketer cricketer) throws SQLException{
        String sql="insert into cricketer(cricketer_name,age,nationality,experience,role,total_runs,total_wickets,team_id) values(?,?,?,?,?,?,?,?)";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1,cricketer.getCricketerName());
        ps.setInt(2,cricketer.getAge());
        ps.setString(3,cricketer.getNationality());
        ps.setInt(4,cricketer.getExperience());
        ps.setString(5,cricketer.getRole());
        ps.setInt(6,cricketer.getTotalRuns());
        ps.setInt(7,cricketer.getTotalWickets());
        ps.setInt(8, cricketer.getTeamId());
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
    public Cricketer getCricketerById(int cricketerId) throws SQLException {
        String sql="select * from cricketer where cricketer_id=?";
        try(PreparedStatement ps=connection.prepareStatement(sql)){
            ps.setInt(1,cricketerId);
            try(ResultSet rs=ps.executeQuery()){
                if(rs.next()){
                    Cricketer c=new Cricketer(rs.getInt(1), rs.getInt(2), rs.getString(3), rs.getInt(4), rs.getString(5), rs.getInt(6), rs.getString(7), rs.getInt(8),rs.getInt(9));
                    return c;
                }
            }
        }
        return null;
    }

    @Override
    public void updateCricketer(Cricketer cricketer) throws SQLException {
        
    }

    @Override
    public void deleteCricketer(int cricketerId) throws SQLException{
        String sql="delete from cricketer where cricketer_id=?";
        try(PreparedStatement ps=connection.prepareStatement(sql)){
            ps.setInt(1,cricketerId);
            ps.executeUpdate();
        }
    }


    @Override
    public List<Cricketer> getAllCricketers() throws SQLException {
        List<Cricketer> cricketers=new ArrayList<>();
        String sql="select * from cricketer";
        try(Statement st=connection.createStatement();
            ResultSet rs=st.executeQuery(sql)){
                while(rs.next()){
                    Cricketer c=new Cricketer(rs.getInt(1), rs.getInt(2), rs.getString(3), rs.getInt(4), rs.getString(5), rs.getInt(6), rs.getString(7), rs.getInt(8),rs.getInt(9));
                    cricketers.add(c);
                }
                
            }
            return cricketers;
        }
    }


