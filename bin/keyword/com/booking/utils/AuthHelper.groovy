package com.booking.utils

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.annotation.Keyword

/**
 * Author : Mafasyafa Annisa Zukhruff
 * Description: Custom Keyword untuk proses autentikasi (login).
 * Note: Locator login menggunakan generic parameterized object dari Object Repository.
 */
class AuthHelper {

	@Keyword
	static def login(String username, String password) {
		WebUI.setText(findTestObject('Object Repository/General/obj_input_name', [('field') : 'username']), username)
		WebUI.setText(findTestObject('Object Repository/General/obj_input_name', [('field') : 'password']), password)
		WebUI.click(findTestObject('Object Repository/General/obj_button_text', [('text') : 'Login']))
	}
}
