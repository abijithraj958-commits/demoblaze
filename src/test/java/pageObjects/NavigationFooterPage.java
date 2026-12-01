package pageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NavigationFooterPage {

    private WebDriverWait wait;

    // Navigation Bar
    private By navigationBar = By.cssSelector("nav.navbar");
    private By productStoreLogo = By.cssSelector("a.navbar-brand");
    private By homeLink = By.cssSelector("a.nav-link[href='index.html']");
    private By contactLink = By.linkText("Contact");
    private By aboutUsLink = By.linkText("About us");
    private By cartLink = By.linkText("Cart");
    private By loginLink = By.linkText("Log in");
    private By signupLink = By.linkText("Sign up");

    // Contact
    private By contactModal = By.id("exampleModal");
    private By contactSendButton = By.xpath(
            "//div[@id='exampleModal']//button[contains(text(),'Send message')]");
    private By contactCloseButton = By.xpath(
            "//div[@id='exampleModal']//button[contains(text(),'Close')]");

    // About Us
    private By aboutUsModal = By.id("videoModal");
    private By aboutUsCloseButton = By.xpath(
            "//div[@id='videoModal']//button[contains(text(),'Close')]");

    // Cart
    private By cartTable = By.id("tbodyid");
    private By cartProducts = By.cssSelector("#tbodyid tr");
    private By deleteLinks = By.cssSelector("#tbodyid tr td:nth-child(4) a");
    private By cartTotal = By.id("totalp");
    private By placeOrderButton = By.xpath(
            "//button[contains(text(),'Place Order')]");

    // Product
    private By firstProduct = By.cssSelector(
            "#tbodyid .card h4.card-title a");
    private By addToCartButton = By.xpath(
            "//a[contains(text(),'Add to cart')]");

    // Login
    private By loginModal = By.id("logInModal");
    private By loginUsername = By.id("loginusername");
    private By loginPassword = By.id("loginpassword");
    private By loginButton = By.xpath(
            "//div[@id='logInModal']//button[contains(text(),'Log in')]");

    // Sign Up
    private By signupModal = By.id("signInModal");
    private By signupUsername = By.id("sign-username");
    private By signupPassword = By.id("sign-password");
    private By signupButton = By.xpath(
            "//div[@id='signInModal']//button[contains(text(),'Sign up')]");

    // Footer
    private By footer = By.id("footc");
    private By footerProductStore = By.xpath(
            "//*[@id='footc']//h4[contains(normalize-space(),'PRODUCT STORE')]");
    private By footerAddress = By.xpath(
            "//*[@id='footc']//*[contains(normalize-space(),'2390 El Camino Real')]");
    private By footerPhone = By.xpath(
            "//*[@id='footc']//*[contains(normalize-space(),'+440 123456')]");
    private By footerEmail = By.xpath(
            "//*[@id='footc']//*[contains(normalize-space(),'demo@blazemeter.com')]");

    // Constructor
    public NavigationFooterPage(WebDriver driver) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // =========================
    // Navigation Bar
    // =========================

    public boolean isNavigationBarDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(navigationBar))
                .isDisplayed();
    }

    public boolean isProductStoreLogoDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(productStoreLogo))
                .isDisplayed();
    }

    public boolean areNavigationLinksDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(homeLink))
                .isDisplayed()

                && wait.until(
                        ExpectedConditions.visibilityOfElementLocated(contactLink))
                        .isDisplayed()

                && wait.until(
                        ExpectedConditions.visibilityOfElementLocated(aboutUsLink))
                        .isDisplayed()

                && wait.until(
                        ExpectedConditions.visibilityOfElementLocated(cartLink))
                        .isDisplayed()

                && wait.until(
                        ExpectedConditions.visibilityOfElementLocated(loginLink))
                        .isDisplayed()

                && wait.until(
                        ExpectedConditions.visibilityOfElementLocated(signupLink))
                        .isDisplayed();
    }

    // =========================
    // Home
    // =========================

    public void clickHome() {

        wait.until(
                ExpectedConditions.elementToBeClickable(homeLink))
                .click();
    }

    public boolean isHomePageDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("tbodyid")))
                .isDisplayed();
    }

    // =========================
    // Contact
    // =========================

    public void clickContact() {

        wait.until(
                ExpectedConditions.elementToBeClickable(contactLink))
                .click();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(contactModal));
    }

    public boolean isContactDialogDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(contactModal))
                .isDisplayed();
    }

    public boolean isSendMessageButtonDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        contactSendButton))
                .isDisplayed();
    }

    public void closeContactDialog() {

        wait.until(
                ExpectedConditions.elementToBeClickable(contactCloseButton))
                .click();
    }

    public boolean isContactDialogClosed() {

        return wait.until(
                ExpectedConditions.invisibilityOfElementLocated(contactModal));
    }

    // =========================
    // About Us
    // =========================

    public void clickAboutUs() {

        wait.until(
                ExpectedConditions.elementToBeClickable(aboutUsLink))
                .click();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(aboutUsModal));
    }

    public boolean isAboutUsDialogDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(aboutUsModal))
                .isDisplayed();
    }

    public void closeAboutUsDialog() {

        wait.until(
                ExpectedConditions.elementToBeClickable(aboutUsCloseButton))
                .click();
    }

    public boolean isAboutUsDialogClosed() {

        return wait.until(
                ExpectedConditions.invisibilityOfElementLocated(aboutUsModal));
    }

    // =========================
    // Cart
    // =========================

    public void clickCart() {

        wait.until(
                ExpectedConditions.elementToBeClickable(cartLink))
                .click();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(cartTable));
    }

    public boolean isCartPageDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(cartTable))
                .isDisplayed();
    }

    public void addProductToCart(WebDriver driver) {

        driver.get("https://www.demoblaze.com/index.html");

        wait.until(
                ExpectedConditions.elementToBeClickable(firstProduct))
                .click();

        wait.until(
                ExpectedConditions.elementToBeClickable(addToCartButton))
                .click();

        try {

            WebDriverWait alertWait =
                    new WebDriverWait(driver, Duration.ofSeconds(3));

            alertWait.until(
                    ExpectedConditions.alertIsPresent());

            driver.switchTo().alert().accept();

        } catch (Exception e) {
            // Alert may not appear depending on application response
        }
    }

    public boolean areCartProductsDisplayed() {

        List<WebElement> products =
                wait.until(
                        ExpectedConditions.presenceOfAllElementsLocatedBy(
                                cartProducts));

        return products.size() > 0;
    }

    public void deleteFirstProduct() {

        wait.until(
                ExpectedConditions.elementToBeClickable(deleteLinks))
                .click();
    }

    public boolean isCartTotalDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(cartTotal))
                .isDisplayed();
    }

    public boolean isPlaceOrderButtonDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        placeOrderButton))
                .isDisplayed();
    }

    // =========================
    // Login
    // =========================

    public void clickLogin() {

        wait.until(
                ExpectedConditions.elementToBeClickable(loginLink))
                .click();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginModal));
    }

    public boolean isLoginDialogDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginModal))
                .isDisplayed();
    }

    // =========================
    // Sign Up
    // =========================

    public void clickSignup() {

        wait.until(
                ExpectedConditions.elementToBeClickable(signupLink))
                .click();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(signupModal));
    }

    public boolean isSignupDialogDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(signupModal))
                .isDisplayed();
    }

    // =========================
    // Footer
    // =========================

    public boolean isFooterDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(footer))
                .isDisplayed();
    }

    public boolean isFooterProductStoreDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        footerProductStore))
                .isDisplayed();
    }

    public boolean isFooterAddressDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        footerAddress))
                .isDisplayed();
    }

    public boolean isFooterPhoneDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        footerPhone))
                .isDisplayed();
    }

    public boolean isFooterEmailDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        footerEmail))
                .isDisplayed();
    }

    // =========================
    // Negative Scenarios
    // =========================

    public String submitEmptyContactFormAndGetAlert() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        contactSendButton))
                .click();

        try {

            Alert alert =
                    wait.until(
                            ExpectedConditions.alertIsPresent());

            String alertText = alert.getText();

            alert.accept();

            return alertText;

        } catch (Exception e) {

            return "";
        }
    }

    public String loginWithInvalidCredentials(
            String username,
            String password) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        loginUsername))
                .sendKeys(username);

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        loginPassword))
                .sendKeys(password);

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        loginButton))
                .click();

        try {

            Alert alert =
                    wait.until(
                            ExpectedConditions.alertIsPresent());

            String alertText = alert.getText();

            alert.accept();

            return alertText;

        } catch (Exception e) {

            return "";
        }
    }

    public String loginWithEmptyCredentials() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        loginButton))
                .click();

        try {

            Alert alert =
                    wait.until(
                            ExpectedConditions.alertIsPresent());

            String alertText = alert.getText();

            alert.accept();

            return alertText;

        } catch (Exception e) {

            return "";
        }
    }

    public String signupWithEmptyData() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        signupButton))
                .click();

        try {

            Alert alert =
                    wait.until(
                            ExpectedConditions.alertIsPresent());

            String alertText = alert.getText();

            alert.accept();

            return alertText;

        } catch (Exception e) {

            return "";
        }
    }

    public String signupWithExistingUsername(
            String username,
            String password) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        signupUsername))
                .sendKeys(username);

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        signupPassword))
                .sendKeys(password);

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        signupButton))
                .click();

        try {

            Alert alert =
                    wait.until(
                            ExpectedConditions.alertIsPresent());

            String alertText = alert.getText();

            alert.accept();

            return alertText;

        } catch (Exception e) {

            return "";
        }
    }
}