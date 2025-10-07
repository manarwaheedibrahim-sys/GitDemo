package manaracdemy.Test.PageObject;

import manaracdemy.Test.AbstractComponents.AbstractComponent;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

/**
 * ProductObject class represents the products page and handles product-related operations
 */
public class ProductObject extends AbstractComponent {
    private WebDriver driver;

    @FindBy(css = ".mb-3")
    private List<WebElement> products;

    @FindBy(css = ".ng-animating")
    private WebElement spinner;

    private final By productsBy = By.cssSelector(".mb-3");
    private final By addToCart = By.cssSelector(".card-body button:last-of-type");
    private final By toastMessage = By.cssSelector("#toast-container");

    public ProductObject(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public By getProductsLocator() {
        return productsBy;
    }

    public List<WebElement> getproductList() {
        waitForElementToAppear(productsBy);
        return products;
    }

    public WebElement getProductByName(String productName) {
        waitForElementToAppear(productsBy);
        WebElement prod = getproductList()
                .stream()
                .filter(product ->
                        product.findElement(By.cssSelector("b"))
                                .getText().equalsIgnoreCase(productName))

                .findFirst()
                .orElse(null);
        if (prod == null) {
            throw new NoSuchElementException("Product not found: " + productName);
        }
        return prod;
    }

    public void addProductToCart(String productName) throws InterruptedException {
        WebElement prod = getProductByName(productName);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            wait.until(ExpectedConditions.elementToBeClickable(prod.findElement(addToCart)));
            prod.findElement(addToCart).click();
            waitForElementToAppear(toastMessage);
            waitForElementToDisappear(spinner);
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", prod);
            Thread.sleep(500);
            wait.until(ExpectedConditions.elementToBeClickable(prod.findElement(addToCart)));
            prod.findElement(addToCart).click();
        }
    }
}
