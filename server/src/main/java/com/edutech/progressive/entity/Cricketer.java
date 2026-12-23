package com.edutech.progressive.entity;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Transient;

@Entity
public class Cricketer implements Comparable<Cricketer>{
    @Id 
    @GeneratedValue 
    protected  int cricketerId;
    // @Column(name="team_id",insertable=false,updatable=false)
    @Transient 
    protected int teamId;
    protected  String cricketerName;
    protected  int age;
    protected  String nationality;
    protected  int experience;
    protected  String role;
    protected  int totalRuns;
    protected  int totalWickets;
    @ManyToOne ()
    @JoinColumn (name="team_id")
    protected Team team;
    public Cricketer(){

    }
    public Cricketer(int cricketerId, int teamId, String cricketerName, int age, String nationality, int experience,
            String role, int totalRuns, int totalWickets) {
        this.cricketerId = cricketerId;
        this.teamId = teamId;
        this.cricketerName = cricketerName;
        this.age = age;
        this.nationality = nationality;
        this.experience = experience;
        this.role = role;
        this.totalRuns = totalRuns;
        this.totalWickets = totalWickets;
    }
    public int getCricketerId() {
        return cricketerId;
    }
    public int getTeamId() {
        return teamId;
    }
    public String getCricketerName() {
        return cricketerName;
    }
    public int getAge() {
        return age;
    }
    public String getNationality() {
        return nationality;
    }
    public int getExperience() {
        return experience;
    }
    public String getRole() {
        return role;
    }
    public int getTotalRuns() {
        return totalRuns;
    }
    public int getTotalWickets() {
        return totalWickets;
    }
    public void setCricketerId(int cricketerId) {
        this.cricketerId = cricketerId;
    }
    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }
    public void setCricketerName(String cricketerName) {
        this.cricketerName = cricketerName;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public void setNationality(String nationality) {
        this.nationality = nationality;
    }
    public void setExperience(int experience) {
        this.experience = experience;
    }
    public void setRole(String role) {
        this.role = role;
    }
    public void setTotalRuns(int totalRuns) {
        this.totalRuns = totalRuns;
    }
    public void setTotalWickets(int totalWickets) {
        this.totalWickets = totalWickets;
    }
    @Override
    public int compareTo(Cricketer o) {
        return Integer.compare(this.experience, o.experience);
    }
    public Team getTeam() {
        return team;
    }
    public void setTeam(Team team) {
        this.team = team;
    }
    

    
}