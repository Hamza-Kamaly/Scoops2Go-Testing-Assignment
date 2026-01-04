# Test Case Design Specification
**Scoops2Go Ice Cream Delivery System**

**Student Name:** Hamza Kamaly  
**Student ID:** 23679613  
**Module:** Software Testing & Quality Assurance (6G6Z0035)  
**Assessment:** 2CWK70

---

## 1. Introduction

This document specifies the test cases designed for the Scoops2Go ice cream delivery system. The test cases are derived from the Requirements Specification using systematic test design techniques including **Equivalence Class Partitioning (ECP)** and **Boundary Value Analysis (BVA)**.

### 1.1 Scope
The test cases focus on the following key features:
- **Treat Creation & Validation** (Cone, Flavour, Topping constraints)
- **Basket Management** (Adding treats, basket limits)
- **Pricing Calculation** (Item costs, delivery fees, seasonal surcharge)
- **Promotion Codes** (5 different discount codes with various triggers)
- **Delivery Duration Calculation**

---

## 2. Test Design Techniques Applied

### 2.1 Equivalence Class Partitioning (ECP)
Inputs are grouped into equivalence classes where all members should behave similarly:
- **Valid classes**: Inputs that should be accepted
- **Invalid classes**: Inputs that should be rejected

### 2.2 Boundary Value Analysis (BVA)
Testing at the boundaries of equivalence classes:
- **Just below boundary** (invalid)
- **At boundary** (valid/invalid depending on rule)
- **Just above boundary** (valid/invalid depending on rule)

---

## 3. Test Cases

### 3.1 Treat Creation - Cone Validation

| Test Case ID | TC_TREAT_CONE_001 |
|--------------|-------------------|
| **Description** | Verify that a treat can be created with exactly 1 cone |
| **Pre-conditions** | User is on the treat creation page |
| **Test Data** | Cone: Standard (£1.00) |
| **Test Steps** | 1. Select 1 cone (Standard)<br>2. Add to treat |
| **Expected Result** | Treat accepts the cone successfully |
| **Design Technique** | ECP - Valid class (exactly 1 cone) |

| Test Case ID | TC_TREAT_CONE_002 |
|--------------|-------------------|
| **Description** | Verify that a treat cannot be created with 0 cones |
| **Pre-conditions** | User is on the treat creation page |
| **Test Data** | Cone: None |
| **Test Steps** | 1. Attempt to create treat without selecting a cone<br>2. Try to add to basket |
| **Expected Result** | System displays error: "A treat must have exactly 1 cone" |
| **Design Technique** | ECP - Invalid class (0 cones) |

| Test Case ID | TC_TREAT_CONE_003 |
|--------------|-------------------|
| **Description** | Verify that a treat cannot have more than 1 cone |
| **Pre-conditions** | User is on the treat creation page |
| **Test Data** | Cones: Standard + Waffle |
| **Test Steps** | 1. Select Standard cone<br>2. Attempt to add Waffle cone<br>3. Try to add to basket |
| **Expected Result** | System prevents adding second cone OR displays error |
| **Design Technique** | ECP - Invalid class (>1 cone) |

---

### 3.2 Treat Creation - Flavour Validation

| Test Case ID | TC_TREAT_FLAVOUR_001 |
|--------------|-------------------|
| **Description** | Verify treat can be created with minimum flavours (1) |
| **Pre-conditions** | User has selected 1 cone |
| **Test Data** | Cone: Standard, Flavour: Chocolate (1 flavour) |
| **Test Steps** | 1. Select 1 cone<br>2. Select 1 flavour (Chocolate)<br>3. Add to basket |
| **Expected Result** | Treat is created successfully with 1 flavour |
| **Design Technique** | BVA - Lower boundary (min = 1) |

| Test Case ID | TC_TREAT_FLAVOUR_002 |
|--------------|-------------------|
| **Description** | Verify treat can be created with 2 flavours (within range) |
| **Pre-conditions** | User has selected 1 cone |
| **Test Data** | Cone: Standard, Flavours: Chocolate, Strawberry (2 flavours) |
| **Test Steps** | 1. Select 1 cone<br>2. Select 2 flavours<br>3. Add to basket |
| **Expected Result** | Treat is created successfully with 2 flavours |
| **Design Technique** | ECP - Valid class (1-3 flavours) |

