import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.click(findTestObject('Page_Game Mania  PS4, PS5, Xbox, Switch-games en meer/input_Search'))

WebUI.setText(findTestObject('Page_Game Mania  PS4, PS5, Xbox, Switch-games en meer/input_Search'), 'FC 26')

WebUI.delay(2)

WebUI.verifyElementPresent(findTestObject('Page_Game Mania  PS4, PS5, Xbox, Switch-games en meer/Search_productName'), 2)

WebUI.click(findTestObject('Page_Game Mania  PS4, PS5, Xbox, Switch-games en meer/Select_FC26'))

WebUI.delay(4)

WebUI.scrollToElement(findTestObject('Page_EA Sports FC 26 (Xbox One)/Scroll_toPreBuyNow'), 2)

WebUI.click(findTestObject('Page_EA Sports FC 26 (Xbox One)/Select_Pre_Order'))

WebUI.delay(4)

WebUI.verifyElementPresent(findTestObject('Page_Game Mania  PS4, PS5, Xbox, Switch-games en meer/AddToCart_Verified'), 2)

WebUI.click(findTestObject('Page_Game Mania  PS4, PS5, Xbox, Switch-games en meer/Click_toOpenCart'))

WebUI.delay(2)

WebUI.verifyElementPresent(findTestObject('Page_Winkelwagen/CartOpen_Verified'), 2)

WebUI.getText(findTestObject('Page_Winkelwagen/Capture_Subtotaal_price'))

WebUI.getText(findTestObject('Page_Winkelwagen/Capture_TotalPrice'))

WebUI.verifyMatch('64,50', '64,50', false)

WebUI.click(findTestObject('Page_Winkelwagen/click_checkoutButton'))

WebUI.delay(2)

WebUI.verifyElementPresent(findTestObject('Page_To settle/Verify_CheckoutPage'), 2)

WebUI.click(findTestObject('Page_Afrekenen/input_PostalCode'))

WebUI.setText(findTestObject('Page_Afrekenen/input_PostalCode'), '7894')

WebUI.delay(2)

WebUI.click(findTestObject('Page_To settle/input_House number'))

WebUI.setText(findTestObject('Page_To settle/input_House number'), '256 hz')

WebUI.delay(2)

WebUI.click(findTestObject('Page_To settle/input_Street name'))

WebUI.setText(findTestObject('Page_To settle/input_Street name'), 'Testers')

WebUI.click(findTestObject('Page_To settle/input_Place name'))

WebUI.delay(2)

WebUI.setText(findTestObject('Page_To settle/input_Place name'), 'Testss')

WebUI.delay(2)

WebUI.click(findTestObject('Page_To settle/Select_Shipping-method'))

WebUI.delay(2)

WebUI.click(findTestObject('Page_To settle/Select_iDeal_method'))

WebUI.delay(2)

WebUI.click(findTestObject('Page_Afrekenen/Page_Afrekenen/Click_place-order'))

WebUI.delay(5)

WebUI.verifyElementPresent(findTestObject('Page_8800000500 - Secure payment via Mollie/Select_payment_Gateway'), 2)

WebUI.click(findTestObject('Page_8800000500 - Secure payment via Mollie/Select_payment_Gateway'))

WebUI.delay(2)

WebUI.click(findTestObject('Page_8800000500 - Secure payment via Mollie/Select_PaidPayment'))

WebUI.delay(2)

WebUI.click(findTestObject('Page_Order 8800000501 - Veilig betalen via Mollie/Click_Submitbutton'))

WebUI.delay(2)

WebUI.verifyElementPresent(findTestObject('Page_Success Page/Confirm_OrderPlaced'), 4)

