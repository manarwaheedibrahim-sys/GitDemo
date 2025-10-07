package manaracdemy.Test.Tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class StandTestCopyOriginal {
    public static void main(String[] args){
        String ProductName = "ZARA COAT 3";// هنا عملنا متغير برودكيت نيم يعبر عن اسم المنتج اللى عايز اختبره
       // String SecondProductName = "ADIDAS ORIGINAL";  // إضافة اسم المنتج الثاني
        WebDriverManager.chromedriver().setup();//هنا بعمل اعدادات للكروم درايف
        //WebDriverManager.firefoxdriver().setup(); // لو عايز استخدم فايرفوكس
        //WebDriverManager.edgedriver().setup(); // لو عايز استخدم ايدج
        WebDriver driver = new ChromeDriver();//هنا بفتح صفحة الكروم
        //WebDriver driver=new FirefoxDriver(); // لو عايز استخدم فايرفوكس
        //WebDriver driver=new EdgeDriver(); // لو عايز استخدم ايدج
        driver.manage().window().maximize();//هنا بعمل ماكس للصفحة
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//هنا بعمل انتظار للصفحة 10 ثوانى لو العنصر مش لاقيه
        driver.get("https://rahulshettyacademy.com/client/#/auth/login");//هنا بفتح اللينك اللى عايز اختبره

        // Login page
        driver.findElement(By.xpath("//input[@id='userEmail']")).sendKeys("mamarwaheedibrahim@gmail.com");// email
        driver.findElement(By.xpath("//input[@id='userPassword']")).sendKeys("Tag142019");// password
        driver.findElement(By.cssSelector("#login")).click();// login button
           //wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));//هنا بعمل انتظار صريح 10 ثوانى
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));//ه

        // Product Catalogue page
        List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));//هنا بجيب كل المنتجات اللى فى الصف��ة وبخزنها فى ليست

        // إضافة المنتج الأول
        WebElement prod = products.stream().filter(product ->
                product.findElement(By.cssSelector("b")).getText().equalsIgnoreCase(ProductName)).findFirst().orElse(null);//هنا بعمل فلتر ان لما تلاقى اسم المنتج اللى انا عايزه اختاره واضغط اوك
             prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();//هنا بضغط على زر اضافه الى السلة

        // هعمل انتظار
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));//هنا بعمل انتظار لحد ما العنصر اللى فيه اضافه الى السله يظهر
        wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));//هنا بعمل انتظار لحد ما العنصر اللى فيه اضافه الى السله يختفى

        // إضافة المنتج الثاني
       // WebElement prod2 = products.stream().filter(product ->
        //        product.findElement(By.cssSelector("b")).getText().equalsIgnoreCase(SecondProductName)).findFirst().orElse(null);//هنا بعمل فلتر ان لما تلاقى اسم المنتج اللى انا عايزه اختاره واضغط اوك
       // prod2.findElement(By.cssSelector(".card-body button:last-of-type")).click();//هنا بضغط على زر اضافه الى السلة

        // هعمل انتظار
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));//هنا بعمل انتظار لحد ما العنصر اللى فيه اضافه الى السله يظهر
        wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));//هنا بعمل انتظار لحد ما العنصر اللى فيه اضافه الى السله يختفى

        // Cart page
        driver.findElement(By.cssSelector("[routerlink*='cart']")).click();//هنا بضغط على ايقونه السله

        //هنا بعمل تحقق ان المنتج اللى انا ضفته موجود فى السله
        List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));//هنا بجيب كل المنتجات اللى فى السله وبخزنها فى ليست
        boolean match = cartProducts.stream().anyMatch(cartProduct ->
                cartProduct.getText().equalsIgnoreCase(ProductName));//هنا بعمل فلتر ان لما تلاقى اسم المنتج اللى انا ضفته فى السله

        Assert.assertTrue(match);//هنا بعمل تحقق ان المنتج اللى انا ضفته موجود فى السله

        //هنا بضغط على زر اتمام الطلب-"Checkout"
        driver.findElement(By.cssSelector(".totalRow button")).click();//هنا بضغط على زر اتمام الطلب

        // Checkout page //country selection دى طريقة تانية ل اختيار البلد
       /* Actions a = new Actions(driver);    //هنا بعمل اوبجكت من الاكشن
        a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")),"Egypt").
                build().perform();//هنا بستخدم الاكشن انى ابعت قيم
               */
        //click on option
        //driver.findElement(By.xpath("//button[contains(@class,'ta-item')][2]")).click();//هنا بضغط على اوبشن مصر)


        // Checkout page //country selection
        driver.findElement(By.xpath("//input[@placeholder='Select Country']")).sendKeys("eg");
        List<WebElement> option = driver.findElements(By.cssSelector(".ta-item span"));
        option.stream().filter(option1 -> option1.getText().equalsIgnoreCase("Egypt")).findFirst().orElse(null).click();


         //complete order-"Button Place Order"
        driver.findElement(By.cssSelector(".action__submit")).click();//هنا بضغط على زر اكمل الطلب)


        // Confirmation page //هنا بعمل تحقق ان الرساله اللى ظهرت لى بعد ما اكمل الطلب هى اللى انا متوقعها
        String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();//هنا بخزن الرساله اللى بتظهر لى بعد ما اكمل الطلب فى سترينج


        // System.out.println(confirmMessage);//هنا بطبع الرساله اللى بتظهر لى بعد ما اكمل الطلب
        Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
        driver.quit();//هنا بقفل الصفحة
    }
}



        /*
               دى بدل for
        option.stream().filter(option1 -> option1.getText().equalsIgnoreCase("Egypt")).findFirst().orElse(null).click();//هنا بعمل فلتر ان لما تلاقى اوبشن مصر اختاره واضغط اوك
         */

        /*
        for (WebElement option :options ) // هنا بعمل معدله ان لما تلقى اوبشن مصر اختاره واضغط اوك واكسر الحلقة
        {
            if (option.getText().equalsIgnoreCase("Egypt"))//لو لقيت اوبشن مصر
            {
                option.click();//اضغط اوك
                break;//اكسر الحلقة
            }
        }


        driver.findElement(By.cssSelector(".btnn.action__submit.ng-star-inserted")).click();//هنا بضغط على زر اكمل الطلب
        System.out.println(driver.findElement(By.cssSelector("label[class='ng-star-inserted']")).getText());//هنا بطبع الرساله اللى بتظهر لى بعد ما اكمل الطلب

         /*دى طريقه اخره لى جزءادخل من اول ُegو

        Actions a=new Actions(driver);//هنا بعمل اوبجكت من الاكشن
        a.sendKeys(driver.findElement(By.xpath("//input[@placeholder='Select Country']")),"Egypt")
                .build().perform();//هنا ب��تخدم الاكشن انى ابعت قيمه مصر فى مكان country

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));//هنا بعمل انتظار لحد ما العنصر اللى فيه اوبشنات يظهر


        driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
        Thread.sleep(1000);//هنا بعمل انتظار 1 ثانيه عشان الصفحة تحمل

        driver.findElement(By.cssSelector(".action__submit")).click();//هنا بضغط على زر اكمل الطلب

            */