import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

/**
 * Author : Mafasyafa Annisa Zukhruff
 * Test Case: TC-008 Validasi data booking yang tersimpan
 * Note: Database connection, table structure, dan environment database tidak disediakan pada studi kasus sehingga query dibuat berdasarkan asumsi struktur tabel yang diberikan.
 */

String expectedVenueId = '15'
String expectedDate = '2022-12-10'
String expectedStartTime = '09:00:00'
String expectedEndTime = '11:00:00'
String expectedPrice = '1000000'

// Asumsi mendapatkan booking_id terbaru yang baru saja dibuat
String getBookingIdQuery = "SELECT booking_id FROM booking ORDER BY booking_id DESC LIMIT 1"
String bookingId = CustomKeywords.'com.booking.database.DBHelper.executeStringQuery'(getBookingIdQuery)

String queryDetail = "SELECT booking_id, venue_id, date, start_time, end_time, price FROM booking WHERE booking_id = '${bookingId}'"
Map<String, String> dbResult = CustomKeywords.'com.booking.database.DBHelper.executeMapQuery'(queryDetail)

// Expected: Data tersimpan sesuai data booking yang dibuat.
WebUI.verifyMatch(dbResult.get('booking_id'), bookingId, false)
WebUI.verifyMatch(dbResult.get('venue_id'), expectedVenueId, false)
WebUI.verifyMatch(dbResult.get('date'), expectedDate, false)
WebUI.verifyMatch(dbResult.get('start_time'), expectedStartTime, false)
WebUI.verifyMatch(dbResult.get('end_time'), expectedEndTime, false)
WebUI.verifyMatch(dbResult.get('price'), expectedPrice, false)
