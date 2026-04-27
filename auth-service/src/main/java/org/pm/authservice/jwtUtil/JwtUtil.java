package org.pm.authservice.jwtUtil;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;

@Component
public class JwtUtil {
  @Value("${jwt.secret}")
  private String jwtSecret;

  private SecretKey getSecretKey(){
    byte[] byteArray = Decoders.BASE64.decode(jwtSecret);
    return Keys.hmacShaKeyFor(byteArray);
  }

  public String generateToken(String email ,String role){
    return Jwts.builder()
            .subject(email)
            .claim("role",role)
            .issuedAt(new Date(System.currentTimeMillis()))
            .expiration(new Date(System.currentTimeMillis()+(24*60*60*100)))
            .signWith((SecretKey) getSecretKey())
            .compact();
  }



  public boolean validateToken(String token){
    try{
    Claims isValid = Jwts.parser()
            .verifyWith((SecretKey) getSecretKey())
            .build()
            .parseSignedClaims(token).getPayload();
    System.out.println(isValid);
    return true;
    } catch (SecurityException e){
      throw new JwtException("Invalid Token");
    } catch (JwtException e){
      throw new JwtException("Token Expired");
    }
  }
}
