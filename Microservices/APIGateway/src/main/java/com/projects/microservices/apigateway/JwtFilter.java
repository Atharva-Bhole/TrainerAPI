package com.projects.microservices.apigateway;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Configuration
public class JwtFilter {
    @Value("${jwt.secret}")
    private String jwtSecret;

    @Bean
    public GlobalFilter globalFilter() {
        return (exchange, chain) -> {
            String path = exchange.getRequest().getPath().toString();

            // Allow auth endpoints without JWT
            if (path.startsWith("/api/auth/")) {
                return chain.filter(exchange);
            }

            // Check JWT for all other endpoints
            String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);

            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return this.unauthorized(exchange);
            }

            try {
                String token = authHeader.substring(7);
                Claims claims = Jwts.parser()
                        .setSigningKey(jwtSecret.getBytes())
                        .parseClaimsJws(token)
                        .getBody();

                // Forward user info downstream
                exchange = exchange.mutate()
                        .request(r -> r.headers(h -> h.add("X-User-Email", claims.getSubject())))
                        .build();

                return chain.filter(exchange);
            } catch (Exception e) {
                return this.unauthorized(exchange);
            }
        };
    }

    private Mono<Void> unauthorized(ServerWebExchange exchange) {
        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
        return exchange.getResponse().setComplete();
    }
}
