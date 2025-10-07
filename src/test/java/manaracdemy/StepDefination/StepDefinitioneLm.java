package manaracdemy.StepDefination;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import manaracdemy.Test.PageObject.*;
import manaracdemy.TestComponents.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.time.Duration;
import java.io.IOException;

public class StepDefinitioneLm extends BaseTest {
    private LoginPageObject loginPage;
    private ProductObject productObject;
    private ConfirmationPage confirmationPage;
    private String product1;
    private String product2;

    @Given("I Login on Ecommerce Page")
    public void I_Login_on_ecommerce_page() throws IOException {
        loginPage = lunchApplication();
    }

    @Given("Logged in with username {string} and password {string}")
    public void logged_in_with_username_and_password(String username, String password) {
        productObject = loginPage.loginApplication(username, password);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("dashboard"));
    }

    @When("I add product {string} to cart")
    public void i_add_product_to_cart(String productName) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(productObject.getProductsLocator()));

        if (product1 == null) {
            product1 = productName;
        } else {
            product2 = productName;
        }
        productObject.addProductToCart(productName);
    }

    @When("Checkout and submit the order")
    public void checkout_and_submit_the_order() {
        CartPage cartPage = new CartPage(driver);

        boolean match = cartPage.verifyProductDisplay(product1);
        boolean match2 = cartPage.verifyProductDisplay(product2);
        Assert.assertTrue(match, "Product 1 not found in cart: " + product1);
        Assert.assertTrue(match2, "Product 2 not found in cart: " + product2);

        cartPage.goToCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.selectCountry("Egypt");
        checkoutPage.submitOrder();
        confirmationPage = new ConfirmationPage(driver);
    }

    @Then("{string} message is displayed on the confirmation page")
    public void message_is_displayed_on_the_confirmation_page(String expectedMessage) {
        String confirmationMessage = confirmationPage.getConfirmationMassage();
        Assert.assertTrue(confirmationMessage.equalsIgnoreCase(expectedMessage),
            String.format("Expected message: '%s', but got: '%s'", expectedMessage, confirmationMessage));
        driver.close();

    }


    @Then("^\"([^\"]*)\" message is displayed$")
    public void something_message_is_displayed(String strArg1) throws Throwable {
        Assert.assertEquals( strArg1,loginPage.getErrorMessage());
        driver.close();
    }
}
