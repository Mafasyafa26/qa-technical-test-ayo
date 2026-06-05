import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

/**
 * Author : Mafasyafa Annisa Zukhruff
 * Test Case: TC-006 Booking dengan waktu yang sama persis
 * Description: Mirip TC-003, memvalidasi form akan tertolak jika start_time dan end_time sama persis dengan existing.
 * Note: Website dan locator asli tidak disediakan pada studi kasus.
 */

WebUI.openBrowser('https://ayo.co.id/')
CustomKeywords.'com.booking.utils.AuthHelper.login'('Mafasyafa', 'Pass123!')

String venueId = '15'
String bookingDate = '2022-12-10'
String startTime = '09:00'
String endTime = '11:00'

WebUI.click(findTestObject('Object Repository/General/obj_button_text', [('text') : 'Book Venue']))
WebUI.setText(findTestObject('Object Repository/General/obj_input_name', [('field') : 'VenueID']), venueId)
WebUI.setText(findTestObject('Object Repository/General/obj_input_name', [('field') : 'Date']), bookingDate)
WebUI.setText(findTestObject('Object Repository/General/obj_input_name', [('field') : 'StartTime']), startTime)
WebUI.setText(findTestObject('Object Repository/General/obj_input_name', [('field') : 'EndTime']), endTime)

WebUI.click(findTestObject('Object Repository/General/obj_button_text', [('text') : 'Confirm Booking']))

WebUI.verifyElementVisible(findTestObject('Object Repository/General/obj_div_text', [('text') : 'Time slot overlaps with an existing booking']))
WebUI.closeBrowser()
