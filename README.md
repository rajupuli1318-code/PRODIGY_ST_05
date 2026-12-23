# E-Commerce Checkout Automation

## Project Overview
This project automates the checkout process of an e-commerce website using Selenium WebDriver, Java, TestNG, and Maven.

The automation verifies product selection, cart functionality, checkout form validation, page transitions, payment selection, and successful order placement.

## Website Under Test
https://demowebshop.tricentis.com/

## Tools and Technologies
- Java
- Selenium WebDriver
- TestNG
- Maven
- Eclipse IDE
- Google Chrome

## Project Test Coverage
The project includes the following automated test scenarios:

1. Verify that the Demo Web Shop website opens successfully.
2. Verify that a product can be added to the shopping cart.
3. Verify that the selected product appears in the shopping cart.
4. Verify Terms of Service validation when checkout is attempted without accepting the terms.
5. Automate the complete checkout process and verify successful order placement.

## Checkout Automation Flow
1. Open the Demo Web Shop website.
2. Log in using configured test credentials.
3. Navigate to the Books category.
4. Add a product to the shopping cart.
5. Open the shopping cart.
6. Accept the Terms of Service.
7. Proceed to checkout.
8. Enter and verify billing address details.
9. Verify the shipping address page.
10. Select the Ground shipping method.
11. Select Cash on Delivery as the payment method.
12. Verify the payment information page.
13. Review and confirm the order.
14. Verify the successful order message.

## Test Execution
The tests are implemented in:

`src/test/java/com/prodigy/tests/CheckoutTest.java`

To execute the complete test class using Maven:

```bash
mvn test
```

To execute only the complete checkout test:

```bash
mvn -Dtest=CheckoutTest#proceedToBillingAddressTest test
```

## Test Credentials
The login test uses environment variables:

- `DEMOWEBSHOP_EMAIL`
- `DEMOWEBSHOP_PASSWORD`

Configure these variables locally before running the checkout test. Do not upload actual credentials to GitHub.

## Execution Result
The individual checkout automation test completed successfully.

- Tests Run: 1
- Failures: 0
- Errors: 0
- Skipped: 0
- Build Status: SUCCESS

The automation verified the message:

**Your order has been successfully processed!**

## Screenshot
The successful Maven execution screenshot is saved in the project's `Screenshots` folder.

## Conclusion
The project demonstrates automated e-commerce checkout testing using Selenium WebDriver and Java. It verifies important checkout steps, form validation, page transitions, and successful order processing.