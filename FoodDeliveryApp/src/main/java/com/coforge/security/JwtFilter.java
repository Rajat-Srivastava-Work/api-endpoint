package com.coforge.security;

import jakarta.servlet.Filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Servlet Filter implementation class JwtFilter
 */
@Component
public class JwtFilter extends HttpFilter implements Filter {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = LoggerFactory.getLogger(JwtFilter.class);
	@Autowired
	private JwtUtil jwtUtil;
       
    /**
     * @see HttpFilter#HttpFilter()
     */
    public JwtFilter() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Filter#destroy()
	 */
	public void destroy() {
		// TODO Auto-generated method stub
	}

	/**
	 * @see Filter#doFilter(ServletRequest, ServletResponse, FilterChain)
	 */
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		// TODO Auto-generated method stub
		// place your code here
		HttpServletRequest req=(HttpServletRequest) request;
		String authHeader=req.getHeader("Authorization");
		
		if(authHeader!=null && authHeader.startsWith("Bearer ")) {
			String token=authHeader.substring(7);
			
			if(!jwtUtil.validateToken(token)) {
				logger.warn("Invalid token received for request {} {}", req.getMethod(), req.getRequestURI());
				throw new RuntimeException("Invalid Token");
			}
			
			String email=jwtUtil.extractEmail(token);
			String role=jwtUtil.extractRole(token);
			logger.debug("Authenticated request for user {} with role {}", email, role);
			
			req.setAttribute("email", email);
			req.setAttribute("role", role);
		}
		
		// pass the request along the filter chain
		chain.doFilter(request, response);
	}

	/**
	 * @see Filter#init(FilterConfig)
	 */
	public void init(FilterConfig fConfig) throws ServletException {
		// TODO Auto-generated method stub
	}

}