package com.cmbk.blog.event.listner.hospital;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class HospitalEventListnerApplication {

	public static void main(String[] args) {
		SpringApplication.run(HospitalEventListnerApplication.class, args);
	}

}
