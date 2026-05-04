package com.edteam.restaurant_reservation.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.edteam.restaurant_reservation.security.TokenProvider;
import com.edteam.restaurant_reservation.security.JWTConfigurer;

@Configuration
public class WebSecurityConfig {

	private final TokenProvider tokenProvider;
	
	public WebSecurityConfig(TokenProvider tokenProvider) {
		this.tokenProvider = tokenProvider;
	}
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http
			.cors(Customizer.withDefaults()) //CORS controla cómo los recursos web son solicitados desde diferentes dominios
			.csrf(AbstractHttpConfigurer::disable) // CSRF no es necesaria en aplicaciones que utilizan token JWT para autenticación
			.authorizeHttpRequests((authz) -> authz
					.requestMatchers("/auth/sign-up", "/auth/sign-in").permitAll()
					.requestMatchers("/api/v1/swagger-ui/**", "/v3/api-docs/**", 
							"/swagger-ui.html", "/swagger-ui/**", "/webjars/**").permitAll()
					.anyRequest().authenticated()
			)
			//Configura la gestión de sesiones para que no se guarden en el servidor
			.sessionManagement(h-> h.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
			// Añade el JWTConfigurer para manejar la autenticación basada en token JWT
			.with(new JWTConfigurer(tokenProvider), Customizer.withDefaults());
		
		return http.build();
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	
	@Bean
	public AuthenticationManager authenticationManager(
			HttpSecurity http,
			PasswordEncoder passwordEncoder,
			UserDetailsService userDetailsService) throws Exception {

		AuthenticationManagerBuilder builder = http.getSharedObject(AuthenticationManagerBuilder.class);
		builder.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder);
		
		return builder.build();
	}
	
}
