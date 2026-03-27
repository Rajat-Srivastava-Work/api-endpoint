package com.coforge.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfig {
	
	@Autowired
	private JwtFilter jwtFilter;
	
	@Bean
	public FilterRegistrationBean<JwtFilter> registerFilter(){
		FilterRegistrationBean<JwtFilter> bean=new FilterRegistrationBean<>();
		bean.setFilter(jwtFilter);
		bean.addUrlPatterns("/api/*");
		return bean;
	}

}
