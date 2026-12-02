package com.rahul.filterDemo.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;

@Component
@Order(1)
public class LoggingFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException { // this method isn't mandatory and can be removed.............
        Filter.super.init(filterConfig);
    }


    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        //creating HTTP Servlet request and response in order to play with HttpRequest and HttpResponse
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        UUID requestId = UUID.randomUUID();
        Long inTime = System.currentTimeMillis();

        System.out.println("Incoming Request : " + requestId + " => " + httpRequest.getMethod() + ": " + httpRequest.getRequestURI());

        // Proceeding the request either to next Filter or DispatcherServlet
        chain.doFilter(httpRequest, httpResponse); // ============= point where request is transferred. ===============

        Long outTime = System.currentTimeMillis();
        long actualTime = outTime - inTime;
        System.out.println("Request is served.");
        System.out.println("request id : " + requestId + " takes " + actualTime + " ms");

    }

    @Override
    public void destroy() { // this method isn't mandatory and can be removed.............
        Filter.super.destroy();
    }
}
