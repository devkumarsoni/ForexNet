package com.mircoservices.api_gateway;

import java.beans.BeanProperty;
import java.util.List;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.SecurityWebFiltersOrder;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.oauth2.jwt.NimbusReactiveJwtDecoder;
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.web.cors.CorsConfiguration;

import com.netflix.discovery.converters.Auto;

import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Configuration
@EnableWebFluxSecurity
public class ApiGatewayConfiguration {
	
	@Autowired
	private JwtService jwtService;
	
	@Autowired
	private JwtAuthenticationFilter authenticationFilter;

	@Bean
	public RouteLocator gatewayRouter(RouteLocatorBuilder builder) {
		return builder.routes()
				.route(p -> p.path("/currency-exchange/**").uri("lb://currency-exchange"))
				.route(p -> p.path("/currency-conversion/**").uri("lb://currency-conversion"))
				.route(p -> p.path("/currency-conversion-feign/**").uri("lb://currency-conversion"))
				.route(p -> p.path("/trade/**").uri("lb://trade-service"))
				.route(p -> p.path("/settle/**").uri("lb://settlement-service"))
				.route(p -> p.path("/netting/**").uri("lb://netting-service"))
				.route(p -> p.path("/swift/**").uri("lb://swift-message-service"))
				.build();
	}
	
	@Bean
	public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
	    return http
	            .csrf(csrf -> csrf.disable())
	            .cors(cors -> cors.configurationSource(request -> {
	                CorsConfiguration config = new CorsConfiguration();
	                config.setAllowedOrigins(List.of("http://localhost:4200")); // Angular frontend
	                config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
	                config.setAllowedHeaders(List.of("*"));
	                config.setAllowCredentials(true);
	                return config;
	            }))
	            .httpBasic().disable()
	            .formLogin().disable()
	            .authorizeExchange(
	                req -> req
	                        .pathMatchers("/auth").permitAll()
	                        .anyExchange().authenticated())
	            .addFilterAt(authenticationFilter, SecurityWebFiltersOrder.AUTHENTICATION)
	            .build();
	}

}
