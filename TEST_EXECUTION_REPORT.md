# Test Execution Report – E-Commerce Checkout Automation

## 1. Project Information

- **Project Name:** E-Commerce Checkout Automation
- **Application:** Tricentis Demo Web Shop
- **Application URL:** https://demowebshop.tricentis.com/
- **Testing Type:** Functional Automation Testing
- **Automation Tool:** Selenium WebDriver
- **Programming Language:** Java
- **Testing Framework:** TestNG
- **Build Tool:** Maven
- **IDE:** Eclipse
- **Browser:** Google Chrome

## 2. Test Execution Summary

The checkout automation test was executed successfully using Maven.

| Description | Result |
|---|---|
| Test Methods in Project | 5 |
| Latest Checkout Test Run | 1 |
| Tests Passed in Latest Run | 1 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Build Status | SUCCESS |

**Execution command:**

```bash
mvn -Dtest=CheckoutTest#proceedToBillingAddressTest test
```

## 3. Execution Details

The checkout automation successfully performed the following steps:

1. Opened the Demo Web Shop website.
2. Logged in using configured test credentials.
3. Navigated to the Books category.
4. Added a product to the shopping cart.
5. Verified the shopping cart.
6. Accepted the Terms of Service.
7. Selected and completed the billing address form.
8. Verified the shipping address page.
9. Selected Ground shipping.
10. Selected Cash on Delivery.
11. Verified the payment information page.
12. Navigated to the Confirm Order page.
13. Confirmed the order.
14. Verified the successful order confirmation message.

## 4. Expected and Actual Results

**Expected Result:**

The checkout process should complete successfully, and the application should display an order confirmation message.

**Actual Result:**

The application displayed:

"Your order has been successfully processed!"

**Status:** PASS

## 5. Issues Encountered and Resolutions

| Issue | Resolution |
|---|---|
| Billing fields contained prefilled values, causing duplicated text. | Added clear() before entering new values. |
| Shipping Continue locator matched a hidden billing button. | Used a specific CSS selector scoped to the shipping section. |
| Stale element exception occurred after successful order placement. | Removed an unnecessary assertion referencing the old billing page element. |

## 6. Execution Evidence

The successful Maven console execution screenshot is stored in:

`Screenshots/Checkout_Test_Execution_Success.png`

## 7. Conclusion

The individual checkout automation test executed successfully with zero failures and zero errors.

The complete checkout flow, including billing, shipping, payment, order confirmation, and success message verification, worked as expected.

**Final Result: BUILD SUCCESS**