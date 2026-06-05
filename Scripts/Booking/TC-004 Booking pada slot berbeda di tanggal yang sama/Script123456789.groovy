import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

/**
 * Author : Mafasyafa Annisa Zukhruff
 * Test Case: TC-004 Booking pada slot berbeda di tanggal yang sama
 * Description: Memastikan user bisa booking venue di tanggal yang sama asalkan slot waktunya berbeda.
 * Note: Website dan locator asli tidak disediakan pada studi kasus.
 */

WebUI.openBrowser('https://ayo.co.id/')
CustomKeywords.'com.booking.utils.AuthHelper.login'('Mafasyafa', 'Pass123!')

// Ambil baris kedua dari TD_BookingData (slot berbeda)
def row = findTestData('Venue_Booking/TD_BookingData_').getRowValues(2)
String venueId = row[0]
String bookingDate = row[1]
String startTime = row[2]   // Waktu berbeda dari TC-001 (09:00-11:00)
String endTime = row[3]

WebUI.click(findTestObject('Object Repository/General/obj_button_text', [('text') : 'Book Venue']))
WebUI.setText(findTestObject('Object Repository/General/obj_input_name', [('field') : 'VenueID']), venueId)
WebUI.setText(findTestObject('Object Repository/General/obj_input_name', [('field') : 'Date']), bookingDate)
WebUI.setText(findTestObject('Object Repository/General/obj_input_name', [('field') : 'StartTime']), startTime)
WebUI.setText(findTestObject('Object Repository/General/obj_input_name', [('field') : 'EndTime']), endTime)

WebUI.click(findTestObject('Object Repository/General/obj_button_text', [('text') : 'Confirm Booking']))

// Verifikasi Berhasil
WebUI.verifyElementVisible(findTestObject('Object Repository/General/obj_div_text', [('text') : 'Booking Successful']))
WebUI.closeBrowser()
