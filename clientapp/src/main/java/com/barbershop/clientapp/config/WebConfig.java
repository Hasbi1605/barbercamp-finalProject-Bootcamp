package com.barbershop.clientapp.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private SecurityInterceptor securityInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(securityInterceptor)
                .addPathPatterns("/admin/**")  // Proteksi semua path admin
                .excludePathPatterns(   //Izinkan path selain admin
                    "/login",         
                    "/logout",       
                    "/",         
                    "/about",       
                    "/service",      
                    "/contact",     
                    "/booking",        
                    "/admin/css/**",    
                    "/admin/js/**",   
                    "/admin/img/**",   
                    "/admin/vendor/**",
                    "/public/**"  
                );
    }
}
