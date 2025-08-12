package com.home.configuration;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import com.home.entity.Users;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil
{
	private String key="Kyahongaaagepatanahilekinbhagwanprpurabharsohahainkikuchtohsochaahihongamereliye";
	private SecretKey  keys=Keys.hmacShaKeyFor(key.getBytes());
	
	public String generateToken(String email)
	{
		return Jwts.builder()
				.setSubject(email).
				setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis()+ 60*60*1000))
				.signWith(keys, SignatureAlgorithm.HS256)
				.compact();
	}

	public String extractEmail(String token)
	{
		
		return extractClaims(token).getSubject();
	}
	
	private Claims extractClaims(String token)
	{
		return Jwts.parserBuilder().setSigningKey(keys).build().parseClaimsJws(token).getBody();
	}

	public boolean validateEmail(String userEmail, Users users, String token)
	{
		
		return (userEmail.equals(users.getEmail()) && ! isTokenExpired(token));
	}

	private boolean isTokenExpired(String token) {
		
		return extractClaims(token).getExpiration().before(new Date());
	}
	
}
