
package com.prodigy.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.annotations.BeforeMethod;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.Select;


public class CheckoutTest {

    WebDriver driver;
    WebDriverWait wait;
    
    public void pause() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    public void loginToDemoWebShop() {

        // Read credentials from environment variables
        String email = System.getenv("DEMOWEBSHOP_EMAIL");
        String password = System.getenv("DEMOWEBSHOP_PASSWORD");

        // Verify credentials are available
        Assert.assertNotNull(email, "Email environment variable is missing");
        Assert.assertNotNull(password, "Password environment variable is missing");

        // Open Login page
        driver.findElement(By.linkText("Log in")).click();
        pause();

        // Enter Email
        driver.findElement(By.id("Email")).sendKeys(email);

        // Enter Password
        driver.findElement(By.id("Password")).sendKeys(password);

        // Click Login button
        driver.findElement(
            By.cssSelector("input.login-button")).click();

        // Verify successful login
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.linkText("Log out")));

        System.out.println("User logged in successfully");
        pause();
    }

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.get("https://demowebshop.tricentis.com/");

        System.out.println("Demo Web Shop opened successfully");
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
    

@Test
public void openWebsiteTest() {

    String actualTitle = driver.getTitle();

    System.out.println("Website Title: " + actualTitle);

    Assert.assertTrue(
        actualTitle.contains("Demo Web Shop"),
        "Website title verification failed");

    System.out.println("Website opened and verified successfully");
}


@Test
public void addProductToCartTest() {

    // Open Books category
    driver.findElement(By.linkText("Books")).click();
    pause();

    // Wait for product listing
    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".product-item")));

    // Select the first product
    WebElement product = driver.findElement(By.cssSelector(".product-item"));

    String productName = product.findElement(By.cssSelector(".product-title a")).getText();

    // Click Add to cart
    product.findElement(By.cssSelector("input[value='Add to cart']")).click();
    pause();

    // Verify success notification
    WebElement notification = wait.until(
        ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".bar-notification")));

    Assert.assertTrue(
        notification.getText().contains("The product has been added"),"Product was not added successfully");
    pause();

    System.out.println("Selected Product: " + productName);
    System.out.println("Product added to cart successfully");
}

@Test
public void shoppingCartTest() {

    // Open Books category
    driver.findElement(By.linkText("Books")).click();
    pause();

    // Wait for product listing
    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".product-item")));

    // Select the first product
    WebElement product = driver.findElement(By.cssSelector(".product-item"));

    String productName = product.findElement(By.cssSelector(".product-title a")).getText();

    // Add product to cart
    product.findElement(By.cssSelector("input[value='Add to cart']")).click();

    pause();

    // Open Shopping Cart
    driver.findElement(By.linkText("Shopping cart")).click();
    pause();

    // Wait for Shopping Cart
    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cart")));

    // Verify product name
    WebElement cartProduct = driver.findElement(By.cssSelector(".cart .product-name"));

    String actualProductName = cartProduct.getText();

    Assert.assertTrue(
        actualProductName.contains(productName),"Selected product is not displayed in the shopping cart");

    System.out.println("Cart Product: " + actualProductName);
    System.out.println("Shopping cart product verification successful");

    pause();
}

@Test
public void termsOfServiceValidationTest() {

    // Open Books category
    driver.findElement(By.linkText("Books")).click();
    pause();

    // Wait for products
    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".product-item")));

    // Select first product
    WebElement product = driver.findElement(By.cssSelector(".product-item"));

    // Add product to cart
    product.findElement(By.cssSelector("input[value='Add to cart']")).click();

    pause();

    // Open Shopping Cart
    driver.findElement(By.linkText("Shopping cart")).click();
    pause();

    // Wait for cart page
    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cart")));

    // Click Checkout without accepting terms
    driver.findElement(By.id("checkout")).click();

 // Wait for HTML validation popup
    WebElement warningBox = wait.until(
        ExpectedConditions.visibilityOfElementLocated(By.id("terms-of-service-warning-box")));

    // Get popup message
    String popupMessage = warningBox.getText();

    // Verify validation message
    Assert.assertEquals(
        popupMessage,
        "Please accept the terms of service before the next step.",
        "Terms of service validation message is incorrect");

    System.out.println("Validation Message: " + popupMessage);
    System.out.println("Terms of service validation verified successfully");

    // Close popup
    driver.findElement(
        By.cssSelector(".ui-dialog-titlebar-close")).click();

    pause();

}

