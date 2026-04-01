package com.lonePayment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;

@SpringBootApplication
@OpenAPIDefinition(
	    info = @Info(
	        title = "Loan Payment Service API",
	        description = "Loan Payment Microservice - Create and Fetch Loan Details",
	        version = "v1.0",
	        contact = @Contact(
	            name = "Loan Support Team",
	            email = "support@loanpayment.com",
	            url = "https://loanpayment.com"
	        ),
	        license = @License(
	            name = "Apache 2.0",
	            url = "https://www.apache.org/licenses/LICENSE-2.0.html"
	        )
	    ),
	    servers = {
	        @Server(
	            description = "Local Environment",
	            url = "http://localhost:8008"
	        )
	    }
	)
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

}
