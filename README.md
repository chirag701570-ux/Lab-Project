# Day 2 Lab: Multi-File AI Context Management

## Setup
1. Clone this repository and open the folder in VS Code or IntelliJ IDEA.
2. Run `Main.java` to verify the starter code works.

## Lab Tasks (Use `@workspace` or `#file` in your IDE AI Chat)
1. **Stock Validation:** Update `CartService.java` so it checks `Product.getStock()`. Throw an `IllegalArgumentException` if requested quantity exceeds stock, and reduce product stock when added successfully.
2. **Discount Engine:** Create `DiscountService.java` that reads `User` and `CartService`. Apply a flat 15% discount if `user.isPrimeMember()` is true, or 10% if coupon code `"SAVE10"` is passed.
3. **Invoice Generator:** Create `InvoicePrinter.java` to print a clean itemized receipt showing item names, quantities, raw total, discount applied, and final payable amount.
