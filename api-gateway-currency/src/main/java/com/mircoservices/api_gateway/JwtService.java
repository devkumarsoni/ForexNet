package com.mircoservices.api_gateway;


import java.security.Key;
//import java.security.Key;
//import java.util.Base64.Decoder;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
//import io.jsonwebtoken.io.Decoder;


@Service
public class JwtService {
	
	@Value("${app.jwt.secret}")
	private String jwtSecret;
	
	@Value("${app.jwt.expiration}")
	private long jwtExpiration;
	
	@Value("${app.jwt.refresh-expiration}")
	private long refreshExpiration;
	
	public static final String TOKEN_PREFIX = "Bearer :";
	
	
	public String generateAccessToken() {
		Date now = new Date();
		Date expiryDate = new Date(now.getTime() + jwtExpiration);
		
		return Jwts.builder()
				.header()
				.add("type", "JWT")
				.and()
				.subject("Admin")
				.issuedAt(now)
				.expiration(expiryDate)
				.signWith(getSignInKey())
				.compact();
	}
	
	public String generateRefreshToken() {
		Date now = new Date();
		Date expiryDate = new Date(now.getTime() + refreshExpiration);
		
		Map<String, String> claims = new HashMap<String, String>();
		claims.put("tokenType", "refresh");
		
		return Jwts.builder()
				.header()
				.add("type", "JWT")
				.and()
				.subject("Admin")
				.claims(claims)
				.issuedAt(now)
				.expiration(expiryDate)
				.signWith(getSignInKey())
				.compact();
	}
	
	public boolean isValidToken(String token) {
		String userName = extractUsernameFromToken(token);
		
		if(!userName.equals("Admin")) {
			return false;
		}
		
		try {
			Jwts.parser().verifyWith(getSignInKey()).build().parseSignedClaims(token);
			return true;
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		
		return false;
	}
	
	public boolean isRefreshToken(String token) {
		Claims claims = Jwts.parser().verifyWith(getSignInKey()).build().parseSignedClaims(token).getPayload();
		
		return "regresh".equals(claims.get("tokenType"));
	}

	private SecretKey getSignInKey() {
		byte[] keyBytes = Decoders.BASE64.decode(jwtSecret);
		
		return Keys.hmacShaKeyFor(keyBytes);
	}
	
	public String extractUsernameFromToken(String token) {
		return Jwts.parser()
				.verifyWith(getSignInKey()).build().parseSignedClaims(token).getPayload().getSubject();
	}
	
	public String getSecret() {
		return jwtSecret;
	}
	

}
