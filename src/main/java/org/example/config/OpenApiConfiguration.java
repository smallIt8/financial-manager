package org.example.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;

@Configuration
public class OpenApiConfiguration {

	@Bean
	public OpenAPI customOpenApi(){
		return new OpenAPI()
				.openapi("3.1")
				.info(new Info()
							  .title("Financial Manager Management API")
							  .version("1.0.0")
							  .description("""
                                MVC/REST API для учета семейного бюджета.
                                <br>
                                <br>
                                Проект разработан в рамках учебного курса GLd-JD2-17-25.
                                """)
							  .contact(new Contact()
											   .name("Lukyanov Iliya")
											   .email("iliya.i.lukyanov@gmail.com")
											   .url("https://www.linkedin.com/in/iliya-lukyanov"))
							  .license(new License()
											   .name("MIT License")
											   .url("https://opensource.org/licenses/MIT"))
				)
				.servers(List.of(
						new Server().url("http://localhost:8080").description("Local Development Server")
				))
				.components(new Components()
									.addSecuritySchemes("bearerAuth", new SecurityScheme()
											.type(SecurityScheme.Type.HTTP)
											.scheme("bearer")
											.bearerFormat("JWT")
											.description("JWT-based authentication with Bearer token")
											//TODO добавить мой токен для описания ниже
											.extensions(Map.of(
													"token-example",
													"eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJkZW1vVXNlciIsImlhdCI6MTY5MDUxMjAwMCwiZXhwIjoxNjkwNTU1MjAwfQ.WO9H_HkN5R5QZ6YxW2EBoqXvh4tK8rFZp7iTfDKbL_w"
											))
									))
				.addSecurityItem(new SecurityRequirement().addList("bearerAuth"));
	}
}
