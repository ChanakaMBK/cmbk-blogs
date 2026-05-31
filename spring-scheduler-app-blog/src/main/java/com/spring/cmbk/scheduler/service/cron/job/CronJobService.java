package com.spring.cmbk.scheduler.service.cron.job;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

/**
 * The Class CronJobService.
 */

@Service
public class CronJobService {

	private EmailService emailService;

	@Scheduled(cron = "0 03 15 12 * ?")
	public void emailJob() {
		emailService.sendEmail();
	}

}
