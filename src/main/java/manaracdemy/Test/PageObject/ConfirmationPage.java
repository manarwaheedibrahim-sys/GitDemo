package manaracdemy.Test.PageObject;

import manaracdemy.Test.AbstractComponents.AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

public class  ConfirmationPage extends AbstractComponent {
          WebDriver driver;

    public  ConfirmationPage(WebDriver driver)
    {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }


    @FindBy(css="h1.hero-primary")// this is element of confirmation massage
    WebElement confirmationMassage;



    public  String getConfirmationMassage()
    {
        return confirmationMassage.getText();// هنا بجيب النص اللى جوه العنصر

    }



}
