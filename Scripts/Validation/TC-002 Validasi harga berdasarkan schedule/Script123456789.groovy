import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

/**
 * Author : Mafasyafa Annisa Zukhruff
 * Test Case: TC-002 Validasi harga berdasarkan schedule
 * Description: Memvalidasi bahwa sistem menghitung total harga dengan benar berdasarkan durasi booking.
 * Note: Website dan locator asli tidak disediakan pada studi kasus.
 */

WebUI.openBrowser('https://ayo.co.id/')
CustomKeywords.'com.booking.utils.AuthHelper.login'('Mafasyafa','Pass123!')

// Ambil baris pertama dari TD_PriceValidationData
def row = findTestData('Venue_Booking/TD_PriceValidationData_').getRowValues(1)
String venueId = row[0]
String bookingDate = row[1]
String startTime = row[2]
String endTime = row[3]
String expectedPrice = row[5]

WebUI.setText(findTestObject('Object Repository/General/obj_input_name', [('field') : 'VenueID']), venueId)
WebUI.setText(findTestObject('Object Repository/General/obj_input_name', [('field') : 'Date']), bookingDate)
WebUI.setText(findTestObject('Object Repository/General/obj_input_name', [('field') : 'StartTime']), startTime)
WebUI.setText(findTestObject('Object Repository/General/obj_input_name', [('field') : 'EndTime']), endTime)
WebUI.click(findTestObject('Object Repository/General/obj_button_text', [('text') : 'Confirm Booking']))

String actualPriceUI = WebUI.getText(findTestObject('Object Repository/General/obj_div_id', [('id') : 'total-price']))
WebUI.verifyMatch(actualPriceUI.replaceAll('[^0-9]',''), expectedPrice, false)
WebUI.closeBrowser()
