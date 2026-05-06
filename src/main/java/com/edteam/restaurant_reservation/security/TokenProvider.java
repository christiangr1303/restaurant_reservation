package com.edteam.restaurant_reservation.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.GrantedAuthority;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;

import java.security.Key;
import java.util.Collections;
import java.util.Date;
import java.util.List;

@Component
public class TokenProvider {
	
	// Inyecta el valor del secreto JWT desde la configuracion
	@Value("${jwt.secret}")
	private String jwtSecret;
	
	// Inyecta el tiempo de validez del token JWT en segundos
	@Value("${jwt.validity-in-seconds}")
	private Long jwtValidityInSeconds;
	
	// Almacena la clave generada a partir del secreto JWT
	private Key key;
	
	// Almacena la clave generada a patir del secreto JWT
	private JwtParser jwtParser;
	
	// Inicializa la clave y el parser JWT con la clave secreta
	// La clave se deriva del secreto configurado y se utiliza para firmar y verificar los tokens JWT
	@PostConstruct // Se ejecuta una sola vez al iniciar la app
	public void init() {
		key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret)); // De string -> Key(objeto criptográfico)
		jwtParser = Jwts.parserBuilder().setSigningKey(key).build(); // Sirve para leer token, verificar firma y validar
	}
	
	// Este token se utiliza para identificar y autenticar al usuario en solicitudes
	// futuras sin necesidad de que el usuario inicie sesión nuevamente
	public String createAccessToken(Authentication authentication) {
		String role = authentication
				.getAuthorities().stream()
				.findFirst().orElseThrow(RuntimeException::new).getAuthority();
		
		return Jwts.builder()
				.setSubject(authentication.getName())
				.claim("role", role)
				.setExpiration(new Date(System.currentTimeMillis() + jwtValidityInSeconds * 1000))
				.signWith(key, SignatureAlgorithm.HS256) //SignatureAlgorithm.HS512
				.compact();
	}
	
	// Obtener autenticación:
	// Extrae la información del token JWT, como el nombre de usuario y el rol,
	// Y crea un objeto de autenticación que se utiliza para verificar
	// los permisos del usuario en la aplicación
	public Authentication getAuthentication(String token) {
		Claims claims = jwtParser.parseClaimsJws(token).getBody(); // Decodifica el JWT usando mi key
		String role = claims.get("role").toString();
		
		// Convierte a formato SpringSecurity
		List<GrantedAuthority> authorities = Collections.singletonList(new SimpleGrantedAuthority(role));
		
		User principal = new User(claims.getSubject(),"", authorities);
		
		// Crea un authentication ya autenticado
		return new UsernamePasswordAuthenticationToken(principal, token, authorities);
	}
	
	// Validar tokens JWT
	public boolean validateToken(String token) {
		try {
			jwtParser.parseClaimsJws(token);
			return true;
		} catch (JwtException e) {
			return false;
		}
	}
	
}
