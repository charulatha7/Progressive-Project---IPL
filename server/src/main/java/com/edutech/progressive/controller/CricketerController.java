package com.edutech.progressive.controller;

import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.service.CricketerService;
import com.edutech.progressive.service.impl.CricketerServiceImplJpa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController 
@RequestMapping ("/cricketer")
public class CricketerController {
    @Autowired 
    private CricketerService cricketerService;
    @GetMapping 
    public ResponseEntity<List<Cricketer>> getAllCricketers() {
        try{
        return ResponseEntity.ok(cricketerService.getAllCricketers());
        }catch(Exception e){
            return ResponseEntity.status(500).body(null);
        }
    }
    @GetMapping("/{cricketerId}")
    public ResponseEntity<Cricketer> getCricketerById(@PathVariable ("cricketerId")int cricketerId) {
        try{
        return ResponseEntity.ok(cricketerService.getCricketerById(cricketerId));
        }catch(Exception e){
            return ResponseEntity.status(500).body(null);
        }
    }
    @PostMapping 
    public ResponseEntity<Integer> addCricketer(@RequestBody Cricketer cricketer) {
        try{
            Integer id=cricketerService.addCricketer(cricketer);
        return ResponseEntity.status(201).body(id);
        }catch(Exception e){
            return ResponseEntity.status(500).body(null);
        }
    }
    @PutMapping ("/{cricketerId}")
    public ResponseEntity<Void> updateCricketer(@PathVariable ("cricketerId")int cricketerId, @RequestBody Cricketer cricketer) {
        try{
            cricketer.setCricketerId(cricketerId);
        cricketerService.updateCricketer(cricketer);
        return ResponseEntity.status(200).body(null);
        }catch(Exception e){
            return ResponseEntity.status(500).body(null);
        }
    } 
    @DeleteMapping ("{cricketerId}")
    public ResponseEntity<Void> deleteCricketer(@PathVariable ("cricketerId")int cricketerId) {
        try{
        cricketerService.deleteCricketer(cricketerId);
        return ResponseEntity.status(204).body(null);
        }catch(Exception e){
            return ResponseEntity.status(500).body(null);
        }
    }
    @GetMapping ("/team/{teamId}")
    public ResponseEntity<List<Cricketer>> getCricketersByTeam(@PathVariable ("teamId") int teamId) {
        try{
        return ResponseEntity.ok(cricketerService.getCricketersByTeam(teamId));
        }catch(Exception e){
            return ResponseEntity.status(500).body(null);
        }
    }
}