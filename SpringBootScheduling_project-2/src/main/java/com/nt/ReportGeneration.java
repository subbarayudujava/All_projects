package com.nt;

import java.util.Date;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component("report")
public class ReportGeneration {
	/*
	 * @Scheduled(initialDelay = 2000,fixedDelay = 3000) public void
	 * generateReport1() { System.out.println("sales reporing:1"+new Date());
	 * 
	 * System.out.println("stating tread (report1):"+Thread.currentThread().getName(
	 * )+""+Thread.currentThread().hashCode());
	 * 
	 * }
	 * 
	 * @Scheduled(initialDelay = 2000,fixedDelay = 3000) public void
	 * generateReport2() { System.out.println("sales reporing:2"+new Date());
	 * 
	 * System.out.println("stating tread (report2):"+Thread.currentThread().getName(
	 * )+""+Thread.currentThread().hashCode());
	 * 
	 * }
	 */
	@Scheduled(cron = "15 * * * * *")
	public void generateReport1() {
		System.out.println("sales reporing:1"+new Date());
	}
	
}
