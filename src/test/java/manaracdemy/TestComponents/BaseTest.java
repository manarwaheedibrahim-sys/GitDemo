package manaracdemy.TestComponents;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.bonigarcia.wdm.WebDriverManager;
import manaracdemy.Test.PageObject.LoginPageObject;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

public class BaseTest {
    protected WebDriver driver;
    protected LoginPageObject loginPage;

    /** دى صفحة ال BaseTest اللى هيرث منها كل الصفحات التانية
    هنا بعمل دالة اسمها initializeDriver عشان تعمل اعدادات للمتصفح اللى انا هستخدمه
        */

    public WebDriver initializeDriver() throws IOException {
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"//src//main//java//manaracdemy//Test//resources//Config.GloballData.properties");
        prop.load(fis);

        String browserName = System.getProperty("browser")!=null ? System.getProperty("browser") : prop.getProperty("browser");
        System.out.println("Selected browser: " + browserName);

        try {
            if (browserName.contains("chrome")) {
                ChromeOptions options = new ChromeOptions();
                WebDriverManager.chromedriver().setup();
                if (browserName.contains("headless")) {
                    System.out.println("Configuring Chrome headless mode...");
                    options.addArguments("--headless=new");
                    options.addArguments("--disable-gpu");
                    options.addArguments("--no-sandbox");
                    options.addArguments("--disable-dev-shm-usage");
                    options.addArguments("--window-size=1920,1080");
                }
                driver = new ChromeDriver(options);
            }
            else if (browserName.contains("edge")) {
                EdgeOptions options = new EdgeOptions();
                System.setProperty("webdriver.edge.driver", "C:/Users/Manar/Downloads/edgedriver_win64/msedgedriver.exe");                if (browserName.contains("headless")) {
                    System.out.println("Configuring Edge headless mode...");
                    options.addArguments("--headless");
                    options.addArguments("--disable-gpu");
                    options.addArguments("--no-sandbox");
                    options.addArguments("--disable-dev-shm-usage");
                    options.addArguments("--window-size=1920,1080");
                }
                driver = new EdgeDriver(options);
            }
            else if (browserName.equalsIgnoreCase("firefox")) {
                FirefoxOptions options = new FirefoxOptions();
                WebDriverManager.firefoxdriver().setup();
                if (browserName.contains("headless")) {
                    options.addArguments("-headless");
                    options.addArguments("--width=1920");
                    options.addArguments("--height=1080");
                }
                driver = new FirefoxDriver(options);
            }

            if (driver != null) {
                driver.manage().window().setSize(new Dimension(1920, 1080));
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                driver.manage().window().maximize();
            } else {
                throw new RuntimeException("Failed to initialize WebDriver for browser: " + browserName);
            }

            return driver;
        } catch (Exception e) {
            System.out.println("Error initializing driver: " + e.getMessage());
            throw e;
        }
    }


    @BeforeMethod(alwaysRun = true)//alwaysRun = true عشان يتنفذ مهما كانت الجروب اللى هتشغلها
    // هنا بعمل دالة اسمها lunchApplication عشان تفتح اللينك اللى انا عايز اختب
    public LoginPageObject lunchApplication() throws IOException {
        try {
            driver = initializeDriver();
            loginPage = new LoginPageObject(driver);
            loginPage.goTo();
            return loginPage;
        } catch (Exception e) {
            System.out.println("Error in lunchApplication: " + e.getMessage());
            throw e;
        }
    }

    public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException { // rede json to string
        String jsonContent = FileUtils.readFileToString(new File(filePath), StandardCharsets.UTF_8);
        // String to hashmap - jackson databind

        ObjectMapper mapper= new ObjectMapper();
        // convert json string to hashmap
        // List<HashMap<String,String>> data = mapper.readValue شرح الجزء داه ليه انى بستخدم لست عشان اقدر ابعت اكتر من داتا فى ملف ال json
        //(jsonContent, new TypeReference<List<HashMap<String,String>>>(){}) -  new TypeReference دى عشان اعرف ال jackson انى عاوز احول ال json الى لست من نوع هاش ماب
        List<HashMap<String,String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){});

        return data;

    }


    //Screenshot
    public String getScreenshot(String testCaseName,WebDriver driver) throws IOException
    {
        TakesScreenshot ts = (TakesScreenshot) driver;// هنا بعرف ال driver على انه من نوع TakesScreenshot عشان اقدر اخد سكرين شوت
        File source =ts.getScreenshotAs(OutputType.FILE);// هنا بعمل سكرين شوت
        File file = new File(System.getProperty("user.dir") +"//reports//" +testCaseName+ ".png");// هنا بحدد مكان حفظ الصورة
        FileUtils.copyFile(source,  file);

        return (System.getProperty("user.dir") +"//reports//" +testCaseName+ ".png");
    }



    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception e) {
                System.out.println("Error in tearDown: " + e.getMessage());
            }
        }
    }
}
