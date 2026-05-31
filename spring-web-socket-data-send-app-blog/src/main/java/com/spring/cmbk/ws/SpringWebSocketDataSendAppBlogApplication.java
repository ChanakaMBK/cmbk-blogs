package com.spring.cmbk.ws;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;

@SpringBootApplication
@EnableAutoConfiguration
@ComponentScan("com.spring.cmbk.*")
@PropertySource("classpath:application.properties")
public class SpringWebSocketDataSendAppBlogApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringWebSocketDataSendAppBlogApplication.class, args);
	}

}
