package com.edutech.progressive.entity;

import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
@Entity(name="matches")
public class Match {
    @Id @GeneratedValue 
    protected  int matchId;

    //@Column(name="first_team_id",insertable=false,updatable=false)
    @Transient 
    protected  int firstTeamId;

    //@Column(name="second_team_id",insertable=false,updatable=false)
    @Transient 
    protected  int secondTeamId;

    @Temporal (TemporalType.DATE)
    protected  Date matchDate;
    protected  String venue;
    protected  String result;
    protected  String status;

    //@Column(name="winner_team_id",insertable=false,updatable=false)
    @Transient 
    protected  int winnerTeamId;
    @ManyToOne (cascade = CascadeType.MERGE)
    @JoinColumn (name="first_team_id")
    protected Team firstTeam;
    @ManyToOne (cascade=CascadeType.MERGE)
    @JoinColumn (name="second_team_id")
    protected Team secondTeam;
    @ManyToOne (cascade = CascadeType.MERGE)
    @JoinColumn (name="winner_team_id")
    protected Team winnerTeam;
    
    public Match(){

    }
    public Match(int matchId, int firstTeamId, int secondTeamId, Date matchDate, String venue, String result,
            String status, int winnerTeamId) {
        this.matchId = matchId;
        this.firstTeamId = firstTeamId;
        this.secondTeamId = secondTeamId;
        this.matchDate = matchDate;
        this.venue = venue;
        this.result = result;
        this.status = status;
        this.winnerTeamId = winnerTeamId;
    }
    public int getMatchId() {
        return matchId;
    }
    public void setMatchId(int matchId) {
        this.matchId = matchId;
    }
    public Integer getFirstTeamId() {
        return firstTeamId;
    }
    public void setFirstTeamId(int firstTeamId) {
        this.firstTeamId = firstTeamId;
    }
    public Integer getSecondTeamId() {
        return secondTeamId;
    }
    public void setSecondTeamId(int secondTeamId) {
        this.secondTeamId = secondTeamId;
    }
    public Date getMatchDate() {
        return matchDate;
    }
    public void setMatchDate(Date matchDate) {
        this.matchDate = matchDate;
    }
    public String getVenue() {
        return venue;
    }
    public void setVenue(String venue) {
        this.venue = venue;
    }
    public String getResult() {
        return result;
    }
    public void setResult(String result) {
        this.result = result;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public Integer getWinnerTeamId() {
        return winnerTeamId;
    }
    public void setWinnerTeamId(int winnerTeamId) {
        this.winnerTeamId = winnerTeamId;
    }
    
    
}