| Test Case ID | TC_TREAT_FLAVOUR_003 |
|--------------|-------------------|
| **Description** | Verify treat can be created with maximum flavours (3) |
| **Pre-conditions** | User has selected 1 cone |
| **Test Data** | Cone: Standard, Flavours: Chocolate, Strawberry, Mint (3 flavours) |
| **Test Steps** | 1. Select 1 cone<br>2. Select 3 flavours<br>3. Add to basket |
| **Expected Result** | Treat is created successfully with 3 flavours |
| **Design Technique** | BVA - Upper boundary (max = 3) |

| Test Case ID | TC_TREAT_FLAVOUR_004 |
|--------------|-------------------|
| **Description** | Verify treat cannot be created with 0 flavours |
| **Pre-conditions** | User has selected 1 cone |
| **Test Data** | Cone: Standard, Flavours: None (0 flavours) |
| **Test Steps** | 1. Select 1 cone<br>2. Do not select any flavours<br>3. Attempt to add to basket |
| **Expected Result** | System displays error: "A treat must have between 1 and 3 flavours" |
| **Design Technique** | BVA - Below lower boundary (0 < min) |

| Test Case ID | TC_TREAT_FLAVOUR_005 |
|--------------|-------------------|
| **Description** | Verify treat cannot be created with more than 3 flavours |
| **Pre-conditions** | User has selected 1 cone and 3 flavours |
| **Test Data** | Cone: Standard, Flavours: 4 flavours attempted |
| **Test Steps** | 1. Select 1 cone<br>2. Select 3 flavours<br>3. Attempt to add a 4th flavour |
| **Expected Result** | System prevents adding 4th flavour OR displays error |
| **Design Technique** | BVA - Above upper boundary (4 > max) |

---

### 3.3 Treat Creation - Topping Validation

| Test Case ID | TC_TREAT_TOPPING_001 |
|--------------|-------------------|
| **Description** | Verify treat can be created with 0 toppings (minimum) |
| **Pre-conditions** | User has selected 1 cone and 1-3 flavours |
| **Test Data** | Cone: Standard, Flavour: Chocolate, Toppings: None (0 toppings) |
| **Test Steps** | 1. Select cone and flavour<br>2. Do not select any toppings<br>3. Add to basket |
| **Expected Result** | Treat is created successfully with 0 toppings |
| **Design Technique** | BVA - Lower boundary (min = 0) |

| Test Case ID | TC_TREAT_TOPPING_002 |
|--------------|-------------------|
| **Description** | Verify treat can be created with 1 topping |
| **Pre-conditions** | User has selected 1 cone and 1-3 flavours |
| **Test Data** | Cone: Standard, Flavour: Chocolate, Toppings: Flake (1 topping) |
| **Test Steps** | 1. Select cone and flavour<br>2. Select 1 topping<br>3. Add to basket |
| **Expected Result** | Treat is created successfully with 1 topping |
| **Design Technique** | ECP - Valid class (0-5 toppings) |

| Test Case ID | TC_TREAT_TOPPING_003 |
|--------------|-------------------|
| **Description** | Verify treat can be created with maximum toppings (5) |
| **Pre-conditions** | User has selected 1 cone and 1-3 flavours |
| **Test Data** | Cone: Standard, Flavour: Chocolate, Toppings: 5 toppings |
| **Test Steps** | 1. Select cone and flavour<br>2. Select 5 toppings<br>3. Add to basket |
| **Expected Result** | Treat is created successfully with 5 toppings |
| **Design Technique** | BVA - Upper boundary (max = 5) |

| Test Case ID | TC_TREAT_TOPPING_004 |
|--------------|-------------------|
| **Description** | Verify treat cannot be created with more than 5 toppings |
| **Pre-conditions** | User has selected 1 cone, flavours, and 5 toppings |
| **Test Data** | Cone: Standard, Flavour: Chocolate, Toppings: 6 toppings attempted |
| **Test Steps** | 1. Select cone and flavour<br>2. Select 5 toppings<br>3. Attempt to add a 6th topping |
| **Expected Result** | System prevents adding 6th topping OR displays error |
| **Design Technique** | BVA - Above upper boundary (6 > max) |

---

### 3.4 Basket Management

