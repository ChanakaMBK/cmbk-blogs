package com.spring.cmbk.scheduler.service;

import org.springframework.scheduling.annotation.Scheduled;

/**
 * The Class ScheduleFixedRateTaskService.
 */
public class ScheduleFixedRateTaskService {

	// This option should be used when each execution of the task is independent.
	// Note that scheduled tasks don't run in parallel by default.
	// So even if we used fixedRate, the next task won't be invoked until the
	// previous one is done.

	/**
	 * Schedule fixed rate task.
	 */
	@Scheduled(fixedRate = 1000)
	public void scheduleFixedRateTask() {
		//System.out.println("Fixed rate task - " + System.currentTimeMillis() / 1000);
	}
}
