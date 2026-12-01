package testcases;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pageObjects.NavigationFooterPage;

public class NavigationFooterTest extends FirstTest {

    private NavigationFooterPage navigationFooterPage;

    @BeforeMethod
    public void setupPage() {
        navigationFooterPage = new NavigationFooterPage(driver);
    }

    // ==========================================
    // POSITIVE SCENARIOS
    // ==========================================

    @Test
    public void verifyNavigationBar() {

        Assert.assertTrue(
                navigationFooterPage.isNavigationBarDisplayed(),
                "Navigation bar is not displayed");
    }

    @Test
    public void verifyProductStoreLogo() {

        Assert.assertTrue(
                navigationFooterPage.isProductStoreLogoDisplayed(),
                "Product Store logo is not displayed");
    }

    @Test
    public void verifyNavigationLinks() {

        Assert.assertTrue(
                navigationFooterPage.areNavigationLinksDisplayed(),
                "One or more navigation links are not displayed");
    }

    @Test
    public void verifyHomeLinkFunctionality() {

        navigationFooterPage.clickHome();

        Assert.assertTrue(
                navigationFooterPage.isHomePageDisplayed(),
                "Home page is not displayed");
    }

    @Test
    public void verifyContactDialogOpens() {

        navigationFooterPage.clickContact();

        Assert.assertTrue(
                navigationFooterPage.isContactDialogDisplayed(),
                "Contact dialog is not displayed");
    }

    @Test
    public void verifySendMessageButton() {

        navigationFooterPage.clickContact();

        Assert.assertTrue(
                navigationFooterPage.isSendMessageButtonDisplayed(),
                "Send Message button is not displayed");
    }

    @Test
    public void verifyContactDialogCloseButton() {

        navigationFooterPage.clickContact();
        navigationFooterPage.closeContactDialog();

        Assert.assertTrue(
                navigationFooterPage.isContactDialogClosed(),
                "Contact dialog was not closed");
    }

    @Test
    public void verifyAboutUsDialogOpens() {

        navigationFooterPage.clickAboutUs();

        Assert.assertTrue(
                navigationFooterPage.isAboutUsDialogDisplayed(),
                "About Us dialog is not displayed");
    }

    @Test
    public void verifyAboutUsCloseButton() {

        navigationFooterPage.clickAboutUs();
        navigationFooterPage.closeAboutUsDialog();

        Assert.assertTrue(
                navigationFooterPage.isAboutUsDialogClosed(),
                "About Us dialog was not closed");
    }

    @Test
    public void verifyCartLinkFunctionality() {

        navigationFooterPage.clickCart();

        Assert.assertTrue(
                navigationFooterPage.isCartPageDisplayed(),
                "Cart page is not displayed");
    }

    @Test
    public void verifyCartProductDisplay() {

        navigationFooterPage.addProductToCart(driver);
        navigationFooterPage.clickCart();

        Assert.assertTrue(
                navigationFooterPage.areCartProductsDisplayed(),
                "Product is not displayed in Cart");
    }

    @Test
    public void verifyDeleteProductFunctionality() {

        navigationFooterPage.addProductToCart(driver);
        navigationFooterPage.clickCart();

        Assert.assertTrue(
                navigationFooterPage.areCartProductsDisplayed(),
                "Product was not added to Cart");

        navigationFooterPage.deleteFirstProduct();
    }

    @Test
    public void verifyCartTotalDisplay() {

        // Add a product before checking the cart total
        navigationFooterPage.addProductToCart(driver);
        navigationFooterPage.clickCart();

        Assert.assertTrue(
                navigationFooterPage.isCartTotalDisplayed(),
                "Cart total is not displayed");
    }

    @Test
    public void verifyPlaceOrderButton() {

        // Add a product before checking Place Order
        navigationFooterPage.addProductToCart(driver);
        navigationFooterPage.clickCart();

        Assert.assertTrue(
                navigationFooterPage.isPlaceOrderButtonDisplayed(),
                "Place Order button is not displayed");
    }

    @Test
    public void verifyLoginDialogOpens() {

        navigationFooterPage.clickLogin();

        Assert.assertTrue(
                navigationFooterPage.isLoginDialogDisplayed(),
                "Login dialog is not displayed");
    }

    @Test
    public void verifySignupDialogOpens() {

        navigationFooterPage.clickSignup();

        Assert.assertTrue(
                navigationFooterPage.isSignupDialogDisplayed(),
                "Sign Up dialog is not displayed");
    }

    @Test
    public void verifyFooterContentAndLayout() {

        Assert.assertTrue(
                navigationFooterPage.isFooterDisplayed(),
                "Footer is not displayed");

        Assert.assertTrue(
                navigationFooterPage.isFooterProductStoreDisplayed(),
                "Footer Product Store content is not displayed");

        Assert.assertTrue(
                navigationFooterPage.isFooterAddressDisplayed(),
                "Footer address is not displayed");

        Assert.assertTrue(
                navigationFooterPage.isFooterPhoneDisplayed(),
                "Footer phone is not displayed");

        Assert.assertTrue(
                navigationFooterPage.isFooterEmailDisplayed(),
                "Footer email is not displayed");
    }

    // ==========================================
    // NEGATIVE SCENARIOS
    // ==========================================

    @Test
    public void verifyContactFormWithEmptyFields() {

        navigationFooterPage.clickContact();

        String alertMessage =
                navigationFooterPage.submitEmptyContactFormAndGetAlert();

        Assert.assertFalse(
                alertMessage.isEmpty(),
                "Contact form accepted empty fields without validation");
    }

    @Test
    public void verifyLoginWithInvalidCredentials() {

        navigationFooterPage.clickLogin();

        String alertMessage =
                navigationFooterPage.loginWithInvalidCredentials(
                        "invalid_user_999",
                        "WrongPassword@123");

        Assert.assertFalse(
                alertMessage.isEmpty(),
                "Invalid login was accepted without validation");
    }

    @Test
    public void verifyLoginWithEmptyCredentials() {

        navigationFooterPage.clickLogin();

        String alertMessage =
                navigationFooterPage.loginWithEmptyCredentials();

        Assert.assertFalse(
                alertMessage.isEmpty(),
                "Empty login credentials were accepted without validation");
    }

    @Test
    public void verifySignupWithEmptyData() {

        navigationFooterPage.clickSignup();

        String alertMessage =
                navigationFooterPage.signupWithEmptyData();

        Assert.assertFalse(
                alertMessage.isEmpty(),
                "Empty signup data was accepted without validation");
    }

    @Test
    public void verifySignupWithExistingUsername() {

        navigationFooterPage.clickSignup();

        String alertMessage =
                navigationFooterPage.signupWithExistingUsername(
                        "abijithrajp",
                        "Abijith@2026");

        Assert.assertFalse(
                alertMessage.isEmpty(),
                "Existing username was accepted without validation");
    }
}