package com.example.demo.security;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	 @Bean
	 public UserDetailsManager userDetailsManager(DataSource dataSource) {
		 
		 JdbcUserDetailsManager theUserDetailsManager = new JdbcUserDetailsManager(dataSource);
		 theUserDetailsManager
		 .setUsersByUsernameQuery("select userid, pwd, active from members where userid=?");
		 theUserDetailsManager
		 .setAuthoritiesByUsernameQuery("select userid, role from roles where userid=?");
		 return theUserDetailsManager;
	 }
	 
	 //restrict access based on HTTP method and end point /path
	 @Bean
	 SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
		 http.authorizeHttpRequests(configurer -> configurer
				 .requestMatchers(HttpMethod.GET,"/api/employees").hasRole("EMPLOYEE")
				 .requestMatchers(HttpMethod.GET,"/api/employees/**").hasRole("EMPLOYEE")
				 .requestMatchers(HttpMethod.POST,"/api/employees").hasRole("MANAGER")
				 .requestMatchers(HttpMethod.PUT,"/api/employees").hasRole("MANAGER")
				 .requestMatchers(HttpMethod.PUT,"/api/employees/**").hasRole("MANAGER")
				 .requestMatchers(HttpMethod.DELETE,"/api/employees/**").hasRole("ADMIN")
				 .requestMatchers(HttpMethod.GET,"/actuator/**").hasRole("ADMIN")
				 .requestMatchers(HttpMethod.GET,"/swagger-ui/").hasRole("ADMIN")
				 );
		 //use HTTP basic authentication
		 http.httpBasic(Customizer.withDefaults());
		 
		 //disable CSRF
		 http.csrf(csrf->csrf.disable());
		 return http.build();
	 }
}
