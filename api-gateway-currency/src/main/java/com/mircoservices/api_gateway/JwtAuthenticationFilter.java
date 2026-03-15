package com.mircoservices.api_gateway;

import java.util.List;

//import org.apache.hc.core5.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.context.SecurityContextImpl;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;

import reactor.core.publisher.Mono;

@Component
public class JwtAuthenticationFilter implements WebFilter {
	
	@Autowired
	private JwtService jwtService;

	@Override
	public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
		
		String path = exchange.getRequest().getPath().value();
	    if ("/auth".equals(path)) {
	        return chain.filter(exchange); // Allow /auth without JWT
	    }
		
		String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
		
		if (authHeader == null || !authHeader.startsWith("Bearer ")) {
		    exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
		    return exchange.getResponse().setComplete();
		}
		
		String token = authHeader.substring(7);
        String userName = jwtService.extractUsernameFromToken(token);
		
		if (!jwtService.isValidToken(token)) {
		    exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
		    return exchange.getResponse().setComplete();
		}
        
        
        

        	
        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userName, null, List.of());
        SecurityContextImpl contextImpl = new SecurityContextImpl(authToken);
        	
        	
        return chain.filter(exchange).contextWrite(ReactiveSecurityContextHolder.withSecurityContext(Mono.just(contextImpl)));

	}

}
