# Bug Report – E-Commerce Checkout Automation

## Project Information

- **Project Name:** E-Commerce Checkout Automation
- **Application:** Tricentis Demo Web Shop
- **Application URL:** https://demowebshop.tricentis.com/
- **Testing Type:** Functional Automation Testing

## Bug Summary

During automation development and execution, some technical issues were encountered in the test script. These issues were investigated and resolved.

| Issue ID | Issue Description | Resolution | Status |
|---|---|---|---|
| ISSUE_001 | Billing address fields contained prefilled values, resulting in duplicated text during automation. | Used clear() before entering new values. | Resolved |
| ISSUE_002 | The Shipping Continue locator matched a hidden Billing Continue button. | Updated the locator to target the shipping section specifically. | Resolved |
| ISSUE_003 | A StaleElementReferenceException occurred after successful order placement. | Removed an unnecessary assertion that referenced an outdated billing page element. | Resolved |

## Application Defects

No confirmed application defects were identified during the successful checkout execution.

## Conclusion

The technical issues encountered during automation development were resolved. The individual checkout test subsequently completed successfully, with zero failures and zero errors.

**Note:** The issues listed above were automation script issues, not confirmed defects in the application.