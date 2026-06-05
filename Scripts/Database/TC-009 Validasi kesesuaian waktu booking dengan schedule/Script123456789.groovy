import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

/**
 * Author : Mafasyafa Annisa Zukhruff
 * Test Case: TC-009 Validasi kesesuaian waktu booking dengan schedule
 * Note: Database connection, table structure, dan environment database tidak disediakan pada studi kasus sehingga query dibuat berdasarkan asumsi struktur tabel yang diberikan.
 */

// Asumsi mendapatkan booking_id terbaru yang baru saja dibuat
String getBookingIdQuery = "SELECT booking_id FROM booking ORDER BY booking_id DESC LIMIT 1"
String bookingId = CustomKeywords.'com.booking.database.DBHelper.executeStringQuery'(getBookingIdQuery)

String queryDetail = """
SELECT
b.start_time,
b.end_time,
s.start_time schedule_start,
s.end_time schedule_end
FROM booking b
JOIN schedule s
ON b.venue_id = s.venue_id
AND b.date = s.date
WHERE b.booking_id = '${bookingId}'
"""

Map<String, String> dbResult = CustomKeywords.'com.booking.database.DBHelper.executeMapQuery'(queryDetail)

// Expected: Start time dan end time booking sama dengan schedule.
WebUI.verifyMatch(dbResult.get('start_time'), dbResult.get('schedule_start'), false)
WebUI.verifyMatch(dbResult.get('end_time'), dbResult.get('schedule_end'), false)
