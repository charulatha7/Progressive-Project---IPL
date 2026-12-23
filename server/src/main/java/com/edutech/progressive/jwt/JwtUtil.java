package com.edutech.progressive.jwt;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.oauth2.resource.OAuth2ResourceServerProperties.Jwt;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.edutech.progressive.entity.User;
import com.edutech.progressive.repository.UserRepository;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Component 
public class JwtUtil {
    private static  final String SECRET="secretKey000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
    private static final int EXPIRATION_TIME=1000*60*60*10;
    @Autowired 
    private UserRepository userRepository;

    public String extractUsername(String token){
        Claims claims=extractAllClaims(token);
        return claims==null?null: claims.getSubject();
    }
    public Date extractExpiration(String token){
        Claims claims=extractAllClaims(token);
        return claims==null?null:claims.getExpiration();
    }
    public Claims extractAllClaims(String token){
        Claims claims=Jwts.parser().setSigningKey("SECRET").parseClaimsJws(token).getBody();
        return claims;
    }
    public String generateToken(String username){
        User user=userRepository.findByUsername(username);
        Map<String,Object> claims=new HashMap<>();
        claims.put("role",user.getRole());
        return Jwts.builder()
                   .setClaims(claims)
                   .setSubject(username)
                   .setIssuedAt(new Date(System.currentTimeMillis()))
                   .setExpiration(new Date(System.currentTimeMillis()+EXPIRATION_TIME))
                   .signWith(SignatureAlgorithm.HS256,SECRET)
                   .compact();
    }
    public boolean isTokenExpired(String token){
        Date expDate=extractExpiration(token);
        if(expDate.before(new Date())){
                return true;
        }
        return false;
    }
    public boolean validateToken(String token,UserDetails userDetails){
        String username=extractUsername(token);
        if(userDetails.getUsername().equals(username) && !isTokenExpired(token)){
            return true;
        }
        return false;
    }
}