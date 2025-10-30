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

WebUI.openBrowser('https://hyvabe.gamemania.com/')

WebUI.delay(2)

WebUI.maximizeWindow()

WebUI.click(findTestObject('Page_Game Mania  PS4, PS5, Xbox, Switch-games en meer/Login button'))

WebUI.delay(2)

WebUI.click(findTestObject('Sign_up page/Create_new_Account'))

WebUI.delay(2)

WebUI.click(findTestObject('Page_Nieuw account aanmaken/Enter_E-mail'))

WebUI.setText(findTestObject('Page_Nieuw account aanmaken/Enter_E-mail'), 'test18@yopmail.com')

WebUI.delay(2)

WebUI.click(findTestObject('Page_Nieuw account aanmaken/input_firstname'))

WebUI.setText(findTestObject('Page_Nieuw account aanmaken/input_firstname'), 'Test')

WebUI.delay(2)

WebUI.click(findTestObject('Page_Nieuw account aanmaken/input_lastname'))

WebUI.setText(findTestObject('Page_Nieuw account aanmaken/input_lastname'), 'ER')

WebUI.delay(2)

WebUI.click(findTestObject('Page_Nieuw account aanmaken/input_password'))

WebUI.setText(findTestObject('Page_Nieuw account aanmaken/input_password'), 'Test@1818')

WebUI.delay(2)

WebUI.click(findTestObject('Page_Nieuw account aanmaken/input_password-confirmation'))

WebUI.setText(findTestObject('Page_Nieuw account aanmaken/input_password-confirmation'), 'Test@1818')

WebUI.delay(2)

WebUI.click(findTestObject('Page_Nieuw account aanmaken/click_show-password'))

WebUI.delay(2)

WebUI.click(findTestObject('Page_Nieuw account aanmaken/click_show-password'))

WebUI.delay(2)

WebUI.click(findTestObject('Page_Nieuw account aanmaken/Click_Gamemania_TC'))

WebUI.delay(2)

WebUI.click(findTestObject('Page_Nieuw account aanmaken/Click_Signup'))

WebUI.delay(2)

WebUI.verifyElementPresent(findTestObject('Page_Game Mania  PS4, PS5, Xbox, Switch-games en meer/signup_Verified'), 2)

WebUI.click(findTestObject('Page_Game Mania  PS4, PS5, Xbox, Switch-games en meer/click_close_notification'))

WebUI.delay(2)

WebUI.click(findTestObject('Page_Game Mania  PS4, PS5, Xbox, Switch-games en meer/Select_profileIcon'))

WebUI.delay(2)

WebUI.click(findTestObject('Page_Game Mania  PS4, PS5, Xbox, Switch-games en meer/click_signout'))

WebUI.delay(7)

