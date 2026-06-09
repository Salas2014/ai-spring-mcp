package com.salas.mcp;

import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class Config {

    @Bean
    public List<ToolCallback> toolCallbacks(SessionTools sessionTools) {
        return List.of(ToolCallbacks.from(sessionTools));
    }
}
