package com.spring.cmbk.scheduler.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

import com.spring.cmbk.scheduler.service.AsyncScheduleFixedRateTaskService;
import com.spring.cmbk.scheduler.service.ScheduleFixedDelayTaskService;
import com.spring.cmbk.scheduler.service.ScheduleFixedRateTaskService;
import com.spring.cmbk.scheduler.service.ScheduleInitialFixedDelayTaskService;
import com.spring.cmbk.scheduler.service.cron.job.CronJobService;

/**
 * The Class ScheduleFixedDelayTask.
 */
@Configuration
@EnableScheduling()
public class SchedulerTaskConfig {

	@Bean
	public ScheduleFixedDelayTaskService fixedDelayTask() {
		return new ScheduleFixedDelayTaskService();
	}

	@Bean
	public ScheduleFixedRateTaskService fixedrateTask() {
		return new ScheduleFixedRateTaskService();
	}

	@Bean
	public AsyncScheduleFixedRateTaskService asyncFixedrateTask() {
		return new AsyncScheduleFixedRateTaskService();
	}

	@Bean
	public ScheduleInitialFixedDelayTaskService initialFixedrateTask() {
		return new ScheduleInitialFixedDelayTaskService();
	}

	@Bean
	public CronJobService cronJobTask() {
		return new CronJobService();
	}

}
