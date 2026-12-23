package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.repository.CricketerRepository;
import com.edutech.progressive.service.CricketerService;
@Service 
public class CricketerServiceImplJpa implements CricketerService {
    private CricketerRepository cricketerRepository;
    

    public CricketerServiceImplJpa(CricketerRepository cricketerRepository) {
        this.cricketerRepository = cricketerRepository;
    }
    @Override 
    public List<Cricketer> getAllCricketers() throws SQLException  {
        return cricketerRepository.findAll();
    }
    @Override 
    public Integer addCricketer(Cricketer cricketer) throws SQLException{
       return cricketerRepository.save(cricketer).getCricketerId();
    }
    @Override 
    public List<Cricketer> getAllCricketersSortedByExperience() throws SQLException {
        List<Cricketer> sorted=getAllCricketers();
        sorted.sort(Comparator.comparing(Cricketer::getExperience));
        return sorted;
    }
    @Override 
    public void deleteCricketer(int cricketerId) throws SQLException{
        if(cricketerRepository.existsById(cricketerId)){
            cricketerRepository.deleteById(cricketerId);
        }
    }
    @Override 
    public void updateCricketer(Cricketer cricketer){
        if(cricketerRepository.existsById(cricketer.getCricketerId())){
            Cricketer c=cricketerRepository.findById(cricketer.getCricketerId()).get();
            //c.setCricketerId(cricketer.getCricketerId());
            // c.setExperience(cricketer.getExperience());
            // cricketerRepository.save(c);
            cricketerRepository.save(cricketer);
        }
    }
    @Override 
    public Cricketer getCricketerById(int cricketerId) {
        return cricketerRepository.findByCricketerId(cricketerId);
    }
    @Override 
    public List<Cricketer> getCricketersByTeam(int teamId) {
        return cricketerRepository.findByTeam_TeamId(teamId);
    }
}