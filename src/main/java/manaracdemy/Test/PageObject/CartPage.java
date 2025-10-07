package manaracdemy.Test.PageObject;

import manaracdemy.Test.AbstractComponents.AbstractComponent;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class CartPage extends AbstractComponent {
    private WebDriver driver;

    @FindBy(css = ".totalRow button")
    private WebElement checkoutEle;

    @FindBy(css = ".cartSection h3")
    private List<WebElement> cartProducts;

    @FindBy(css = "[routerlink*='cart']")
    private WebElement cartLink;

    private final By cartPageIdentifier = By.cssSelector(".cartSection");

    public CartPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
        navigateToCart();
    }

    private void navigateToCart() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(cartLink));
            cartLink.click();
            verifyCartPageLoaded();
        } catch (Exception e) {
            System.out.println("Already on cart page or navigation failed");
        }
    }

    private void verifyCartPageLoaded() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartPageIdentifier));
    }

    public boolean verifyProductDisplay(String productName) {
        waitForElementToAppear(cartPageIdentifier);
        return cartProducts.stream()
            .anyMatch(product -> product.getText().trim().equalsIgnoreCase(productName.trim()));
    }

    public void goToCheckout() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.elementToBeClickable(checkoutEle));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", checkoutEle);
            Thread.sleep(500); // Small pause after scroll
            checkoutEle.click();
        } catch (Exception e) {
            // If regular click fails, try JavaScript click
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkoutEle);
        }
    }

    public WebElement getCheckoutButton() {
        verifyCartPageLoaded();
        return checkoutEle;
    }
}
