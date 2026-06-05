import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

/**
 * Author : Mafasyafa Annisa Zukhruff
 * Test Case: TC-010 Validasi harga booking di database
 * Note: Database connection, table structure, dan environment database tidak disediakan pada studi kasus sehingga query dibuat berdasarkan asumsi struktur tabel yang diberikan.
 */

// Asumsi mendapatkan booking_id terbaru yang baru saja dibuat
String getBookingIdQuery = "SELECT booking_id FROM booking ORDER BY booking_id DESC LIMIT 1"
String bookingId = CustomKeywords.'com.booking.database.DBHelper.executeStringQuery'(getBookingIdQuery)

String queryPrice = """
SELECT
b.price booking_price,
s.price schedule_price
FROM booking b
JOIN schedule s
ON b.venue_id = s.venue_id
AND b.date = s.date
AND b.start_time = s.start_time
AND b.end_time = s.end_time
WHERE b.booking_id = '${bookingId}'
"""

Map<String, String> dbResult = CustomKeywords.'com.booking.database.DBHelper.executeMapQuery'(queryPrice)

// Expected: booking_price = schedule_price
WebUI.verifyMatch(dbResult.get('booking_price'), dbResult.get('schedule_price'), false)
