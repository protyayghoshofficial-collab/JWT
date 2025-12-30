package com.api_gateway.demo.api_gateway.config;

import com.api_gateway.demo.api_gateway.jwt.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;


@Component
public class JwtAuthGatewayFilterFactory extends AbstractGatewayFilterFactory<AbstractGatewayFilterFactory.NameConfig> {

    @Autowired
    private JwtUtil jwtUtil;


    @Override
    public GatewayFilter apply(NameConfig config) {
        return (exchange, chain) -> {
            var request=exchange.getRequest();
            String authHeader=request.getHeaders().getFirst("Authorization");

            if(authHeader ==null || !authHeader.startsWith("Bearer ")){
                return unauthorized(exchange);
            }
            String token=authHeader.substring(7);

            if (!jwtUtil.isValid(token)) {
                return unauthorized(exchange);
            }
            return chain.filter(exchange);
        };
    }

    private Mono<Void> unauthorized(ServerWebExchange exchange) {
        var response=exchange.getResponse();
        response.setStatusCode(HttpStatus.UNAUTHORIZED);
        return response.setComplete();
    }
}
