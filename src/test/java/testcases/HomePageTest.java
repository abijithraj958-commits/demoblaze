package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;

public class HomePageTest extends FirstTest {

    // TC_HP_001 - Verify Home Page Loading
    @Test
    public void verifyHomePageLoading() {

        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(
            homePage.isHomePageLoaded(),
            "Home Page is not loaded successfully"
        );
    }

    // TC_HP_002 - Verify Home Page Logo
    @Test
    public void verifyHomePageLogo() {

        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(
            homePage.isLogoDisplayed(),
            "Home Page Logo is not displayed"
        );
    }

    // TC_HP_003 - Verify Home Page Website Name
    @Test
    public void verifyHomePageWebsiteName() {

        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(
            homePage.isWebsiteNameDisplayed(),
            "Home Page Website Name is not displayed correctly"
        );
    }

    // TC_HP_005 - Verify Promotional Slider Display
    @Test
    public void verifyPromotionalSliderDisplay() {

        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(
            homePage.isPromotionalSliderDisplayed(),
            "Promotional Slider is not displayed"
        );
    }

    // TC_HP_006 - Verify Promotional Image
    @Test
    public void verifyPromotionalImage() {

        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(
            homePage.isPromotionalImageDisplayed(),
            "Promotional Image is not displayed"
        );
    }

    // TC_HP_007 - Verify Slider Previous Button
    @Test
    public void verifySliderPreviousButton() {

        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(
            homePage.isSliderPreviousButtonDisplayed(),
            "Slider Previous Button is not displayed"
        );
    }

    // TC_HP_008 - Verify Slider Next Button
    @Test
    public void verifySliderNextButton() {

        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(
            homePage.isSliderNextButtonDisplayed(),
            "Slider Next Button is not displayed"
        );
    }

    // TC_HP_009 - Verify Previous Slider Navigation
    @Test
    public void verifyPreviousSliderNavigation() {

        HomePage homePage = new HomePage(driver);

        String beforeClick =
            homePage.getSliderImageSource();

        homePage.clickSliderPreviousButton();

        boolean imageChanged =
            homePage.waitForSliderImageChange(beforeClick);

        Assert.assertTrue(
            imageChanged,
            "Previous Slider Navigation did not change the image"
        );
    }

    // TC_HP_010 - Verify Next Slider Navigation
    @Test
    public void verifyNextSliderNavigation() {

        HomePage homePage = new HomePage(driver);

        String beforeClick =
            homePage.getSliderImageSource();

        homePage.clickSliderNextButton();

        boolean imageChanged =
            homePage.waitForSliderImageChange(beforeClick);

        Assert.assertTrue(
            imageChanged,
            "Next Slider Navigation did not change the image"
        );
    }

    // TC_HP_011 - Verify Slider Image Change
    @Test
    public void verifySliderImageChange() {

        HomePage homePage = new HomePage(driver);

        String beforeClick =
            homePage.getSliderImageSource();

        homePage.clickSliderNextButton();

        boolean imageChanged =
            homePage.waitForSliderImageChange(beforeClick);

        Assert.assertTrue(
            imageChanged,
            "Slider Image did not change"
        );
    }
}