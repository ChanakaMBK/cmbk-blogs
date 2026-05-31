package com.spring.cmbk.scheduler.service;

import org.springframework.scheduling.annotation.Scheduled;

/**
 * The Class ScheduleInitialFixedDelayTaskService.
 */
public class ScheduleInitialFixedDelayTaskService {

	/**
	 * Schedule initial fixed delay task.
	 */
	@Scheduled(fixedDelay = 1000, initialDelay = 2000)
	public void scheduleInitialFixedDelayTask() {

		//long now = System.currentTimeMillis() / 1000;
		
		//System.out.println("Fixed rate task with one second initial delay - " + now);
	}

}
