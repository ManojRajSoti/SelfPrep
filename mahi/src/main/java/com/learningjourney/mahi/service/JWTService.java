package com.learningjourney.mahi.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PreDestroy;
import org.hibernate.validator.internal.constraintvalidators.bv.time.futureorpresent.AbstractFutureOrPresentInstantBasedValidator;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.Map;
import java.util.Objects;

@Service
public class JWTService {
    private final String SECRET_KEY =
            "mysecretkeymysecretkeymysecretkey123456";

    public String generateToken(Map<String, Object> role, String username){
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+1000*60*60))
                .signWith(getSignKey(),SignatureAlgorithm.HS256)
                .compact();
    }

 private Claims extractAllClaims(String token){
        return Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
 }

 public String extractUserName(String token){
        return extractAllClaims(token)
                .getSubject();
 }

  private Key getSignKey(){
        byte[] byteToken=SECRET_KEY.getBytes();
        return Keys.hmacShaKeyFor(byteToken);
  }

  public boolean validateToken(String token,String username){
        String extractedUserName=extractUserName(token);
        return extractedUserName.equals(username);
  }
}
