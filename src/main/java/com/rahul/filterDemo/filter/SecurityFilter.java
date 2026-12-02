package com.rahul.filterDemo.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Order(2)
public class SecurityFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException { // this method isn't mandatory and can be removed.............
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain chain) throws IOException, ServletException {

        // Getting HttpServletRequest and HttpServletResponse Objects
        HttpServletRequest httpRequest = (HttpServletRequest) servletRequest;
        HttpServletResponse httpResponse = (HttpServletResponse) servletResponse;

        // Validations
        String tokenFailureMessage = """
                {
                "message" : "Either token Missing or Invalid"
                }
                """;
        // (1) validation for checking token in the request header
        if (httpRequest.getHeader("token") == null || !httpRequest.getHeader("token").equals("12345")) {
            httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            httpResponse.setContentType("application/json");
            httpResponse.getWriter().write(tokenFailureMessage);
            return;
        }

        String apiKeyFailure = """
                {
                "message" : "Invalid Api Key Received"
                }
                """;
        // (2) validation for checking valid API-KEY
        if(httpRequest.getHeader("x-api-key") == null || !httpRequest.getHeader("x-api-key").equals("x-api-x")){
            httpResponse.setStatus(HttpServletResponse.SC_NOT_ACCEPTABLE);
            httpResponse.setContentType("application/json");
            httpResponse.getWriter().write(apiKeyFailure);

            return;
        }

        // Proceeding the request either to next Filter or DispatcherServlet
        chain.doFilter(httpRequest, httpResponse);


    }

    @Override
    public void destroy() { // this method isn't mandatory and can be removed.............
        Filter.super.destroy();
    }
}