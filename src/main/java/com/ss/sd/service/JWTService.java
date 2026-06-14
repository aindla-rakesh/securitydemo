package com.ss.sd.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JWTService {

    private String secrctkey ="";
    public JWTService() throws NoSuchAlgorithmException {
        KeyGenerator keyGen=KeyGenerator.getInstance("HmacSHA256");
        SecretKey sk=keyGen.generateKey();
         secrctkey= Base64.getEncoder().encodeToString(sk.getEncoded());
        System.out.println("secrctkey>>>>>>>>>>>>>>>>>>>"+secrctkey);
        System.out.println("Generated Secret Key: " + secrctkey);
    }


    public ResponseEntity<String> generatToken(String username) {
        Map<String, Object> userMap = new HashMap<>();
        userMap.put("username", username); // Add username to claims
        String token = Jwts.builder().addClaims(userMap)
                .setSubject(username)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10))
                .signWith(geykey()).compact();
        System.out.println("Generated Token: " + token);
        return ResponseEntity.ok(token);
    }

    private Key geykey() {
        return Keys.hmacShaKeyFor(secrctkey.getBytes()); // Use raw string bytes
    }

    public String extractUsername(String token) {
    return extreactClaim(token, Claims::getSubject);
    }


    public <T> T extreactClaim(String token, java.util.function.Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(geykey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    private Date extractExpiration(String token) {
        return extreactClaim(token, Claims::getExpiration);
    }
}