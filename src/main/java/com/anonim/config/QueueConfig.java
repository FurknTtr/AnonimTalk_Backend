package com.anonim.config;

import java.util.ArrayDeque;
import java.util.Queue;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.anonim.dto.DtoUserUI;

@Configuration
public class QueueConfig {
    
    @Bean
    public Queue<DtoUserUI> userMatchList() {
        return new ArrayDeque<>();
    }
}