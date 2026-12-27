package com.example.demo.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	@Bean
	InMemoryUserDetailsManager userDetailsManager() {
		UserDetails john = User.builder()
				.username("john")
				.password("{bcrypt}$2a$12$qUMD8.mT4hpu4sFyD3652Odaj9wh/yPpz79jK3SmeT.pgd6mGIMW.")
				.roles("EMPLOYEE")
				.build();
		UserDetails mary = User.builder()
				.username("mary")
				.password("{bcrypt}$2a$12$Fk34et4H49wRCSx.c/ZtBuNSeuDQDWXdePBdfxQC7yaWAb96A1jNu")
				.roles("EMPLOYEE", "MANAGER")
				.build();
		UserDetails susan = User.builder()
				.username("susan")
				.password("{bcrpt}$2a$12$Mom3XKkqA0E6fhuKNPZr3.QaZr0UbSnxjG5Ag5hJohM0AVdeh8HNi")
				.roles("EMPLOYEE", "MANAGER", "ADMIN")
				.build();
		return new InMemoryUserDetailsManager(john, mary, susan);
	}

	// restrict access based on HTTP method and end point /path
	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.authorizeHttpRequests(configurer -> configurer
				.requestMatchers(HttpMethod.GET, "/api/employees").hasRole("EMPLOYEE")
				.requestMatchers(HttpMethod.GET, "/api/employees/**").hasRole("EMPLOYEE")
				.requestMatchers(HttpMethod.POST, "/api/employees").hasRole("MANAGER")
				.requestMatchers(HttpMethod.PUT, "/api/employees").hasRole("MANAGER")
				.requestMatchers(HttpMethod.PUT, "/api/employees/**").hasRole("MANAGER")
				.requestMatchers(HttpMethod.DELETE, "/api/employees/**").hasRole("ADMIN"));
		// use HTTP basic authentication
		http.httpBasic(Customizer.withDefaults());

		// disable CSRF
		http.csrf(csrf -> csrf.disable());
		return http.build();
	}
}
