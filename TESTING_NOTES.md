# Testing Notes – E-Commerce Checkout Automation

## 1. Project Overview

This project focuses on automating the checkout process of the Tricentis Demo Web Shop using Selenium WebDriver, Java, TestNG, and Maven.

**Application URL:** https://demowebshop.tricentis.com/

## 2. Testing Environment

- Operating System: Windows 11
- IDE: Eclipse
- Programming Language: Java
- Automation Tool: Selenium WebDriver
- Testing Framework: TestNG
- Build Tool: Maven
- Browser: Google Chrome

## 3. Functionalities Tested

- Website launch verification
- Product selection and addition to cart
- Shopping cart verification
- Terms of Service validation
- User login
- Billing address form
- Shipping address page
- Shipping method selection
- Payment method selection
- Payment information page
- Order confirmation
- Successful order message verification

## 4. Important Test Observations

1. The website successfully opened in Chrome.
2. Products could be added to the shopping cart.
3. The cart displayed the selected product.
4. Checkout without accepting the Terms of Service displayed a validation message.
5. Billing address details were entered and verified.
6. Shipping and payment steps were completed successfully.
7. The application displayed the successful order confirmation message.

## 5. Automation Challenges

The following challenges were encountered during automation development:

- Handling prefilled billing address fields.
- Identifying the correct Shipping Continue button.
- Handling stale web elements after page transitions.
- Managing page transitions using explicit waits.

These challenges were resolved by updating the Selenium script and locators.

## 6. Execution Result

Latest individual checkout test execution:

- Tests Run: 1
- Passed: 1
- Failures: 0
- Errors: 0
- Skipped: 0
- Build Status: SUCCESS

## 7. Best Practices Followed

- Used explicit waits for page elements.
- Used meaningful test method names.
- Used assertions to verify expected results.
- Used environment variables for login credentials.
- Avoided storing passwords in source code.
- Captured execution evidence.

## 8. Conclusion

The project provided practical experience in automating an e-commerce checkout workflow using Selenium WebDriver and Java.

The individual checkout test successfully verified the major checkout steps and order confirmation process.