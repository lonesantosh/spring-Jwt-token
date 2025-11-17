package com.nt.util;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	private final long Exp_time=1000*60*2;//1 hour expired 1000*60*60;
	private final String secret="my-super-secret-key-yhat-is-long-enough-123456789";		
	private final SecretKey key=Keys.hmacShaKeyFor(secret.getBytes());		
			
	public String generateToken(String username) {
		
		return Jwts.builder()
		.setSubject(username)
		.setIssuedAt(new Date())
		.setExpiration(new Date(System.currentTimeMillis()+Exp_time))
		.signWith(key, SignatureAlgorithm.HS256)
		.compact(); 
		
	}
//		public String extractUsername(String token) {
//			Claims body=Jwts.parserBuilder()
//			.setSigningKey(key)
//			.build()
//			.parseClaimsJws(token)
//			.getBody();
//			
//			return body.getSubject();
//		}
	public String extractUsername(String token) {
		//Claims body=extracted(token);
		
		return 	extracted(token).getSubject();	
	}
	private Claims extracted(String token) {
		return Jwts.parserBuilder()
		.setSigningKey(key)
		.build()
		.parseClaimsJws(token)
		.getBody();
	}
		public boolean ValidateToken(String username,UserDetails userDetails,String token) {
		return username.equals(userDetails.getUsername()) && !isTokenExpired(token);	
		}

		private boolean isTokenExpired(String token) {
		return 	extracted(token).getExpiration().before(new Date());
		}
}
