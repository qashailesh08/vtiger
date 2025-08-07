package com.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LogReport {

	public static void logreport(String sms) {

		Logger log = LogManager.getLogger();
		log.info(sms);
	}

}
