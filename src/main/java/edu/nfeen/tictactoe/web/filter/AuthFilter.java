package edu.nfeen.tictactoe.web.filter;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.GenericFilterBean;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Base64;
import java.util.stream.Collectors;

@Component
public class AuthFilter extends GenericFilterBean {

    private final AuthenticationConfiguration config;
    private final ObjectMapper objectMapper;
    private final HttpSessionSecurityContextRepository httpSessionSecurityContextRepository = new HttpSessionSecurityContextRepository();

    public AuthFilter(AuthenticationConfiguration config, ObjectMapper objectMapper) {
        this.config = config;
        this.objectMapper = objectMapper;
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = new CustomHttpServletRequestWrapper((HttpServletRequest) request);
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        if ("/authorize".equals(httpRequest.getServletPath()) && "POST".equals(httpRequest.getMethod())) {
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(httpRequest.getInputStream()))) {
                String json = reader.lines().collect(Collectors.joining(System.lineSeparator()));
                String base64Credentials = objectMapper.readTree(json).get("base64Credentials").asText();
                String decoded = new String(Base64.getDecoder().decode(base64Credentials));
                String[] values = decoded.split(":");
                String login = values[0];
                String password = values[1];
                UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(login, password);
                try {
                    Authentication authResult = config.getAuthenticationManager().authenticate(token);
                    var context = SecurityContextHolder.getContext();
                    context.setAuthentication(authResult);
                    httpSessionSecurityContextRepository.saveContext(context, httpRequest, httpResponse);
                    chain.doFilter(httpRequest, httpResponse);
                    return;
                } catch (AuthenticationException ex) {
                    httpResponse.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Authentication Failed");
                    System.out.println(ex.getMessage());
                    return;
                }
            } catch (Exception ex) {
                httpResponse.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Authentication Failed");
                System.out.println(ex.getMessage());
                return;
            }
        }
        chain.doFilter(httpRequest, httpResponse);
    }
}
