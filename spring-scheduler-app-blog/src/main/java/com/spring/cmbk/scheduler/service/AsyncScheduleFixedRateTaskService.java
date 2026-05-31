package com.spring.cmbk.scheduler.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.Scheduled;

/**
 * The Class AsyncScheduleFixedRateTaskService.
 */
@EnableAsync
public class AsyncScheduleFixedRateTaskService {

	/**
	 * Async schedule fixed rate task.
	 *
	 * @throws InterruptedException the interrupted exception
	 */
	//If we want to support parallel behavior in scheduled tasks, we need to add the @Async annotation:
	@Async
	@Scheduled(fixedRate = 1000)
	public void asyncScheduleFixedRateTask() throws InterruptedException {

		//System.out.println("Fixed rate task async - " + System.currentTimeMillis() / 1000);

		//Thread.sleep(2000);

	}

}
