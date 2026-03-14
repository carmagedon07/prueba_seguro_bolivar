package com.prueba.api.config;

import com.prueba.api.exception.ApiError;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class ApiKeyFilter extends OncePerRequestFilter {

    private final AppProperties appProperties;

    public ApiKeyFilter(AppProperties appProperties) {
        this.appProperties = appProperties;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String key = request.getHeader("x-api-key");
        String apiKey = appProperties.getApiKey();
        if (key == null || !key.equals(apiKey)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
            ApiError err = new ApiError("API_KEY_INVALIDA", "Header x-api-key requerido o inválido");
            String body = String.format("{\"code\":\"%s\",\"message\":\"%s\"}", err.getCode(), err.getMessage());
            response.getWriter().write(body);
            return;
        }
        filterChain.doFilter(request, response);
    }
}
