package manaracdemy.TestComponents;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import manaracdemy.Test.resources.ExtentReportNG;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;
import java.lang.reflect.Field;

public class Listeners extends BaseTest implements ITestListener {


    /**
     * @param result
     */
    ExtentTest test;// هنا بعمل اوبجكت من ال ExtentTest عشان استخدمه فى ال Listener
    ExtentReports extent = ExtentReportNG.getReportObject();// هنا بعمل اوبجكت من ال ExtentReports عشان استخدمه فى ال Listener

    ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();// هنا بعمل; ThreadLocal عشان اعمل تزامن بين التستات اللى بتشتغل فى نفس الوقت

    @Override
    public void onTestStart(ITestResult result)// هنا بعمل اوفر رايد للدالة onTestStart اللى بتشتغل اول ما التست بيبدأ
    {
        test = extent.createTest(result.getMethod().getMethodName());// هنا بعمل createTest عشان يظهر اسم التست اللى بيشتغل فى التقرير
        extentTest.set(test);//unique for each thread id(ErrorValidationTest) // هنا بعمل set عشان اعمل تزامن بين التستات اللى بتشتغل فى نفس الوقت
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        extentTest.get().log(Status.PASS, "Test Passed");// هنا بعمل log عشان يظهر فى التقرير ان التست داه نجح
    }


    @Override   //Screenshot
    public void onTestFailure(ITestResult result) {
        ITestListener.super.onTestFailure(result);
        extentTest.get().fail(result.getThrowable());// هنا بعمل fail عشان يظهر فى التقرير ان التست داه فشل و يظهرلى الخطا اللى حصل




        try
        {// هنا بعمل تراى كاتش عشان لو حصل اى ايرور فى جلب ال driver
           driver=(WebDriver) result.getTestClass().getRealClass()// هنا بجيب ال driver اللى فى ال BaseTest عشان استخدمه فى اخد السكرين شوت
                .getField("driver").get(result.getInstance());

        } catch (Exception e1) {// لو حصل اى ايرور يطبع الايرور داه
            e1.printStackTrace();
        }



        //  Screenshot // هنا بعمل سكرين شوت عشان لو التست فشل ياخد سكرين شوت و يظهره فى التقرير
        String filePath = null;// هنا بعمل سترينج عشان احفظ فيه مكان السكرين شوت اللى هيتاخد
        try {// هنا بعمل تراى كاتش عشان لو حصل اى ايرور فى اخد السكرين شوت
            filePath= getScreenshot(result.getMethod().getMethodName(),driver);// here call method getScreenshot  in BaseTest and driver as parameter because I need it for call the method
            // هنا بجيب مكان السكرين شوت اللى اتاخد و بخزنه فى السترينج اللى عملته فوق
        } catch (IOException e) {// لو حصل اى ايرور فى اخد السكرين شوت يطبع الايرور داه
            e.printStackTrace();// هنا بطبع الايرور اللى حصل
        }

        extentTest.get().addScreenCaptureFromPath(filePath,result.getMethod().getMethodName());
          // هنا بضيف السكرين شوت اللى اتاخد فى التقرير عشان يظهر مع الخطا اللى حصل
    }


    @Override
    public void onTestSkipped(ITestResult result) {
        ITestListener.super.onTestSkipped(result);
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
    }

    @Override
    public void onTestFailedWithTimeout(ITestResult result) {
        ITestListener.super.onTestFailedWithTimeout(result);
    }

    @Override
    public void onStart(ITestContext context) {
        ITestListener.super.onStart(context);
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();// هنا بعمل flush عشان احفظ كل حاجة اتكتبت فى التقرير
    }

}