import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.util.KeywordUtil

// This script expects a Test Object file under Test Objects/API/POST_CreateUser.txt (replace with actual Katalon TestObject)
def response = WS.sendRequest(findTestObject('API/POST_CreateUser'))

WS.verifyResponseStatusCode(response, 201)

// Extract id (adjust JSON path to your API)
def userId = WS.getElementPropertyValue(response, 'data.id')
KeywordUtil.logInfo("Created userId: " + userId)

GlobalVariable.userId = userId
