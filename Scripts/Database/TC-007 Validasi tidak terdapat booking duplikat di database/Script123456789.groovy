import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling as FailureHandling

/**
 * Author : Mafasyafa Annisa Zukhruff
 * Test Case: TC-007 Validasi tidak terdapat booking duplikat di database
 * Note: Database connection, table structure, dan environment database tidak disediakan pada studi kasus sehingga query dibuat berdasarkan asumsi struktur tabel yang diberikan.
 */

String query = """
SELECT COUNT(*)
FROM booking
WHERE venue_id = 15
AND date = '2022-12-10'
AND start_time = '09:00:00'
AND end_time = '11:00:00'
"""

int bookingCount = CustomKeywords.'com.booking.database.DBHelper.executeCountQuery'(query)

// Expected: Jumlah booking <= 1
WebUI.verifyLessThanOrEqual(bookingCount, 1, FailureHandling.STOP_ON_FAILURE)
