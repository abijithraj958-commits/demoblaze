package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.CommonFeaturesPage;

public class CommonFeaturesTest extends FirstTest {

    @Test
    public void verifyLogo() {

        driver.get("https://www.demoblaze.com/index.html");

        CommonFeaturesPage commonPage =
                new CommonFeaturesPage(driver);

        Assert.assertTrue(
                commonPage.isLogoDisplayed(),
                "Website logo is not displayed"
        );
    }

    @Test
    public void verifyWebsiteName() {

        driver.get("https://www.demoblaze.com/index.html");

        CommonFeaturesPage commonPage =
                new CommonFeaturesPage(driver);

        Assert.assertTrue(
                commonPage.isWebsiteNameDisplayed(),
                "Website name is not displayed"
        );
    }

    @Test
    public void verifyNavigationMenu() {

        driver.get("https://www.demoblaze.com/index.html");

        CommonFeaturesPage commonPage =
                new CommonFeaturesPage(driver);

        Assert.assertTrue(
                commonPage.isNavigationMenuDisplayed(),
                "Main navigation menu is not displayed"
        );
    }

    @Test
    public void verifyHomeLink() {

        driver.get("https://www.demoblaze.com/index.html");

        CommonFeaturesPage commonPage =
                new CommonFeaturesPage(driver);

        Assert.assertTrue(
                commonPage.isHomeDisplayed(),
                "Home link is not displayed"
        );
    }

    @Test
    public void verifyContactLink() {

        driver.get("https://www.demoblaze.com/index.html");

        CommonFeaturesPage commonPage =
                new CommonFeaturesPage(driver);

        Assert.assertTrue(
                commonPage.isContactDisplayed(),
                "Contact link is not displayed"
        );
    }

    @Test
    public void verifyAboutUsLink() {

        driver.get("https://www.demoblaze.com/index.html");

        CommonFeaturesPage commonPage =
                new CommonFeaturesPage(driver);

        Assert.assertTrue(
                commonPage.isAboutUsDisplayed(),
                "About us link is not displayed"
        );
    }

    @Test
    public void verifyCartLink() {

        driver.get("https://www.demoblaze.com/index.html");

        CommonFeaturesPage commonPage =
                new CommonFeaturesPage(driver);

        Assert.assertTrue(
                commonPage.isCartDisplayed(),
                "Cart link is not displayed"
        );
    }

    @Test
    public void verifyLoginLink() {

        driver.get("https://www.demoblaze.com/index.html");

        CommonFeaturesPage commonPage =
                new CommonFeaturesPage(driver);

        Assert.assertTrue(
                commonPage.isLoginDisplayed(),
                "Log in link is not displayed"
        );
    }

    @Test
    public void verifySignupLink() {

        driver.get("https://www.demoblaze.com/index.html");

        CommonFeaturesPage commonPage =
                new CommonFeaturesPage(driver);

        Assert.assertTrue(
                commonPage.isSignupDisplayed(),
                "Sign up link is not displayed"
        );
    }

    @Test
    public void verifyFooter() {

        driver.get("https://www.demoblaze.com/index.html");

        CommonFeaturesPage commonPage =
                new CommonFeaturesPage(driver);

        Assert.assertTrue(
                commonPage.isFooterDisplayed(),
                "Website footer is not displayed"
        );
    }

    @Test
    public void verifyCompanyContactInformation() {

        driver.get("https://www.demoblaze.com/index.html");

        CommonFeaturesPage commonPage =
                new CommonFeaturesPage(driver);

        Assert.assertTrue(
                commonPage.isCompanyContactInformationDisplayed(),
                "Company contact information is not displayed"
        );
    }
}