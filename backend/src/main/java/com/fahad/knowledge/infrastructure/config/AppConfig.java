package com.fahad.knowledge.infrastructure.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties({ LibraryProperties.class, JwtProperties.class })
public class AppConfig {
}
