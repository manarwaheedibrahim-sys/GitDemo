package manaracdemy.Test.AbstractComponents;

import manaracdemy.Test.PageObject.OrderPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

// parent// AbstractComponent هو كلاس أب للكلاسات التانية اللى هتستخدم الدوال اللى فيه
public class AbstractComponent {
    WebDriver driver;

    public AbstractComponent(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }


    //هنا بعمل تعريف للعنصر اللى هستخدمه فى كل الصفحات
    // ليه عملنا هناElement ايقون العربه هنا لانه موجود فى Header مشترك فى كل الصفحات
    @FindBy(css = "[routerlink*='cart']")// هنا ع شان يظغط ع ايقونه العربة
            WebElement cartHeader; //هنا بعمل تعريف للعنصر اللى هستخدمه فى كل الصفحات وبسمية cartHeader وبخزنه فى WebElement بتاع ايقونه العربة




    @FindBy(css = "[routerlink*='myorders']")// هنا ع شان يظغط ع ايقونه العربة
    WebElement orderHeaders; //هنا بعمل تعريف للعنصر اللى هستخدمه فى كل الصفحات وبسمية cartHeader وبخزنه فى WebElement بتاع ايقونه العربة



    public void waitForElementToAppear(By findBy) {//الدالة تستقبل Locator وتنتظر ظهور العنصر المحدد به على الصفحة خلال ٥ ثوان باستخدام WebDriverWait.
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));// هنا بعمل انتظار لحد ما العنصر يظهر
        wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));// why add findBy ?
        // لانه بيستقبل ال Locatorو بيستخدمه عشان يلاقى العنصر على الصفحة
    }

    // الجزء داه بيكلم المثيود getErrorMessage فى loginPageObject
    public void waitForElementToAppear(WebElement findBy) {//الدالة تستقبل عنصر ويب وتنتظر ظهوره على الصفحة خلال ٥ ثوان باستخدام WebDriverWait.
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));// هنا بعمل انتظار لحد ما العنصر يظهر
        wait.until(ExpectedConditions.visibilityOf(findBy));// why add findBy ?
        // لانه بيستقبل ال Locatorو بيستخدمه عشان يلاقى العنصر على الصفحة
    }



    public void goToCartPage()
    {
        cartHeader.click();
    }


    public  OrderPage goToOrdersPage()
    {
        orderHeaders.click();
        OrderPage OrderPage = new OrderPage(driver);
        return OrderPage;
    }




    public void waitForElementToDisappear(WebElement ele) throws InterruptedException //الدالة تستقبل قائمة من عناصر الويب وتنتظر حتى تختفي جميعها من الصفحة خلال ٥ ثوان باستخدام WebDriverWait.
    { Thread.sleep(1000); //لو طلع خطا هنا هشيل السطرين الى تحت واستعمل دى

       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));// هنا بعمل انتظار لحد ما العنصر يختفى
     //wait.until(ExpectedConditions.invisibilityOfAllElements(ele));// هنا بعمل انتظار لحد ما العنصر يختفى و

    }



    public void waitForElementToBeClickable(WebElement element)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    /**

    public void clickLoginButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#login")));
        loginButton.click();
    }
        */
}
