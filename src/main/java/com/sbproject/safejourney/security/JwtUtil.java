package com.sbproject.safejourney.security;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

//for token generation we use this
@Component
public class JwtUtil {
	

    // ✅ Must be 32+ characters
    private final String SECRET = "mysecretkeymysecretkeymysecretkey";

    // ✅ Create key Converts String → Key object
    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    // ✅ Generate Token 👉 Runs when user logs in
    public String generateToken(String email) {
        return Jwts.builder() //Starts creating token
                .setSubject(email) //Stores user email inside token
                .setIssuedAt(new Date())//Token creation time
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))//Token valid for 1 hour
                .signWith(getSigningKey())   //Signature = HMACSHA256("abc.xyz" + SECRET_KEY)
                .compact();//Converts into final token string
    }

    // ✅ Extract Email
    public String extractEmail(String token) {
        return Jwts.parserBuilder()   // Prepares JWT to be decoded
                .setSigningKey(getSigningKey())//Uses same key used during signing and Verifies token is not tampered
                .build()//finalizes parser setup
                .parseClaimsJws(token) //decodes token by validating signature+expiry if invalid throw error
                .getBody()//extracts data part(payload) ex:
                //{
//                "sub": "shiva@gmail.com",
//                "exp": 1234567890
//                }
                .getSubject(); 
                //"shiva@gmail.com"
    }
}