| Test Case ID | TC_BASKET_001 |
|--------------|-------------------|
| **Description** | Verify basket can hold 1 treat (minimum) |
| **Pre-conditions** | Empty basket |
| **Test Data** | 1 valid treat |
| **Test Steps** | 1. Create a valid treat<br>2. Add to basket<br>3. View basket |
| **Expected Result** | Basket contains 1 treat |
| **Design Technique** | BVA - Minimum valid value |

| Test Case ID | TC_BASKET_002 |
|--------------|-------------------|
| **Description** | Verify basket can hold 9 treats (below maximum) |
| **Pre-conditions** | Empty basket |
| **Test Data** | 9 valid treats |
| **Test Steps** | 1. Add 9 treats to basket<br>2. View basket |
| **Expected Result** | Basket contains 9 treats |
| **Design Technique** | BVA - Just below upper boundary |

| Test Case ID | TC_BASKET_003 |
|--------------|-------------------|
| **Description** | Verify basket can hold exactly 10 treats (maximum) |
| **Pre-conditions** | Empty basket |
| **Test Data** | 10 valid treats |
| **Test Steps** | 1. Add 10 treats to basket<br>2. View basket |
| **Expected Result** | Basket contains 10 treats successfully |
| **Design Technique** | BVA - Upper boundary (max = 10) |

| Test Case ID | TC_BASKET_004 |
|--------------|-------------------|
| **Description** | Verify basket cannot hold more than 10 treats |
| **Pre-conditions** | Basket contains 10 treats |
| **Test Data** | 11th treat |
| **Test Steps** | 1. Add 10 treats to basket<br>2. Attempt to add 11th treat |
| **Expected Result** | System displays error: "Maximum 10 treats allowed per basket" |
| **Design Technique** | BVA - Above upper boundary (11 > max) |

---

### 3.5 Pricing Calculation - Basic Pricing

| Test Case ID | TC_PRICE_001 |
|--------------|-------------------|
| **Description** | Verify correct price calculation for minimum treat |
| **Pre-conditions** | Empty basket |
| **Test Data** | Cone: Standard (£1.00), Flavour: Chocolate (£2.00) |
| **Test Steps** | 1. Create treat with Standard cone and 1 Chocolate flavour<br>2. Add to basket<br>3. Check total |
| **Expected Result** | Treat price = £3.00 |
| **Design Technique** | ECP - Valid pricing calculation |

| Test Case ID | TC_PRICE_002 |
|--------------|-------------------|
| **Description** | Verify correct price calculation for maximum treat |
| **Pre-conditions** | Empty basket |
| **Test Data** | Cone: Choco (£2.20), Flavours: 3x Mint (£2.50 each), Toppings: 5x Flake (£1.00 each) |
| **Test Steps** | 1. Create treat with all maximum items<br>2. Add to basket<br>3. Check total |
| **Expected Result** | Treat price = £2.20 + (3 × £2.50) + (5 × £1.00) = £14.70 |
| **Design Technique** | BVA - Maximum configuration |

| Test Case ID | TC_PRICE_003 |
|--------------|-------------------|
| **Description** | Verify correct price for mixed toppings |
| **Pre-conditions** | Empty basket |
| **Test Data** | Cone: Waffle (£2.00), Flavour: Strawberry (£2.00), Toppings: Flake (£1.00) + Strawberry Sauce (£0.50) |
| **Test Steps** | 1. Create treat with specified items<br>2. Add to basket<br>3. Check total |
| **Expected Result** | Treat price = £2.00 + £2.00 + £1.00 + £0.50 = £5.50 |
| **Design Technique** | ECP - Valid mixed pricing |

---

### 3.6 Delivery Fees - Standard Delivery

| Test Case ID | TC_DELIVERY_001 |
|--------------|-------------------|
| **Description** | Verify standard delivery fee is applied |
| **Pre-conditions** | Basket with 1 treat, order date outside seasonal period |
| **Test Data** | 1 treat (£3.00), Order date: January 15 |
| **Test Steps** | 1. Add treat to basket<br>2. Proceed to checkout<br>3. Check delivery fee |
| **Expected Result** | Delivery fee = £2.50, Total = £3.00 + £2.50 = £5.50 |
| **Design Technique** | ECP - Standard delivery (non-seasonal) |

---

### 3.7 Delivery Fees - Seasonal Surcharge

