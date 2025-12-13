package org.example.security.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;

@Profile("dev-rest")
@Service
public class JwtSecurityService {

	@Value("${jwt.secret}")
	private String secretKey;

	@Value("${jwt.expiration}")
	private long expirationTime;

	private Key getSigningKey() {
		return Keys.hmacShaKeyFor(secretKey.getBytes());
	}

	public String generateToken(Authentication authentication) {
		var personLoginDto = (UserDetails) authentication.getPrincipal();
		return Jwts.builder()
				   .setSubject(personLoginDto.getUsername())
				   .setIssuedAt(new Date())
				   .setExpiration(new Date(System.currentTimeMillis() + expirationTime))
				   .signWith(getSigningKey(), SignatureAlgorithm.HS256)
				   .compact();
	}

	private Claims getClaims(String token) {
		return Jwts.parser()
				   .setSigningKey(getSigningKey())
				   .build()
				   .parseClaimsJws(token)
				   .getBody();
	}

	public String extractUserName(String token) {
		return getClaims(token).getSubject();
	}

	private boolean isTokenExpired(String token) {
		return getClaims(token).getExpiration().before(new Date());
	}

	public boolean isTokenValid(String token, UserDetails userDetails) {
		return extractUserName(token).
				equals(userDetails.getUsername()) && !isTokenExpired(token);
	}
}
