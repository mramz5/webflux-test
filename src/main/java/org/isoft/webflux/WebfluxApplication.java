package org.isoft.webflux;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@OpenAPIDefinition(
        info = @Info(
                title = "webflux test app",
                contact = @Contact(email = "mramz55555@gmail.com", url = "https://github.com/5"),
                license = @License(name = "Apache 2.0"),
                version = "1.0.0 SNAPSHOT"),
        externalDocs =
        @ExternalDocumentation(url = "https://docs.oracle.com/en/java/javase/22/docs/api/index.html",
                description = "java documentation by oracle"))
@EnableConfigurationProperties
@SpringBootApplication
public class WebfluxApplication {
    public static void main(String[] args) {
        SpringApplication.run(WebfluxApplication.class, args);
    }
}