| Test Case ID | TC_DELIVERY_002 |
|--------------|-------------------|
| **Description** | Verify seasonal surcharge on June 1 (start boundary) |
| **Pre-conditions** | Basket with 1 treat |
| **Test Data** | 1 treat (£3.00), Order date: June 1 |
| **Test Steps** | 1. Add treat to basket<br>2. Set order date to June 1<br>3. Proceed to checkout<br>4. Check delivery fee |
| **Expected Result** | Delivery fee = £2.50 + £3.00 = £5.50, Total = £3.00 + £5.50 = £8.50 |
| **Design Technique** | BVA - Lower boundary of seasonal period |

| Test Case ID | TC_DELIVERY_003 |
|--------------|-------------------|
| **Description** | Verify seasonal surcharge on September 7 (end boundary) |
| **Pre-conditions** | Basket with 1 treat |
| **Test Data** | 1 treat (£3.00), Order date: September 7 |
| **Test Steps** | 1. Add treat to basket<br>2. Set order date to September 7<br>3. Proceed to checkout<br>4. Check delivery fee |
| **Expected Result** | Delivery fee = £2.50 + £3.00 = £5.50, Total = £3.00 + £5.50 = £8.50 |
| **Design Technique** | BVA - Upper boundary of seasonal period |

| Test Case ID | TC_DELIVERY_004 |
|--------------|-------------------|
| **Description** | Verify no seasonal surcharge on May 31 (before season) |
| **Pre-conditions** | Basket with 1 treat |
| **Test Data** | 1 treat (£3.00), Order date: May 31 |
| **Test Steps** | 1. Add treat to basket<br>2. Set order date to May 31<br>3. Proceed to checkout<br>4. Check delivery fee |
| **Expected Result** | Delivery fee = £2.50 (no surcharge), Total = £3.00 + £2.50 = £5.50 |
| **Design Technique** | BVA - Just before seasonal period |

| Test Case ID | TC_DELIVERY_005 |
|--------------|-------------------|
| **Description** | Verify no seasonal surcharge on September 8 (after season) |
| **Pre-conditions** | Basket with 1 treat |
| **Test Data** | 1 treat (£3.00), Order date: September 8 |
| **Test Steps** | 1. Add treat to basket<br>2. Set order date to September 8<br>3. Proceed to checkout<br>4. Check delivery fee |
| **Expected Result** | Delivery fee = £2.50 (no surcharge), Total = £3.00 + £2.50 = £5.50 |
| **Design Technique** | BVA - Just after seasonal period |

| Test Case ID | TC_DELIVERY_006 |
|--------------|-------------------|
| **Description** | Verify seasonal surcharge during mid-season (July 15) |
| **Pre-conditions** | Basket with 1 treat |
| **Test Data** | 1 treat (£3.00), Order date: July 15 |
| **Test Steps** | 1. Add treat to basket<br>2. Set order date to July 15<br>3. Proceed to checkout<br>4. Check delivery fee |
| **Expected Result** | Delivery fee = £2.50 + £3.00 = £5.50, Total = £3.00 + £5.50 = £8.50 |
| **Design Technique** | ECP - Valid seasonal period |

---

### 3.8 Promotion Code - LuckyForSome (13% discount if total ≥ £13.00)

| Test Case ID | TC_PROMO_LUCKY_001 |
|--------------|-------------------|
| **Description** | Verify LuckyForSome applies at exact threshold (£13.00) |
| **Pre-conditions** | Basket total = £13.00 (before delivery) |
| **Test Data** | Treats totaling £13.00, Promo code: "LuckyForSome" |
| **Test Steps** | 1. Add treats totaling £13.00<br>2. Enter promo code "LuckyForSome"<br>3. Apply code<br>4. Check discount |
| **Expected Result** | Discount = 13% of £13.00 = £1.69, New subtotal = £11.31 |
| **Design Technique** | BVA - At threshold boundary |

| Test Case ID | TC_PROMO_LUCKY_002 |
|--------------|-------------------|
| **Description** | Verify LuckyForSome does not apply below threshold (£12.99) |
| **Pre-conditions** | Basket total = £12.99 (before delivery) |
| **Test Data** | Treats totaling £12.99, Promo code: "LuckyForSome" |
| **Test Steps** | 1. Add treats totaling £12.99<br>2. Enter promo code "LuckyForSome"<br>3. Apply code |
| **Expected Result** | Error: "Promotion not applicable - minimum £13.00 required" |
| **Design Technique** | BVA - Just below threshold |

