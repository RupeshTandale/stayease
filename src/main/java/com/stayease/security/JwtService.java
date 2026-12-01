package com.stayease.security;

import java.util.Date;

import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
	
	@Value("${app.jwt.secret}")
	private String secret;
	
	@Value("${app.jwt.expiration}")
	private long expiration;
	
	private SecretKey getSigningKey() {
		byte[] keyBytes = Decoders.BASE64.decode(secret);
		return Keys.hmacShaKeyFor(keyBytes);
	}
	
	public String generateToken(UserDetails userDetails) {
		
		Date now = new Date();
		
		Date expiry = new Date(now.getTime() + expiration);
		
		return Jwts.builder()
				   .subject(userDetails.getUsername())
				   .issuedAt(now)
				   .expiration(expiry)
				   .signWith(getSigningKey())
				   .compact();
		
	}
	
	private Claims extractAllClaims(String token) {
		return Jwts.parser()
				   .verifyWith(getSigningKey())
				   .build()
				   .parseSignedClaims(token)
				   .getPayload();
	}
	
	public String extractUsername(String token) {
		return extractAllClaims(token).getSubject();
	}
	
	public boolean isTokenValid(String token, UserDetails userDetails) {
		String userName = extractUsername(token);
		
		return userName.equals(userDetails.getUsername()) 
				&& extractAllClaims(token).getExpiration().after(new Date());
	}

}
