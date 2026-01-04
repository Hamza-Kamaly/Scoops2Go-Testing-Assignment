[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/gJfodf0G)
# Software Testing & Quality Assurance 2CWK70 - Scoops2Go

Welcome! This repository contains starter code for the Scoops2Go system. Your task in 2CWK70 is to create a test suite (including test case design specification + defect report) for this system. **Please see the 2CWK70 assessment brief for further details and instructions!** 

## Your details

Name: **Hamza Kamaly**
Student ID: **23679613**

## Summary of work

This repository contains comprehensive test coverage for the Scoops2Go ice cream delivery system.

### Test Case Design Specification
- **Location**: `Test_Case_Design_Specification.md` (root directory)
- **Content**: 44 detailed test cases covering all key features
- **Techniques**: Equivalence Class Partitioning (ECP) and Boundary Value Analysis (BVA)
- **Coverage**: Treat validation, basket management, pricing, delivery fees, seasonal surcharge, 5 promotion codes, and delivery duration

### Implemented Unit Tests
- **Location**: `api/src/test/java/Scoops2Go/scoops2goapi/`
- **Test Classes**:
  - `service/OrderServiceTest.java` - 26 unit tests for business logic
  - `controller/OrderControllerTest.java` - 2 integration tests for REST API
- **Framework**: JUnit 5 with Mockito
- **Features**: 28 automated tests in total, Parameterized tests (@CsvSource), AAA pattern, USE naming convention

### Defect Report
- **Location**: TBD (will be created after manual testing)

### CI/CD Pipeline
- **Location**: `.github/workflows/tests.yml`
- **Status**: Automated tests run on every push to main/master branch
- **Check**: See GitHub Actions tab for test results
