package com.gmu.app.security;

import java.util.Map;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpCookie;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import com.gmu.app.util.JwtUtil;

import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;


@Slf4j
@Component
@RequiredArgsConstructor
public class JwtGatewayFilter implements GlobalFilter, Ordered {

    private final JwtUtil jwtUtil;

    private static final String ACCESS_TOKEN_COOKIE =
            "access_token";
    
    private final RouteValidator routeValidator;

    @Override
    public Mono<Void> filter(
            ServerWebExchange exchange,
            GatewayFilterChain chain) {

        String path =
                exchange.getRequest()
                        .getURI()
                        .getPath();

        /**
         * Public endpoints
         */
        if (routeValidator.isPublic(path)) {
        	
        	log.info("PUBLIC PATH "+path);
        	
            return chain.filter(exchange);
        }
        
        log.info(" PATH "+path);
        

        /**
         * Read access token cookie
         */
        HttpCookie cookie =
                exchange.getRequest()
                        .getCookies()
                        .getFirst(
                                ACCESS_TOKEN_COOKIE);

        if (cookie == null) {

            exchange.getResponse()
                    .setStatusCode(
                            HttpStatus.UNAUTHORIZED);

            return exchange.getResponse()
                    .setComplete();
        }

        String token = cookie.getValue();
        

        try {

            Claims claims =
                    jwtUtil.validateToken(token);

            String userId =
                    String.valueOf(
                            claims.get("userId"));

            String role =
                    claims.get("role")
                            .toString();

            String email =
                    claims.getSubject();

            /**
             * Internal token
             */
            String internalToken =
                    jwtUtil.generateInternalToken(

                            Map.of(

                                    "service", "gateway",

                                    "userId", userId,

                                    "role", role,

                                    "email", email));

            /**
             * Forward headers
             */
            ServerHttpRequest request =
                    exchange.getRequest()
                            .mutate()

                            .header(
                                    "X-User-Id",
                                    userId)

                            .header(
                                    "X-User-Role",
                                    role)

                            .header(
                                    "X-User-Email",
                                    email)

                            .header(
                                    "X-Service-Name",
                                    "gateway")

                            .header(
                                    "X-Internal-Token",
                                    internalToken)

                            .build();

            return chain.filter(

                    exchange.mutate()

                            .request(request)

                            .build());

        } catch (Exception ex) {

            exchange.getResponse()
                    .setStatusCode(
                            HttpStatus.UNAUTHORIZED);

            return exchange.getResponse()
                    .setComplete();
        }
    }

    @Override
    public int getOrder() {

        return -1;
    }
}