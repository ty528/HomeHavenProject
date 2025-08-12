package com.home.configuration;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.home.service.UserService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter
{

	@Autowired
	JwtUtil jwtutil;
	
	@Autowired
	UserService service;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException
	{
		String token=null;
		String header=null;
		String userEmail=null;
		header=request.getHeader("Authorization");
		if(header !=null && header.startsWith("Bearer "))
		{
			token = header.substring(7);
			userEmail=jwtutil.extractEmail(token);
		}
		
		if(userEmail != null && SecurityContextHolder.getContext().getAuthentication()==null)
		{
			if(jwtutil.validateEmail(userEmail,service.loadUserByUsername(userEmail),token))
			{
				UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken=new UsernamePasswordAuthenticationToken(service.loadUserByUsername(userEmail), null,
						service.loadUserByUsername(userEmail).getAuthorities());
				usernamePasswordAuthenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));	
				
				SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
			}
		}
		
		filterChain.doFilter(request, response);
	}

}