| Test Case ID | TC_PROMO_LUCKY_003 |
|--------------|-------------------|
| **Description** | Verify LuckyForSome applies above threshold (£13.01) |
| **Pre-conditions** | Basket total = £13.01 (before delivery) |
| **Test Data** | Treats totaling £13.01, Promo code: "LuckyForSome" |
| **Test Steps** | 1. Add treats totaling £13.01<br>2. Enter promo code "LuckyForSome"<br>3. Apply code<br>4. Check discount |
| **Expected Result** | Discount = 13% of £13.01 = £1.69, New subtotal = £11.32 |
| **Design Technique** | BVA - Just above threshold |

---

### 3.9 Promotion Code - MegaMelt100 (£20 discount if total > £100.00)

| Test Case ID | TC_PROMO_MEGA_001 |
|--------------|-------------------|
| **Description** | Verify MegaMelt100 does not apply at £100.00 (not strictly greater) |
| **Pre-conditions** | Basket total = £100.00 (before delivery) |
| **Test Data** | Treats totaling £100.00, Promo code: "MegaMelt100" |
| **Test Steps** | 1. Add treats totaling £100.00<br>2. Enter promo code "MegaMelt100"<br>3. Apply code |
| **Expected Result** | Error: "Promotion not applicable - total must exceed £100.00" |
| **Design Technique** | BVA - At boundary (exclusive) |

| Test Case ID | TC_PROMO_MEGA_002 |
|--------------|-------------------|
| **Description** | Verify MegaMelt100 applies at £100.01 (just above threshold) |
| **Pre-conditions** | Basket total = £100.01 (before delivery) |
| **Test Data** | Treats totaling £100.01, Promo code: "MegaMelt100" |
| **Test Steps** | 1. Add treats totaling £100.01<br>2. Enter promo code "MegaMelt100"<br>3. Apply code<br>4. Check discount |
| **Expected Result** | Discount = £20.00, New subtotal = £80.01 |
| **Design Technique** | BVA - Just above threshold |

| Test Case ID | TC_PROMO_MEGA_003 |
|--------------|-------------------|
| **Description** | Verify MegaMelt100 applies well above threshold (£150.00) |
| **Pre-conditions** | Basket total = £150.00 (before delivery) |
| **Test Data** | Treats totaling £150.00, Promo code: "MegaMelt100" |
| **Test Steps** | 1. Add treats totaling £150.00<br>2. Enter promo code "MegaMelt100"<br>3. Apply code<br>4. Check discount |
| **Expected Result** | Discount = £20.00, New subtotal = £130.00 |
| **Design Technique** | ECP - Valid above threshold |

---

### 3.10 Promotion Code - Frozen40 (40% discount if ≥4 treats AND total ≥ £40.00)

| Test Case ID | TC_PROMO_FROZEN_001 |
|--------------|-------------------|
| **Description** | Verify Frozen40 applies with exactly 4 treats and £40.00 |
| **Pre-conditions** | Basket has 4 treats totaling £40.00 |
| **Test Data** | 4 treats (£10 each), Promo code: "Frozen40" |
| **Test Steps** | 1. Add 4 treats totaling £40.00<br>2. Enter promo code "Frozen40"<br>3. Apply code<br>4. Check discount |
| **Expected Result** | Discount = 40% of £40.00 = £16.00, New subtotal = £24.00 |
| **Design Technique** | BVA - Both boundaries met |

| Test Case ID | TC_PROMO_FROZEN_002 |
|--------------|-------------------|
| **Description** | Verify Frozen40 does not apply with 3 treats (below treat count) |
| **Pre-conditions** | Basket has 3 treats totaling £40.00 |
| **Test Data** | 3 treats totaling £40.00, Promo code: "Frozen40" |
| **Test Steps** | 1. Add 3 treats totaling £40.00<br>2. Enter promo code "Frozen40"<br>3. Apply code |
| **Expected Result** | Error: "Promotion requires at least 4 treats" |
| **Design Technique** | BVA - Below treat count boundary |

