import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling as FailureHandling

/**
 * Author : Mafasyafa Annisa Zukhruff
 * Test Case: TC-012 Validasi data booking setelah proses concurrent booking
 * Description: Memastikan setelah TC-011 berjalan, hanya ada EXACTLY 1 row booking di DB untuk slot tsb.
 * Note: Menggunakan Custom Keyword Database helper. Dijalankan setelah TC-011.
 */

String venueId = '15'
String bookingDate = '2022-12-10'
String startTime = '09:00:00'

// Hitung total booking yang berhasil dibuat untuk venue, tanggal, dan jam tersebut
String countQuery = "SELECT COUNT(*) FROM bookings WHERE venue_id = '${venueId}' AND booking_date = '${bookingDate}' AND start_time = '${startTime}'"
int bookingCount = CustomKeywords.'com.booking.database.DBHelper.executeCountQuery'(countQuery)

// Harus secara eksak bernilai 1. Jika 2 berarti handling race-condition di backend gagal.
WebUI.verifyEqual(bookingCount, 1, FailureHandling.STOP_ON_FAILURE)
