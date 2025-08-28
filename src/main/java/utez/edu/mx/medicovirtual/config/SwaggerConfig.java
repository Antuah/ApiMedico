package utez.edu.mx.medicovirtual.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API REST - Médico Virtual")
                        .version("1.0.0")
                        .description("API REST para registrar y consultar información de síntomas de pacientes. " +
                                   "Permite gestionar pacientes con sus datos básicos y síntomas reportados.")
                        .contact(new Contact()
                                .name("UTEZ")
                                .email("contacto@utez.edu.mx")));
    }
}
