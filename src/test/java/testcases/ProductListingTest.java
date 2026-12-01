package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.ProductListingPage;

public class ProductListingTest extends FirstTest {

    // ==========================================
    // TC_PL_001
    // Verify Categories Section
    // ==========================================

    @Test
    public void verifyCategoriesSection() {

        ProductListingPage productPage =
                new ProductListingPage(driver);

        Assert.assertTrue(
                productPage.isCategoriesDisplayed(),
                "Categories section is not displayed"
        );
    }

    // ==========================================
    // TC_PL_002
    // Verify Phones Category
    // ==========================================

    @Test
    public void verifyPhonesCategory() {

        ProductListingPage productPage =
                new ProductListingPage(driver);

        Assert.assertTrue(
                productPage.isPhonesDisplayed(),
                "Phones category is not displayed"
        );
    }

    // ==========================================
    // TC_PL_003
    // Verify Laptops Category
    // ==========================================

    @Test
    public void verifyLaptopsCategory() {

        ProductListingPage productPage =
                new ProductListingPage(driver);

        Assert.assertTrue(
                productPage.isLaptopsDisplayed(),
                "Laptops category is not displayed"
        );
    }

    // ==========================================
    // TC_PL_004
    // Verify Monitors Category
    // ==========================================

    @Test
    public void verifyMonitorsCategory() {

        ProductListingPage productPage =
                new ProductListingPage(driver);

        Assert.assertTrue(
                productPage.isMonitorsDisplayed(),
                "Monitors category is not displayed"
        );
    }

    // ==========================================
    // TC_PL_005
    // Verify Products Are Displayed
    // ==========================================

    @Test
    public void verifyProductsDisplayed() {

        ProductListingPage productPage =
                new ProductListingPage(driver);

        Assert.assertTrue(
                productPage.areProductsDisplayed(),
                "Products are not displayed"
        );
    }

    // ==========================================
    // TC_PL_006
    // Verify Product Names
    // ==========================================

    @Test
    public void verifyProductNamesDisplayed() {

        ProductListingPage productPage =
                new ProductListingPage(driver);

        Assert.assertTrue(
                productPage.areProductNamesDisplayed(),
                "Product names are not displayed"
        );
    }

    // ==========================================
    // TC_PL_007
    // Verify Product Prices
    // ==========================================

    @Test
    public void verifyProductPricesDisplayed() {

        ProductListingPage productPage =
                new ProductListingPage(driver);

        Assert.assertTrue(
                productPage.areProductPricesDisplayed(),
                "Product prices are not displayed"
        );
    }

    // ==========================================
    // TC_PL_008
    // Verify Product Descriptions
    // ==========================================

    @Test
    public void verifyProductDescriptionsDisplayed() {

        ProductListingPage productPage =
                new ProductListingPage(driver);

        Assert.assertTrue(
                productPage.areProductDescriptionsDisplayed(),
                "Product descriptions are not displayed"
        );
    }

    // ==========================================
    // TC_PL_009
    // Verify Product Images
    // ==========================================

    @Test
    public void verifyProductImagesDisplayed() {

        ProductListingPage productPage =
                new ProductListingPage(driver);

        Assert.assertTrue(
                productPage.areProductImagesDisplayed(),
                "Product images are not displayed"
        );
    }

    // ==========================================
    // TC_PL_010
    // Verify Product Links
    // ==========================================

    @Test
    public void verifyProductLinksDisplayed() {

        ProductListingPage productPage =
                new ProductListingPage(driver);

        Assert.assertTrue(
                productPage.areProductLinksDisplayed(),
                "Product links are not displayed"
        );
    }

    // ==========================================
    // TC_PL_011
    // Verify Phones Category Listing
    // ==========================================

    @Test
    public void verifyPhonesCategoryListing() {

        ProductListingPage productPage =
                new ProductListingPage(driver);

        productPage.clickPhones();

        Assert.assertTrue(
                productPage.areProductsDisplayedAfterCategorySelection(),
                "Products are not displayed after selecting Phones"
        );
    }

    // ==========================================
    // TC_PL_012
    // Verify Laptops Category Listing
    // ==========================================

    @Test
    public void verifyLaptopsCategoryListing() {

        ProductListingPage productPage =
                new ProductListingPage(driver);

        productPage.clickLaptops();

        Assert.assertTrue(
                productPage.areProductsDisplayedAfterCategorySelection(),
                "Products are not displayed after selecting Laptops"
        );
    }

    // ==========================================
    // TC_PL_013
    // Verify Monitors Category Listing
    // ==========================================

    @Test
    public void verifyMonitorsCategoryListing() {

        ProductListingPage productPage =
                new ProductListingPage(driver);

        productPage.clickMonitors();

        Assert.assertTrue(
                productPage.areProductsDisplayedAfterCategorySelection(),
                "Products are not displayed after selecting Monitors"
        );
    }

    // ==========================================
    // TC_PL_014
    // Verify Product Details Page
    // ==========================================

    @Test
    public void verifyProductDetailsPage() {

        ProductListingPage productPage =
                new ProductListingPage(driver);

        productPage.clickFirstProduct();

        Assert.assertTrue(
                productPage.isProductDetailPageDisplayed(),
                "Product details page is not displayed"
        );
    }

    // ==========================================
    // TC_PL_015
    // Verify Next Pagination
    // ==========================================

    @Test
    public void verifyNextPagination() {

        ProductListingPage productPage =
                new ProductListingPage(driver);

        Assert.assertTrue(
                productPage.isNextButtonDisplayed(),
                "Next button is not displayed"
        );

        productPage.clickNext();

        Assert.assertTrue(
                productPage.areProductsDisplayed(),
                "Products are not displayed after clicking Next"
        );
    }
}