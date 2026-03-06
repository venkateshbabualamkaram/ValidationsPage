package in.venkyit.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer{
	
	
	public void addCorsConfig(CorsRegistry registry) {
			
		registry.addMapping("/**")
				.allowedMethods("GET","POST","PUT","DELETE")
				.allowedOrigins("http://localhost:3000")
				.allowedHeaders("*")
				.allowCredentials(true);
	}
}
