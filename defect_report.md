# Scoops2Go Defect Report

This document logs the defects identified during Phase 4 of the Software Testing and Quality Assurance coursework for the Scoops2Go system.

| ID | Title | Severity | Priority | Source |
|----|-------|----------|----------|--------|
| DEF-001 | Seasonal Surcharge Calculation excludes end date (Sept 7) | Major | High | Unit Test |
| DEF-002 | Basket Size Validation lower than requirements | Minor | Medium | Unit Test |
| DEF-003 | MegaMelt100 Promotion incorrectly applied at threshold | Major | Medium | Unit Test |
| DEF-004 | TripleTreat3 Promotion applied to 4+ treats | Major | High | Unit Test |
| DEF-005 | Frontend allows exceeding flavour limits (max 3) | Major | High | Manual Audit |
| DEF-006 | Frontend allows exceeding topping limits (max 5) | Major | High | Manual Audit |
| DEF-007 | Incorrect currency symbol displayed for Cones ($) | Minor | Low | Manual Audit |

---

## DEF-001: Seasonal Surcharge Calculation excludes end date (Sept 7)
- **Description**: The system fails to apply the £3.00 seasonal surcharge on the last day of the season (September 7th).
- **Steps to Reproduce**:
  1. Create an order with a delivery date of 2024-09-07.
  2. Calculate the delivery cost.
- **Expected Result**: Delivery cost should be £5.50 (£2.50 standard + £3.00 surcharge).
- **Actual Result**: Delivery cost was £2.50.
- **Environment**: Backend API (Java Spring Boot).

## DEF-002: Basket Size Validation lower than requirements
- **Description**: The system rejects baskets with exactly 10 treats, but the requirement states a maximum of 10 is allowed.
- **Steps to Reproduce**:
  1. Add 10 valid treats to the basket.
  2. Attempt to validate the basket size.
- **Expected Result**: Validation should return true (Success).
- **Actual Result**: Validation returned false (Failed).
- **Environment**: Backend API (`OrderService.java`).

## DEF-003: MegaMelt100 Promotion incorrectly applied at threshold
- **Description**: The MegaMelt100 promotion applies if the total is exactly £100.00, but requirements state it only applies if total is *greater than* £100.00.
- **Steps to Reproduce**:
  1. Create an order with a total cost of exactly £100.00.
  2. Apply the "MegaMelt100" promotion code.
- **Expected Result**: Promotion should not be applied.
- **Actual Result**: Promotion was applied, reducing total to £80.00.
- **Environment**: Backend API (`OrderService.java`).

## DEF-004: TripleTreat3 Promotion applied to 4+ treats
- **Description**: The TripleTreat3 promotion applies when there are 3 or more treats, but requirements state it is for "exactly 3 treats".
- **Steps to Reproduce**:
  1. Add 4 treats to the basket.
  2. Apply the "TripleTreat3" promotion code.
- **Expected Result**: Promotion should not be applied.
- **Actual Result**: Promotion was applied, reducing total by £3.00.
- **Environment**: Backend API (`OrderService.java`).

## DEF-005: Frontend allows exceeding flavour limits (max 3)
- **Description**: The Scoops Builder UI allows users to select more than 3 flavours, but the requirements limit treats to 1-3 flavours.
- **Steps to Reproduce**:
  1. Go to Scoops Builder.
  2. Select a cone.
  3. Select 4 or more flavours.
- **Expected Result**: "Add to Basket" should be disabled, and a validation message should appear.
- **Actual Result**: "Add to Basket" remains enabled, and the treat can be sent to the backend (where it will fail).
- **Environment**: Web Frontend (`ScoopsBuilderView.vue`).

## DEF-006: Frontend allows exceeding topping limits (max 5)
- **Description**: The Scoops Builder UI allows users to select more than 5 toppings, but the requirements limit treats to 0-5 toppings.
- **Steps to Reproduce**:
  1. Go to Scoops Builder.
  2. Select 6 or more toppings.
- **Expected Result**: "Add to Basket" should be disabled.
- **Actual Result**: "Add to Basket" remains enabled.
- **Environment**: Web Frontend (`ScoopsBuilderView.vue`).

## DEF-007: Incorrect currency symbol displayed for Cones ($)
- **Description**: The Scoops Builder UI displays a dollar sign ($) instead of a pound sign (£) in the Cone selection section.
- **Steps to Reproduce**:
  1. Go to Scoops Builder.
  2. Scroll to "Select Cone" section.
- **Expected Result**: Price shown as £1.00 (or similar).
- **Actual Result**: Price shown as $1.00.
- **Environment**: Web Frontend (`ScoopsBuilderView.vue` line 89).
