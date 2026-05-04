package listener_utility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Listener_Retry implements IRetryAnalyzer{
	
	int initialCount = 0;
	int finalCount = 2;
	
	@Override
	public boolean retry(ITestResult result) {
		if(initialCount < finalCount) {
			initialCount++;
			return true;
		}
		return false;
	}
}
