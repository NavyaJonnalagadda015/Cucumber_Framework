package com.cucumberFramework.helper;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Logs each step/operation with a human-readable timestamp so users can follow execution.
 * Prints to console and sleeps between steps per Constants.stepDelayMillis.
 */
public final class OperationLogger {

	private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");

	public static void logStep(String operation) {
		String timestamp = LocalDateTime.now().format(FORMAT);
		String line = String.format("[%s] >>> %s", timestamp, operation);
		System.out.println(line);
		// Sleep between steps for visible execution
		long ms = Constants.stepDelayMillis;
		if (ms > 0) {
			try {
				Thread.sleep(ms);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
	}

	public static void logStep(String operation, String detail) {
		logStep(operation + ": " + detail);
	}
}
