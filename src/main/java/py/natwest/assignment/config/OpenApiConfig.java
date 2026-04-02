package py.natwest.assignment.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.boot.info.BuildProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI configure(BuildProperties buildProperties) {
        var contact = new Contact()
                .email("prateekyashaswi.work@gmail.com")
                .name("Prateek Yashaswi");

        var info = new Info()
                .contact(contact)
                .title(buildProperties.getName())
                .description("For the details on the implementation, please refer to the readme file in the root repository")
                .version(buildProperties.getVersion());

        return new OpenAPI().info(info);
    }
}
