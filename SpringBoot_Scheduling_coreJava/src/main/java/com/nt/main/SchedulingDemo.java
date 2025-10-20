package com.nt.main;

import java.util.Date;
import java.util.Timer;

import com.nt.job.Task;

public class SchedulingDemo {

	public static void main(String[] args) {
		System.out.println("Stating the Scheduling time:" + new Date());
		Timer time = new Timer();
		// time.scheduleAtFixedRate(new Task(), 2000, 3000);//period of time
		time.schedule(new Task(), new Date(122, 10, 10, 10, 57, 13));// pain of time
		System.out.println("Ending the scheduling time:" + new Date());
	}

}