| Test Case ID | TC_PROMO_FROZEN_003 |
|--------------|-------------------|
| **Description** | Verify Frozen40 does not apply with 4 treats but £39.99 |
| **Pre-conditions** | Basket has 4 treats totaling £39.99 |
| **Test Data** | 4 treats totaling £39.99, Promo code: "Frozen40" |
| **Test Steps** | 1. Add 4 treats totaling £39.99<br>2. Enter promo code "Frozen40"<br>3. Apply code |
| **Expected Result** | Error: "Promotion requires minimum £40.00 total" |
| **Design Technique** | BVA - Below price boundary |

| Test Case ID | TC_PROMO_FROZEN_004 |
|--------------|-------------------|
| **Description** | Verify Frozen40 applies with 5 treats and £50.00 |
| **Pre-conditions** | Basket has 5 treats totaling £50.00 |
| **Test Data** | 5 treats (£10 each), Promo code: "Frozen40" |
| **Test Steps** | 1. Add 5 treats totaling £50.00<br>2. Enter promo code "Frozen40"<br>3. Apply code<br>4. Check discount |
| **Expected Result** | Discount = 40% of £50.00 = £20.00, New subtotal = £30.00 |
| **Design Technique** | ECP - Valid above both thresholds |

---

### 3.11 Promotion Code - TripleTreat3 (£3 discount if exactly 3 treats)

| Test Case ID | TC_PROMO_TRIPLE_001 |
|--------------|-------------------|
| **Description** | Verify TripleTreat3 applies with exactly 3 treats |
| **Pre-conditions** | Basket has exactly 3 treats |
| **Test Data** | 3 treats (any price), Promo code: "TripleTreat3" |
| **Test Steps** | 1. Add exactly 3 treats to basket<br>2. Enter promo code "TripleTreat3"<br>3. Apply code<br>4. Check discount |
| **Expected Result** | Discount = £3.00 |
| **Design Technique** | ECP - Exact match condition |

| Test Case ID | TC_PROMO_TRIPLE_002 |
|--------------|-------------------|
| **Description** | Verify TripleTreat3 does not apply with 2 treats |
| **Pre-conditions** | Basket has 2 treats |
| **Test Data** | 2 treats, Promo code: "TripleTreat3" |
| **Test Steps** | 1. Add 2 treats to basket<br>2. Enter promo code "TripleTreat3"<br>3. Apply code |
| **Expected Result** | Error: "Promotion requires exactly 3 treats" |
| **Design Technique** | BVA - Below exact count |

| Test Case ID | TC_PROMO_TRIPLE_003 |
|--------------|-------------------|
| **Description** | Verify TripleTreat3 does not apply with 4 treats |
| **Pre-conditions** | Basket has 4 treats |
| **Test Data** | 4 treats, Promo code: "TripleTreat3" |
| **Test Steps** | 1. Add 4 treats to basket<br>2. Enter promo code "TripleTreat3"<br>3. Apply code |
| **Expected Result** | Error: "Promotion requires exactly 3 treats" |
| **Design Technique** | BVA - Above exact count |

---

### 3.12 Promotion Code - ScoopThereItIs! (£1 discount on any order)

| Test Case ID | TC_PROMO_SCOOP_001 |
|--------------|-------------------|
| **Description** | Verify ScoopThereItIs! applies to any order |
| **Pre-conditions** | Basket has at least 1 treat |
| **Test Data** | 1 treat (£3.00), Promo code: "ScoopThereItIs!" |
| **Test Steps** | 1. Add 1 treat to basket<br>2. Enter promo code "ScoopThereItIs!"<br>3. Apply code<br>4. Check discount |
| **Expected Result** | Discount = £1.00, New subtotal = £2.00 |
| **Design Technique** | ECP - Universal promotion |

| Test Case ID | TC_PROMO_SCOOP_002 |
|--------------|-------------------|
| **Description** | Verify ScoopThereItIs! applies to large orders |
| **Pre-conditions** | Basket has 10 treats totaling £100.00 |
| **Test Data** | 10 treats (£100.00), Promo code: "ScoopThereItIs!" |
| **Test Steps** | 1. Add 10 treats totaling £100.00<br>2. Enter promo code "ScoopThereItIs!"<br>3. Apply code<br>4. Check discount |
| **Expected Result** | Discount = £1.00, New subtotal = £99.00 |
| **Design Technique** | ECP - Universal promotion on large order |

---

### 3.13 Delivery Duration Calculation

**Formula:** t = 20 + (2 × T) + (0.4 × P)  
Where: T = total treats, P = total items (cones + flavours + toppings)

