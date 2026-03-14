package config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "model")
public class AppConfig {
    // Configures the Spring component scanning for annotations to identify @Component and @Autowired
}
