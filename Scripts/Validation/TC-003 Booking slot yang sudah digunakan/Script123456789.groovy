import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

/**
 * Author : Mafasyafa Annisa Zukhruff
 * Test Case: TC-003 Booking slot yang sudah digunakan
 * Description: Memvalidasi user tidak bisa mem-booking venue dan jadwal yang sama persis (overlap).
 * Note: Website dan locator asli tidak disediakan pada studi kasus.
 */

WebUI.openBrowser('https://ayo.co.id/')
CustomKeywords.'com.booking.utils.AuthHelper.login'('Mafasyafa', 'Pass123!')

// Mencoba booking di jadwal yang sudah ada (Dari TC-001)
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

// Verify Error Message
String expectedError = 'Venue is already booked for the selected time'
WebUI.verifyElementVisible(findTestObject('Object Repository/General/obj_div_text', [('text') : expectedError]))
WebUI.closeBrowser()
