package com.spring.cmbk.scheduler.service;

import org.springframework.scheduling.annotation.Scheduled;

/**
 * The Class ScheduleFixedDelayTaskService.
 */
public class ScheduleFixedDelayTaskService {

	//In this case, the duration between the end of the last execution and the start of the next execution is fixed. 
	//The task always waits until the previous one is finished.
    //This option should be used when it’s mandatory that the previous execution is completed before running again.

	/**
	 * Schedule fixed delay task.
	 */
	@Scheduled(fixedDelay = 1000)
	public void scheduleFixedDelayTask() {
		//System.out.println("Fixed delay task - " + System.currentTimeMillis() / 1000);
	}

}
