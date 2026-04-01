package com.cardsPayment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.License;

@SpringBootApplication
@OpenAPIDefinition(
    info = @Info(
        title = "Cards Payment Service API",
        description = "API documentation for Cards Payment application",
        version = "1.0",
        contact = @Contact(
            name = "Cards Team",
            email = "cards@payment.com"
        ),
        license = @License(
            name = "Apache 2.0"
        )
    )
)
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

}
