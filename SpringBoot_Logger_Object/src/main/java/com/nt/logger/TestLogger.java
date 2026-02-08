package com.nt.logger;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TestLogger {
	private static final Logger logger = LoggerFactory.getLogger(TestLogger.class);
	public static void generateReport() {
		logger.info("Method should be started");
		logger.isWarnEnabled();
		
		logger.info("Method should be End");
		logger.error("Null pointer Exception");
	}
  }
