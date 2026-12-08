package com.mericompany.journalappp.config;

import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;

public interface SpringSecurity1 {
    // or use AuthenticationManagerBuilder in newer Spring

    void configure(AuthenticationManagerBuilder auth) throws Exception;
}
