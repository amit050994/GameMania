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

String orderNumber1 = WebUI.getText(findTestObject('Page_Success Page/Capture_1_PreOrderNumber'))

WebUI.delay(2)

WebUI.click(findTestObject('Page_Success Page/Select_Username'))

WebUI.delay(2)

WebUI.click(findTestObject('Page_Success Page/Select_MyAccount'))

WebUI.delay(4)

WebUI.verifyElementPresent(findTestObject('Page_Mijn Account/Confirm_accountPage'), 2)

WebUI.click(findTestObject('Page_Mijn Account/Open_ordersHistory'))

WebUI.delay(2)

WebUI.verifyElementPresent(findTestObject('Page_Bestellingen/Verify_MyOrdersPage'), 2)

String orderNumber2 = WebUI.getText(findTestObject('Page_Bestellingen/Capture2_OrderNumber'))

WebUI.delay(2)

WebUI.verifyEqual('orderNumber1', 'orderNumber2', FailureHandling.STOP_ON_FAILURE)

WebUI.delay(5)

