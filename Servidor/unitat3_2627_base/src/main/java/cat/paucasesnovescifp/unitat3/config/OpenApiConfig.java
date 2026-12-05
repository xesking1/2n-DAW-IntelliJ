package cat.paucasesnovescifp.unitat3.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    OpenAPI api(){
        return new OpenAPI().info(new Info()
                .title("UT3 - Cursos i estudiants")
                .version("v1")
                .description("Catàleg de cursos públic.")
        );
    }
}
