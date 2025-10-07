package Cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "src/test/java/Cucumber", // here i will specify the path of the feature files
        glue = "manaracdemy.StepDefination", // here i will specify the path of the step definition files
        plugin = {"html:target/cucumber.html"}, // here i will specify the path of the report file
        monochrome = true,
tags = "@Regression")// to make the console output more readable



public class TestNGTestRunner  extends AbstractTestNGCucumberTests {

}
