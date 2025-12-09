import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS

def userId = GlobalVariable.userId

def response = WS.sendRequest(findTestObject('API/GET_GetUser', [('userId'): userId]))

WS.verifyResponseStatusCode(response, 200)
WS.verifyElementPropertyValue(response, 'data.id', userId)
