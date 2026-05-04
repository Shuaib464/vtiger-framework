package generic_utility;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;

public class DataProviderClass {
	
	@DataProvider(name = "loginData")
	public Object[][] getLoginData() throws EncryptedDocumentException, IOException {
		FileUtility ful = new FileUtility();
		ful.getExcelFile("./src/test/resources/testdata/TestScriptData.xlsx");
		
		return ful.getDataForDataProvider("Login");
	}
}
