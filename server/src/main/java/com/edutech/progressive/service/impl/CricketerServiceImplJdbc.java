package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.edutech.progressive.dao.CricketerDAO;
import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.service.CricketerService;

public class CricketerServiceImplJdbc implements CricketerService {
    private CricketerDAO cricketerDAO;

    
    public CricketerServiceImplJdbc(CricketerDAO cricketerDAO) {
        this.cricketerDAO = cricketerDAO;
    }

    @Override
    public List<Cricketer> getAllCricketers() throws SQLException  {
        return cricketerDAO.getAllCricketers();
    }

    @Override
    public Integer addCricketer(Cricketer cricketer) throws SQLException{
       return cricketerDAO.addCricketer(cricketer);
    }

    @Override
    public List<Cricketer> getAllCricketersSortedByExperience() throws SQLException {
        List<Cricketer> cricketer=cricketerDAO.getAllCricketers();
        cricketer.sort(Comparator.comparingInt(Cricketer::getExperience));
        return cricketer;
    }
    public void deleteCricketer(int cricketerId) throws SQLException{
        cricketerDAO.deleteCricketer(cricketerId);
    }
    public Cricketer getCricketById(int cricketId) throws SQLException{
        return cricketerDAO.getCricketerById(cricketId);
    }

}