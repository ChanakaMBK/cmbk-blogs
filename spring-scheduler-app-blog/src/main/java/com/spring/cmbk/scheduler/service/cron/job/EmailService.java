package com.spring.cmbk.scheduler.service.cron.job;

import java.util.Date;

import org.springframework.stereotype.Service;

/**
 * The Class EmailService.
 *
 * @author ChanakaKarunarathna
 */

@Service
public class EmailService {

	public void sendEmail() {
		System.out.println("Email has been sent " + new Date());
	}

}
