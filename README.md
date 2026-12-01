# DemoBlaze E-Commerce Website Automation Testing

## Project Overview

This project focuses on the automation testing of the **DemoBlaze E-Commerce Website** using Selenium WebDriver, Java, TestNG, and Maven.

The project follows the **Page Object Model (POM)** design pattern and includes automated testing of common features, home page, login, product listing, categories, navigation, and footer functionality.

## Technologies Used

- Java
- Selenium WebDriver
- TestNG
- Maven
- Apache POI
- Eclipse IDE
- Git & GitHub
- Page Object Model (POM)

## Website Under Test

**DemoBlaze E-Commerce Website**

https://www.demoblaze.com/

## Features Automated

### 1. Common Features
- Website logo
- Common website elements
- Basic page functionality

### 2. Home Page
- Home page loading
- Home page elements
- Navigation from the home page

### 3. Login
- Login functionality
- Login with test data
- Data-driven testing using Excel

### 4. Product Listing & Categories
- Product listing
- Product categories
- Product selection
- Product navigation

### 5. Navigation & Footer
- Navigation links
- Footer links
- Contact functionality
- Negative scenarios for required fields

## Automation Framework

The project uses the **Page Object Model (POM)** design pattern.

### Project Structure

```text
DemoBlazeAutomation
│
├── src/test/java
│   ├── pageObjects
│   │   ├── CommonFeaturesPage.java
│   │   ├── HomePage.java
│   │   ├── LoginPage.java
│   │   ├── NavigationFooterPage.java
│   │   └── ProductListingPage.java
│   │
│   ├── testcases
│   │   ├── CommonFeaturesTest.java
│   │   ├── FirstTest.java
│   │   ├── HomePageTest.java
│   │   ├── LoginDataDrivenTest.java
│   │   ├── NavigationFooterTest.java
│   │   └── ProductListingTest.java
│   │
│   └── utilities
│       ├── ExcelUtils.java
│       └── WaitUtils.java
│
├── src/test/resources
│   └── TestData.xlsx
│
├── pom.xml
└── .gitignore
```

## Data-Driven Testing

Excel-based test data is used for login testing.

The project uses **Apache POI** to read test data from:

`TestData.xlsx`

## Testing Tools

- **Selenium WebDriver** – Web browser automation
- **TestNG** – Test execution and test management
- **Maven** – Project and dependency management
- **Apache POI** – Excel data handling
- **Git** – Version control
- **GitHub** – Source code repository

## Test Execution

The automated test cases can be executed using **TestNG** or through **Maven**.

## Key Automation Concepts Used

- Selenium WebDriver
- WebDriver Locators
- XPath
- Page Object Model
- TestNG Annotations
- Assertions
- Explicit Waits
- Data-Driven Testing
- Apache POI
- Maven
- Git & GitHub

## Project Objective

The main objective of this project is to demonstrate practical knowledge of **manual and automation testing** by designing and executing automated test cases for an e-commerce website using Selenium WebDriver with Java.

## Author

**Abijith Raj P**

Software Testing & QA
