package manaracdemy.Test.Tests;

import manaracdemy.Test.PageObject.*;
import manaracdemy.TestComponents.BaseTest;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

// هنا بعمل extends BaseTest عشان اورث او اخد من ال اعدات المتصفح و اعدات فتح url
public class BaseStandTest2 extends BaseTest {
    String ProductName = "ZARA COAT 3";
    String SecondProduct = "ADIDAS ORIGINAL";

//groups = {"purchase"} هنا بعمل جروب عشان لو عاوز اشغل التست اللى فيها جروب معين
    @Test(dataProvider = "getData",groups = {"purchase"})// هنا بعمل داتا بروفايدر عشان ابعت بيانات للتست اللى تحتها

    public void submitOrder(HashMap<String,String> input) throws InterruptedException {


        // هنا بعمل استدعاء للدالة initializeDriver اللى موجودة فى BaseTest وبتعمل اعدادات للمتصفح اللى انا هستخدمه
        // هنا قولت LoginPageObject loginPage = lunchApplication ع شان انا معرفهاlunchApplication فى صفحة ال BaseTest ع شان قولت يساوى ع شان يرجع البيانات الى loginPage
        // ليه لغيت دى بعد ما كتبتها ع شان هحطها  فى صفحة ال BaseTest و اعملها public وهنا بيرث منها
        /*  LoginPageObject loginPage =lunchApplication();// هنا بعمل استدعاء للدالة lunchApplication اللى موجودة فى BaseTest وبتفتحلى اللينك*/


        /**  الجزء داه لغيته عشان عملت دالة فى ال BaseTest اسمها lunchApplication وinitializeDriver نقلتهم فيها
         WebDriverManager.chromedriver().setup();
         WebDriver driver = new ChromeDriver();
         driver.manage().window().maximize();
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

         // صفحة اللوجن
         LoginPageObject loginPage = new LoginPageObject(driver);
         loginPage.goTo();
         */

        loginPage.loginApplication(input.get("email"),input.get("password"));// هنا بعمل استدعاء للدالة loginApplication اللى موجودة فى LoginPageObject وببعتلها ال email وال password اللى انا عايزها من فايل json عن طريق ال HashMap اللى انا بعتته للتست داه

        // صفحةProduct
        ProductObject productObject = new ProductObject(driver);

        List<WebElement> products = productObject.getproductList();

        /*إضافة المنتج الأول*/
        //productObject.addProductToCart(ProductName);
        productObject.addProductToCart(input.get("product1"));// هنا بعمل استدعاء للدالة addProductToCart اللى موجودة فى ProductObject وببعتلها اسم المنتج اللى انا عايزه من فايل json عن طريق ال HashMap اللى انا بعتته للتست داه


        /* إضافة المنتج الثاني*/
       // productObject.addProductToCart(SecondProduct);
        productObject.addProductToCart(input.get("product2"));


        productObject.goToCartPage();

        // صفحةCart
        CartPage cartPage = new CartPage(driver);
        boolean match = cartPage.verifyProductDisplay(input.get("product1"));

        boolean match2 = cartPage.verifyProductDisplay(input.get("product2"));
        Assert.assertTrue(match);
        Assert.assertTrue(match2);
        cartPage.goToCheckout();


        // صفحةCheckout
        CheckoutPage checkoutPage = new CheckoutPage(driver); // هنا بعمل استدعاء للكلاس CheckoutPage
        checkoutPage.selectCountry("Egypt");// هنا بعمل استدعاء للدالة selectCountry اللى موجودة فى CheckoutPage وببعتلها اسم الدولة اللى انا عايزها
        checkoutPage.submitOrder();// هنا بعمل استدعاء للدالة submitOrder اللى موجودة فى CheckoutPage وبتضغط على زرار Place Order


        // صفحةConfirmation
        ConfirmationPage confirmationPage = new ConfirmationPage(driver);// هنا بعمل استدعاء للكلاس ConfirmationPage
        String confirmationMassage = confirmationPage.getConfirmationMassage();// هنا بعمل استدعاء للدالة getverifyconfirmationMassage اللى موجودة فى ConfirmationPage وبتجيبلى رسالة التأكيد


        Assert.assertTrue(confirmationMassage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));// هنا بعمل تحقق من رسالة التأكيد
        //driver.close(); //  لغيت دى عشان عملتها فى ال BaseTest فى الدالة tearDown


    }


    @Test(dependsOnMethods = {"submitOrder"})
    // هنا بعمل depend على ال test اللى فوق عشان لما يشغل ال test اللى فوق يخلص الاول وبعدين يشغل ال test داه
    //OrderHistoryTest --هنا بعمل تست عشان اتاكد ان الطلب اللى انا عملته ظهر فعلا فى صفحة ال Order History
    public void OrderHistoryTest() {
        loginPage.loginApplication("mamarwaheedibrahim@gmail.com", "Tag142019");
        OrderPage orderPage = new OrderPage(driver);
        orderPage.goToOrdersPage();
        Assert.assertTrue(orderPage.verifyOrderDisplay(ProductName));
    }




      //extent report

    @DataProvider
    public Object[][] getData() throws IOException
    {

       List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir") + "//src//test//java//Data//purchaseOrder.json");
        return new Object[][]  {{data.get(0)},{data.get(1)}};
    }



    /*
     @DataProvider// هنا بعمل داتا بروفايدر عشان ابعت بيانات للتست اللى تحتها
     public Object[][] getData() throws IOException// هنا بعمل ميثود اسمها getData وبترجع Object 2D array
     {
     //  هنا بعمل HashMap عشان ابعت بيانات للتست اللى تحتهاوبستخدم Object عشان ابعت بيانات من نوع String و Integerو Double
     HashMap <String,String> map = new HashMap <String,String>();
     map.put("email", "mamarwaheedibrahim@gmail.com");//هنا ببعت بيانات للتست map.put
     map.put("password", "Tag142019");//map.put
     map.put("product1", "ZARA COAT 3");
     map.put("product2", "ADIDAS ORIGINAL");


     HashMap <String,String> map1 = new HashMap <String,String>();
     map1.put("email", "magedunix@outlook.com");//هنا ببعت بيانات للتست map.put
     map1.put("password", "P@ssw0rd");//map.put
     map1.put("product1", "ADIDAS ORIGINAL");
     map1.put("product2", "ADIDAS ORIGINAL");
     return new Object[][]  {{map},{map1}};
     */


}