| Test Case ID | TC_DURATION_001 |
|--------------|-------------------|
| **Description** | Verify delivery duration for minimum order (1 treat, 2 items) |
| **Pre-conditions** | Basket has 1 treat with 1 cone + 1 flavour |
| **Test Data** | T=1, P=2 (1 cone + 1 flavour) |
| **Test Steps** | 1. Add 1 treat (cone + flavour)<br>2. Proceed to checkout<br>3. Check delivery duration |
| **Expected Result** | t = 20 + (2×1) + (0.4×2) = 20 + 2 + 0.8 = 22.8 → **23 minutes** (rounded) |
| **Design Technique** | BVA - Minimum configuration |

| Test Case ID | TC_DURATION_002 |
|--------------|-------------------|
| **Description** | Verify delivery duration for medium order (3 treats, 15 items) |
| **Pre-conditions** | Basket has 3 treats with average items |
| **Test Data** | T=3, P=15 (3 cones + 6 flavours + 6 toppings) |
| **Test Steps** | 1. Add 3 treats with multiple items<br>2. Proceed to checkout<br>3. Check delivery duration |
| **Expected Result** | t = 20 + (2×3) + (0.4×15) = 20 + 6 + 6 = **32 minutes** |
| **Design Technique** | ECP - Medium order |

| Test Case ID | TC_DURATION_003 |
|--------------|-------------------|
| **Description** | Verify delivery duration for maximum order (10 treats, 90 items) |
| **Pre-conditions** | Basket has 10 treats with maximum items each |
| **Test Data** | T=10, P=90 (10 cones + 30 flavours + 50 toppings) |
| **Test Steps** | 1. Add 10 treats with max items each<br>2. Proceed to checkout<br>3. Check delivery duration |
| **Expected Result** | t = 20 + (2×10) + (0.4×90) = 20 + 20 + 36 = **76 minutes** |
| **Design Technique** | BVA - Maximum configuration |

| Test Case ID | TC_DURATION_004 |
|--------------|-------------------|
| **Description** | Verify rounding for delivery duration (test 0.5 boundary) |
| **Pre-conditions** | Basket configured to produce .5 result |
| **Test Data** | T=2, P=4 (2 cones + 2 flavours) |
| **Test Steps** | 1. Add treats to produce fractional result<br>2. Proceed to checkout<br>3. Check delivery duration |
| **Expected Result** | t = 20 + (2×2) + (0.4×4) = 20 + 4 + 1.6 = 25.6 → **26 minutes** (rounded up) |
| **Design Technique** | BVA - Rounding boundary |

---

## 4. Test Case Summary

| Feature Area | Total Test Cases | ECP Cases | BVA Cases |
|--------------|------------------|-----------|-----------|
| Treat Creation - Cone | 3 | 2 | 1 |
| Treat Creation - Flavour | 5 | 2 | 3 |
| Treat Creation - Topping | 4 | 2 | 2 |
| Basket Management | 4 | 1 | 3 |
| Pricing Calculation | 3 | 2 | 1 |
| Delivery Fees - Standard | 1 | 1 | 0 |
| Delivery Fees - Seasonal | 5 | 1 | 4 |
| Promotion - LuckyForSome | 3 | 0 | 3 |
| Promotion - MegaMelt100 | 3 | 1 | 2 |
| Promotion - Frozen40 | 4 | 1 | 3 |
| Promotion - TripleTreat3 | 3 | 1 | 2 |
| Promotion - ScoopThereItIs! | 2 | 2 | 0 |
| Delivery Duration | 4 | 1 | 3 |
| **TOTAL** | **44** | **17** | **27** |

---

## 5. Notes

### 5.1 Assumptions
- All monetary values are in GBP (£)
- Dates are in format: Month Day (e.g., June 1, September 7)
- Promotion codes are case-sensitive
- Only one promotion code can be applied per order
- Delivery duration is calculated before checkout confirmation

### 5.2 Out of Scope
- Payment processing (uses stub gateway)
- User authentication/login
- Order tracking after submission
- Database persistence testing

### 5.3 Test Environment Requirements
- Java 21
- Spring Boot 3.5.5
- H2 Database (in-memory)
- Maven build tool
- JUnit 5 for automated tests

---

**Document Version:** 1.0  
**Date:** January 4, 2026
