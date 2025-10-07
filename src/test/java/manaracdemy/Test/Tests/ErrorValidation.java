package manaracdemy.Test.Tests;


import manaracdemy.Test.PageObject.CartPage;
import manaracdemy.Test.PageObject.ProductObject;
import manaracdemy.TestComponents.BaseTest;
import manaracdemy.TestComponents.Retry;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import java.util.List;

//  this is page negative scenario
// هنا بعمل extends BaseTest عشان اورث او اخد من ال اعدات المتصفح و اعدات فتح url
public class ErrorValidation extends BaseTest {


    @Test(groups = {"ErrorHandling"},retryAnalyzer = Retry.class)//groups = {"ErrorHandling"} هنا بعمل جروب عشان لو عاوز اشغل التست اللى فيها جروب معين
    public void LoginErrorValidation()
    {

        String ProductName = "ZARA COAT 3";
        String SecondProductName = "ADIDAS ORIGINAL"; // إضافة المنتج الثاني
         // هنا بعمل negative سيناريو لو دخلت باسورد غلط او الميل غلط عشان اتاكد ان رسالة الخطأ اللى هتظهر هى فعلا اللى انا متوقعهاانا هنا كتبت الباسورد غلط
        loginPage.loginApplication("mamarwaheedibrahim@gmail.com", "Tag14201");
        // هنا بعمل اسيرت عشان اتاكد ان رسالة الخطأ اللى ظهرت لما دخلت باسورد غلط هى فعلا رسالة الخطأ اللى انا متوقعها
        // Assert.assertEquals("Incorrect email password.", loginPage.getErrorMessage()); لو عاوزه فشل التست هحط السطر داه زى ماهو

        Assert.assertEquals("Incorrect email or password.", loginPage.getErrorMessage());//لو عاوزه فشل التست هايش السطر داه ع شان اشوف رسالة الخطأ اللى ظهرت ايه
        System.out.println(loginPage.getErrorMessage());

    }




    @Test
    public void productErrorValidation () throws InterruptedException {

        String ProductName = "ZARA COAT 3";
        String SecondProductName = "ADIDAS ORIGINAL"; // إضافة المنتج الثاني
        loginPage.loginApplication("mamarwaheedibrahim@gmail.com", "Tag142019");
        // صفحةProduct
        ProductObject productObject =new ProductObject(driver);

        List<WebElement> products = productObject.getproductList();

        /*إضافة المنتج الأول*/
        productObject.addProductToCart(ProductName);
        /* إضافة المنتج الثاني*/
        productObject.addProductToCart(SecondProductName);

        productObject.goToCartPage();

        // صفحةCart
        CartPage cartPage = new CartPage(driver);
        boolean match = cartPage.verifyProductDisplay("ZARA 33"); // هنا انا كتبت اسم المنتج غلط عشان اعمل سيناريو خطأ
        boolean match2 = cartPage.verifyProductDisplay("ADIDASSz"); // هنا انا كتبت اسم المنتج غلط عشان اعمل سيناريو خطأ
        Assert.assertFalse(match);
        Assert.assertFalse(match2);




    }
}