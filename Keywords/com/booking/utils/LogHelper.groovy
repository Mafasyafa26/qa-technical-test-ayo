package com.booking.utils

import com.kms.katalon.core.annotation.Keyword

/**
 * Author : Mafasyafa Annisa Zukhruff
 * Description: Custom Keyword untuk logging hasil concurrency test.
 * Note: File log disimpan di folder Reports/ConcurrencyLog.
 */
class LogHelper {

	@Keyword
	static def writeConcurrencyResult(String userName, String resultText) {
		String logDir = System.getProperty('user.dir') + '/Reports/ConcurrencyLog'
		new File(logDir).mkdirs()

		String logFile = logDir + '/concurrency_result.log'
		String timestamp = new Date().format('yyyy-MM-dd HH:mm:ss')
		String logEntry = "[${timestamp}] User: ${userName} | Result: ${resultText}\n"

		new File(logFile).append(logEntry)
	}
}