@Test
public void proceedToBillingAddressTest() {
	loginToDemoWebShop();

    // Open Books category
    driver.findElement(By.linkText("Books")).click();
    pause();

    // Wait for products
    wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.cssSelector(".product-item")));

    // Select first product
    WebElement product = driver.findElement(
        By.cssSelector(".product-item"));

    // Add product to cart
    product.findElement(
        By.cssSelector("input[value='Add to cart']")).click();

    pause();

    // Open Shopping Cart
    driver.findElement(By.linkText("Shopping cart")).click();
    pause();

    // Accept Terms of Service
    driver.findElement(By.id("termsofservice")).click();

    // Click Checkout
    driver.findElement(By.id("checkout")).click();
    pause();

    // Verify Billing Address page
    WebElement billingAddress = wait.until(
        ExpectedConditions.visibilityOfElementLocated(
            By.id("billing-address-select")));
    
 // Select New Address
    Select billingAddressDropdown = new Select(
        driver.findElement(By.id("billing-address-select")));

    billingAddressDropdown.selectByValue("");

    pause();

    System.out.println("New Address form selected successfully");
    
 // Fill First Name
    WebElement firstName = driver.findElement(By.id("BillingNewAddress_FirstName"));

    	firstName.clear();
    	firstName.sendKeys("Test");

    // Fill Last Name
    	WebElement lastName = driver.findElement(By.id("BillingNewAddress_LastName"));

    		lastName.clear();
    		lastName.sendKeys("User");

    // Fill Email
    		WebElement email = driver.findElement(
    			    By.id("BillingNewAddress_Email"));

    			email.clear();
    			email.sendKeys("testuser@example.com");

    pause();

    System.out.println("First Name, Last Name and Email entered successfully");
    
 // Select Country - India
    Select country = new Select(
        driver.findElement(By.id("BillingNewAddress_CountryId")));
    country.selectByValue("41");

    // Select State - Other (Non US)
    Select state = new Select(
        driver.findElement(By.id("BillingNewAddress_StateProvinceId")));
    state.selectByValue("0");

    // Enter City
    WebElement city = driver.findElement(
    	    By.id("BillingNewAddress_City"));

    	city.clear();
    	city.sendKeys("Pune");

    pause();

    System.out.println("Country, State and City entered successfully");

 // Enter Address 1
    WebElement address1 = driver.findElement(
    	    By.id("BillingNewAddress_Address1"));

    	address1.clear();
    	address1.sendKeys("123 Test Street");

    // Enter Address 2
    	WebElement address2 = driver.findElement(
    		    By.id("BillingNewAddress_Address2"));

    		address2.clear();
    		address2.sendKeys("Apartment 101");

    // Enter ZIP / Postal Code
    		WebElement zipCode = driver.findElement(
    			    By.id("BillingNewAddress_ZipPostalCode"));

    			zipCode.clear();
    			zipCode.sendKeys("411001");

    // Enter Phone Number
    			WebElement phone = driver.findElement(
    				    By.id("BillingNewAddress_PhoneNumber"));

    				phone.clear();
    				phone.sendKeys("9876543210");

    pause();

    System.out.println("Address and contact details entered successfully");
    
 // Verify billing details
    Assert.assertEquals(
        driver.findElement(By.id("BillingNewAddress_FirstName")).getAttribute("value"),"Test");

    Assert.assertEquals(
        driver.findElement(By.id("BillingNewAddress_LastName")).getAttribute("value"),"User");

    Assert.assertEquals(
        driver.findElement(By.id("BillingNewAddress_City")).getAttribute("value"),"Pune");

    Assert.assertEquals(
        driver.findElement(By.id("BillingNewAddress_ZipPostalCode")).getAttribute("value"),"411001");

    System.out.println("Billing address details verified successfully");
    
 // Click Billing Address Continue button
    driver.findElement(By.cssSelector("input.new-address-next-step-button")).click();

    pause();

    System.out.println("Billing Address Continue button clicked successfully");
    
 // Verify Shipping Address page
    WebElement shippingAddress = wait.until(
        ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Shipping address']")));

    Assert.assertTrue(
        shippingAddress.isDisplayed(),
        "Shipping Address page was not displayed");

    System.out.println("Shipping Address page displayed successfully");
    
 // Click Shipping Address Continue button
    WebElement shippingContinue = wait.until(
    	    ExpectedConditions.elementToBeClickable(By.cssSelector("#shipping-buttons-container input.new-address-next-step-button")));

    	shippingContinue.click();

    pause();

    System.out.println("Shipping Address Continue button clicked successfully");
    
 // Verify Shipping Method page
    WebElement shippingMethod = wait.until(
        ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Shipping method']")));

    Assert.assertTrue(
        shippingMethod.isDisplayed(),
        "Shipping Method page was not displayed");

    System.out.println("Shipping Method page displayed successfully");
    
 // Select Ground Shipping
    WebElement groundShipping = driver.findElement(By.id("shippingoption_0"));

    if (!groundShipping.isSelected()) {
        groundShipping.click();
    }

    Assert.assertTrue(
        groundShipping.isSelected(),
        "Ground Shipping option was not selected");

    System.out.println("Ground Shipping selected successfully");
    
 // Click Shipping Method Continue button
    driver.findElement(By.cssSelector("input.shipping-method-next-step-button")).click();

    pause();

    System.out.println("Shipping Method Continue button clicked successfully");
    
 // Verify Payment Method page
    WebElement paymentMethod = wait.until(
        ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Payment method']")));

    Assert.assertTrue(
        paymentMethod.isDisplayed(),
        "Payment Method page was not displayed");

    System.out.println("Payment Method page displayed successfully");
    
 // Select Cash on Delivery
    WebElement cashOnDelivery = driver.findElement(By.id("paymentmethod_0"));

    if (!cashOnDelivery.isSelected()) {
        cashOnDelivery.click();
    }

    Assert.assertTrue(
        cashOnDelivery.isSelected(),
        "Cash on Delivery option was not selected");

    System.out.println("Cash on Delivery selected successfully");
    
 // Click Payment Method Continue button
    driver.findElement(By.cssSelector("input.payment-method-next-step-button")).click();

    pause();

    System.out.println("Payment Method Continue button clicked successfully");
    
 // Verify Payment Information page
    WebElement paymentInformation = wait.until(
        ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Payment information']")));

    Assert.assertTrue(
        paymentInformation.isDisplayed(),
        "Payment Information page was not displayed");

    System.out.println("Payment Information page displayed successfully");
    
 // Click Payment Information Continue button
    driver.findElement(By.cssSelector("input.payment-info-next-step-button")).click();

    pause();

    System.out.println("Payment Information Continue button clicked successfully");
    
 // Verify Confirm Order page
    WebElement confirmOrder = wait.until(
        ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Confirm order']")));

    Assert.assertTrue(
        confirmOrder.isDisplayed(),
        "Confirm Order page was not displayed");

    System.out.println("Confirm Order page displayed successfully");
    
 // Click Confirm Order button
    driver.findElement(By.cssSelector("input.confirm-order-next-step-button")).click();

    pause();

    System.out.println("Confirm Order button clicked successfully");
    
 // Verify successful order placement
    WebElement orderSuccessMessage = wait.until(
        ExpectedConditions.visibilityOfElementLocated(By.xpath("//strong[contains(text(),'Your order has been successfully processed!')]")));

    Assert.assertTrue(
        orderSuccessMessage.isDisplayed(),
        "Order success message was not displayed");

    System.out.println("SUCCESS: Your order has been successfully processed!");
    System.out.println("E-Commerce Checkout completed successfully");
    
    
    
}


}
