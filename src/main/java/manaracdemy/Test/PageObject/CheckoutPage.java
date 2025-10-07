package manaracdemy.Test.PageObject;

import manaracdemy.Test.AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

public class CheckoutPage extends AbstractComponent {

    WebDriver driver;
    public CheckoutPage(WebDriver driver)
    {
        super(driver);//يمرر الـ WebDriver إلى الكلاس الأب AbstractComponent ليستفيد من دوال عامة مثل الانتظار أو التحقق من العناصر
        //initialization
        this.driver = driver;//يخزن الـ WebDriver في الكلاس الحالي لاستخدامه في التفاعل مع عناصر الصفحة
        PageFactory.initElements(driver,this);

    }
   @FindBy(css =".action__submit")// this is element of place order button
    WebElement submit;

   // @FindBy(xpath ="//input[@placeholder='Select Country']" )// this is element of country text box
   @FindBy(css = "input[placeholder='Select Country']")// this is element of country text box
    WebElement country;

    @FindBy(css = ".ta-results button")// this is element of all suggestions
    List<WebElement> suggestions;

    public void selectCountry (String countryName)
    {
        Actions a = new Actions(driver);// هنا بعمل كائن من كلاس Actions عشان اقدر استخدمه فى الكتابة فى ال text box
        a.sendKeys(country, countryName).build().perform();// هنا بكتب اسم الدولة اللى انا عايزها فى ال text box
        waitForElementToAppear(By.cssSelector(".ta-results"));// هنا بعمل انتظار لحد ما العنصر يظهر

        //هنا بعمل لوب عشان يدور على اسم الدولة اللى انا عايزها ويعمل عليها كليك
        for(WebElement suggestion : suggestions) {
            if(suggestion.getText().trim().equalsIgnoreCase(countryName)) {
                suggestion.click();
                break;
            }
        }
    }

    public WebElement getSubmitButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(submit));
        return submit;
    }

        public void submitOrder()// هنا بعمل دالة عشان اضغط على زرار Place Order
     {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(submit));

            submit.click();// هنا بعمل كليك على زرار Place Order
     }










}
