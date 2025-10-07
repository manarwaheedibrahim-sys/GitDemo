package manaracdemy.TestComponents;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Retry implements IRetryAnalyzer {

     int count =0;
     int maxTry =1;// هنا بحدد اعادة المحاولة كام مرة لو التست فشل
    @Override
    public boolean retry(ITestResult iTestResult)
    {
        if (count<maxTry)// here check if count is less than maxTry
        {
            count++;// incrementing the count value
            return true;// Tells TestNG to re-run the test
        }
        return false;
    }
}
