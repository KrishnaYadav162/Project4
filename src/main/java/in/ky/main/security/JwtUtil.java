package in.ky.main.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	
	private final String secret="adkajleirjgclddlrfkepkflvnksljdifhoeuhdivlaiwweyfgaowifeyhiughv";
	private final long expiration=1000*60*60;
	
	public String generateToken(UserDetails userDetails) {
		return Jwts.builder()
				.subject(userDetails.getUsername())
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis()+expiration))
				.signWith(Keys.hmacShaKeyFor(secret.getBytes()))
				.compact();
	}
	
	public String extractUsername(String token) {
		
		SecretKey key=Keys.hmacShaKeyFor(secret.getBytes());
		Claims claims=Jwts.parser()
				.verifyWith(key)
				.build()
				.parseSignedClaims(token)
				.getPayload();
		return claims.getSubject();
	}
	
	public boolean validateToken(String Token ,UserDetails userDetails ) {
		String username=extractUsername(Token);
		return username.equals(userDetails.getUsername());
	}

}
