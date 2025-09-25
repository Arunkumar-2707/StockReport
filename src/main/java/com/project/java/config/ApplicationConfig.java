package com.project.java.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@ComponentScan("com.project.java.*")
@Import(value = { ConnectionConfig.class })
public class ApplicationConfig {

}
