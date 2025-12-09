import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS

def res = WS.sendRequest(findTestObject('API/GET_GetUser', [('userId'): GlobalVariable.userId]))

WS.verifyElementPropertyValue(res, 'data.email', 'john@example.com')
WS.verifyElementPropertyValue(res, 'data.name', 'John Doe')
