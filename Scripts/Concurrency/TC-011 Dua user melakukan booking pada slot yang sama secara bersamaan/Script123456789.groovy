import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

/**
 * Author : Mafasyafa Annisa Zukhruff
 * Test Case: TC-011 Dua user melakukan booking pada slot yang sama secara bersamaan
 * Description: Script ini dirancang untuk dijalankan via Data-Driven di Test Suite Parallel execution.
 * Note: Berfokus mengeksekusi UI form bersamaan oleh >1 instance.
 */

// Variable diambil dari Test Data (TD_ConcurrencyData)
// userName, password, venueId, bookingDate, startTime, endTime

WebUI.openBrowser('https://ayo.co.id/')
CustomKeywords.'com.booking.utils.AuthHelper.login'(userName, password)

WebUI.click(findTestObject('Object Repository/General/obj_button_text', [('text') : 'Book Venue']))
WebUI.setText(findTestObject('Object Repository/General/obj_input_name', [('field') : 'VenueID']), venueId)
WebUI.setText(findTestObject('Object Repository/General/obj_input_name', [('field') : 'Date']), bookingDate)
WebUI.setText(findTestObject('Object Repository/General/obj_input_name', [('field') : 'StartTime']), startTime)
WebUI.setText(findTestObject('Object Repository/General/obj_input_name', [('field') : 'EndTime']), endTime)

WebUI.click(findTestObject('Object Repository/General/obj_button_text', [('text') : 'Confirm Booking']))

// Menyimpan response teks UI (Sukses atau Error Overlap)
String resultText = WebUI.getText(findTestObject('Object Repository/General/obj_div_id', [('id') : 'booking-response']))

// Log hasil run untuk dianalisa di TC-012
CustomKeywords.'com.booking.utils.LogHelper.writeConcurrencyResult'(userName, resultText)

WebUI.closeBrowser()
