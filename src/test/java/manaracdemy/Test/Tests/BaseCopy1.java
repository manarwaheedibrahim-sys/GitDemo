package manaracdemy.Test.Tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import manaracdemy.Test.PageObject.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class BaseCopy1 {
    public static void main(String[] args) throws InterruptedException {
        String ProductName = "ZARA COAT 3";
       // String SecondProductName = "ADIDAS ORIGINAL"; // إضافة المنتج الثاني
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        /**
        ليه نعمل كائنObject بدل ما نكتب الكود مباشرة- لأننا بنستخدم نمط Page Object Model (POM)، والهدف منه
- فصل الأكواد الخاصة بكل صفحة في كلاس مستقل.  - تسهيل الصيانة والتعديل. - إعادة استخدام الكود في أكثر من اختبار- توثيق كل صفحة بشكل واضح ومنظم
         */

         /**
                  // صفحة اللوجن
        /* إنشاء كائن يمثل صفحة login-page باستخدام Page Objectع شان اربط ببيها login-pageع شان يستقبل ويرسل معلومات// هنا بعمل استدعاء للكلاس LoginPageObject*/
        LoginPageObject loginPage = new LoginPageObject(driver);

        /*هنا بعمل استدعاء للدالة GoTo اللى موجودة فىLoginPageObject */

        loginPage.goTo();
        loginPage.loginApplication("mamarwaheedibrahim@gmail.com", "Tag142019");

        /*ينفّذ عملية تسجيل الدخول إلى التطبيق باستخدام البريد الإلكتروني وكلمة المرور المحددين، ويعيد توجيه المستخدم إلى الصفحة التالية بعد نجاح المصادقة.*/
        /*  عرفت userEmailوpassword فى LoginPage وبقوله دى البيانات اللى هدخلها فى الايميل والباسورد*/




                     // صفحةProduct
         /*ينشئ كائنًا من صفحة  ProductCatalogue المنتجات ويستدعي قائمة العناصر المعروضة فيها للتفاعل معها لاحقًا.*/
        ProductObject  productObject =new ProductObject(driver);

        /* هنا بعمل استدعاء للكلاس  ProductObject وادخلت البيانات اللى هستخدمها فى تسجيل الدخول الايميل والباسورد*/
        loginPage.loginApplication("mamarwaheedibrahim@gmail.com", "Tag142019");
        List<WebElement> products = productObject.getproductList();
        /*إضافة المنتج الأول*/
        productObject.addProductToCart(ProductName);

           /* إضافة المنتج الثاني*/
         //  productObject.addProductToCart(SecondProductName);

        // هنا بعمل استدعاء للدالة goToCartPage اللى موجودة فى Abstract و بتنقلنى على صفحة ال CartPage ليه كتبت من productObject   لانها ورثت من AbstractComponent ع شان مش  ينفع اعمل استدعاء للكلاس AbstractComponent
        productObject.goToCartPage();//

           // صفحةCart
        CartPage cartPage = new CartPage(driver);// هنا بعمل استدعاء للكلاس CartPage
        boolean match = cartPage.verifyProductDisplay(ProductName);// هنا بعمل استدعاء للدالة VerifyProductDisplay اللى موجودة فى CartPage وبتجيبلى اسم المنتج اللى انا ضفته فى السلة
        Assert.assertTrue(match); /* التحقق من وجود المنتج في السلة*/
        cartPage.goToCheckout();// هنا بعمل استدعاء للدالة goToCheckout اللى موجودة فى CartPage و بتنقلنى على صفحة الCheckoutPage


        /* همسح السطرين دول لو هضيف منتجين في السلةوهحط بدلهم الكومنت بتاع منتجين*/
       // boolean match = cartPage.VerifProductDisplay(ProductName);// التحقق من وجود المنتج في السلة
        //Assert.assertTrue(match); /** التحقق من وجود المنتج في السلة*/
        /*التحقق من وجود المنتجين في السلة -- دى الطريقه لاضافه منتجين
        Boolean match1 = cartPage.VerifProductDisplay(ProductName);// التحقق من وجود المنتج الأول في السلة
        Boolean match2 = cartPage.VerifProductDisplay(SecondProductName);// التحقق من وجود المنتج الثاني في السلة
        Assert.assertTrue(match1);// التحقق من وجود المنتج الأول في السلة
        Assert.assertTrue(match2);// التحقق من وجود المنتج الثاني في السلة
         */

              // صفحةCheckout
         CheckoutPage checkoutPage =new CheckoutPage(driver);// هنا بعمل استدعاء للكلاس CheckoutPage
         checkoutPage.submitOrder();// هنا بعمل استدعاء للدالة submitOrder اللى موجودة فى CheckoutPage وبتضغط على زرار Place Order


        ConfirmationPage ConfirmationPage =new ConfirmationPage(driver);
        String confirmationMassage = ConfirmationPage.getConfirmationMassage();// هنا بعمل استدعاء للدالة getverifyconfirmationMassage اللى موجودة فى ConfirmationPage وبتجيبلى رسالة التأكيد

        Assert.assertTrue(confirmationMassage.equalsIgnoreCase("THANk YOU FOR THE ORDER."));// هنا بعمل تحقق من رسالة التأكيد
        driver.close();


    }
}