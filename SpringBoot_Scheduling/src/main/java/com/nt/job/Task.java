package com.nt.job;

import java.util.Date;
import java.util.TimerTask;

public class Task extends TimerTask {

	@Override
	public void run() {
		System.out.println("sales repoting time:"+new Date());

	}

}
