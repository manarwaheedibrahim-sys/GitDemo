package manaracdemy.Test.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportNG {


    public static ExtentReports getReportObject()
    {
        //ExtentReports ,Extent-parkReporter, هي اللى بتظهرلى التقرير بشكل حلو
        String path = System.getProperty("user.dir")+"//reports/index.html";   // dah for save report  in folder on my project
        ExtentSparkReporter reporter = new ExtentSparkReporter(path);// هنا بحدد مكان حفظ التقرير
        reporter.config().setReportName("Web Automation Results");// هنا بحدد اسم التقرير
        reporter.config().setDocumentTitle("Test Results");// هنا بحدد عنوان التقرير اللى بيظهر فوق

        ExtentReports extent = new ExtentReports();// هنا بعمل اوبجكت من ال ExtentReports
        extent.attachReporter(reporter);// هنا بربط ال ExtentReports مع ال ExtentSparkReporter
        extent.setSystemInfo("Tester", "Manar");// هنا بضيف اسم اللى
        return extent;
    }
}
