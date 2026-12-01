package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.WaitUtils;

public class CommonFeaturesPage {

    WebDriver driver;

    // ==============================
    // Common Features Locators
    // ==============================

    // Website logo and name
    By logo = By.cssSelector("a.navbar-brand");
    By websiteName = By.cssSelector("a.navbar-brand");

    // Main navigation menu
    By navigationMenu = By.cssSelector("nav.navbar");

    // Navigation links
    By homeLink = By.cssSelector("a.nav-link[href='index.html']");
    By contactLink = By.linkText("Contact");
    By aboutUsLink = By.linkText("About us");

    // Cart, Login and Sign Up
    By cartLink = By.linkText("Cart");
    By loginLink = By.linkText("Log in");
    By signupLink = By.linkText("Sign up");

    // Footer
    By footer = By.cssSelector("footer");

    // Company contact information
    By companyContactInformation = By.cssSelector("footer");


    // ==============================
    // Constructor
    // ==============================

    public CommonFeaturesPage(WebDriver driver) {
        this.driver = driver;
    }


    // ==============================
    // Methods
    // ==============================

    public boolean isLogoDisplayed() {
        WaitUtils.waitForElement(driver, logo);
        return driver.findElement(logo).isDisplayed();
    }

    public boolean isWebsiteNameDisplayed() {
        WaitUtils.waitForElement(driver, websiteName);
        return driver.findElement(websiteName).isDisplayed();
    }

    public boolean isNavigationMenuDisplayed() {
        WaitUtils.waitForElement(driver, navigationMenu);
        return driver.findElement(navigationMenu).isDisplayed();
    }

    public boolean isHomeDisplayed() {
        WaitUtils.waitForElement(driver, homeLink);
        return driver.findElement(homeLink).isDisplayed();
    }

    public boolean isContactDisplayed() {
        WaitUtils.waitForElement(driver, contactLink);
        return driver.findElement(contactLink).isDisplayed();
    }

    public boolean isAboutUsDisplayed() {
        WaitUtils.waitForElement(driver, aboutUsLink);
        return driver.findElement(aboutUsLink).isDisplayed();
    }

    public boolean isCartDisplayed() {
        WaitUtils.waitForElement(driver, cartLink);
        return driver.findElement(cartLink).isDisplayed();
    }

    public boolean isLoginDisplayed() {
        WaitUtils.waitForElement(driver, loginLink);
        return driver.findElement(loginLink).isDisplayed();
    }

    public boolean isSignupDisplayed() {
        WaitUtils.waitForElement(driver, signupLink);
        return driver.findElement(signupLink).isDisplayed();
    }

    public boolean isFooterDisplayed() {
        WaitUtils.waitForElement(driver, footer);
        return driver.findElement(footer).isDisplayed();
    }

    public boolean isCompanyContactInformationDisplayed() {
        WaitUtils.waitForElement(driver, companyContactInformation);
        return driver.findElement(companyContactInformation).isDisplayed();
    }
}