package pageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductListingPage {

    private WebDriverWait wait;

    // ==========================================
    // Categories
    // ==========================================

    private By categoriesSection =
            By.id("cat");

    private By phonesCategory =
            By.linkText("Phones");

    private By laptopsCategory =
            By.linkText("Laptops");

    private By monitorsCategory =
            By.linkText("Monitors");

    // ==========================================
    // Product Listing
    // ==========================================

    private By productCards =
            By.cssSelector("#tbodyid .card");

    private By productNames =
            By.cssSelector("#tbodyid .card h4.card-title a");

    private By productPrices =
            By.cssSelector("#tbodyid .card h5");

    private By productDescriptions =
            By.cssSelector("#tbodyid .card p.card-text");

    private By productImages =
            By.cssSelector("#tbodyid .card img.card-img-top");

    private By productLinks =
            By.cssSelector("#tbodyid .card h4.card-title a");

    // ==========================================
    // Pagination
    // ==========================================

    private By nextButton =
            By.id("next2");

    private By previousButton =
            By.id("prev2");

    // ==========================================
    // Constructor
    // ==========================================

    public ProductListingPage(WebDriver driver) {

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );
    }

    // ==========================================
    // Categories
    // ==========================================

    public boolean isCategoriesDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        categoriesSection
                )
        ).isDisplayed();
    }

    public boolean isPhonesDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        phonesCategory
                )
        ).isDisplayed();
    }

    public boolean isLaptopsDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        laptopsCategory
                )
        ).isDisplayed();
    }

    public boolean isMonitorsDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        monitorsCategory
                )
        ).isDisplayed();
    }

    // ==========================================
    // Click Categories
    // ==========================================

    public void clickPhones() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        phonesCategory
                )
        ).click();

        wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        productCards
                )
        );
    }

    public void clickLaptops() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        laptopsCategory
                )
        ).click();

        wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        productCards
                )
        );
    }

    public void clickMonitors() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        monitorsCategory
                )
        ).click();

        wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        productCards
                )
        );
    }

    // ==========================================
    // Products
    // ==========================================

    public boolean areProductsDisplayed() {

        List<WebElement> products =
                wait.until(
                        ExpectedConditions.visibilityOfAllElementsLocatedBy(
                                productCards
                        )
                );

        return products.size() > 0;
    }

    public boolean areProductNamesDisplayed() {

        List<WebElement> names =
                wait.until(
                        ExpectedConditions.visibilityOfAllElementsLocatedBy(
                                productNames
                        )
                );

        return names.size() > 0;
    }

    public boolean areProductPricesDisplayed() {

        List<WebElement> prices =
                wait.until(
                        ExpectedConditions.visibilityOfAllElementsLocatedBy(
                                productPrices
                        )
                );

        return prices.size() > 0;
    }

    public boolean areProductDescriptionsDisplayed() {

        List<WebElement> descriptions =
                wait.until(
                        ExpectedConditions.visibilityOfAllElementsLocatedBy(
                                productDescriptions
                        )
                );

        return descriptions.size() > 0;
    }

    public boolean areProductImagesDisplayed() {

        List<WebElement> images =
                wait.until(
                        ExpectedConditions.visibilityOfAllElementsLocatedBy(
                                productImages
                        )
                );

        if (images.size() == 0) {
            return false;
        }

        for (WebElement image : images) {

            if (!image.isDisplayed()) {
                return false;
            }
        }

        return true;
    }

    public boolean areProductLinksDisplayed() {

        List<WebElement> links =
                wait.until(
                        ExpectedConditions.visibilityOfAllElementsLocatedBy(
                                productLinks
                        )
                );

        return links.size() > 0;
    }

    // ==========================================
    // Category Listing
    // ==========================================

    public boolean areProductsDisplayedAfterCategorySelection() {

        List<WebElement> products =
                wait.until(
                        ExpectedConditions.presenceOfAllElementsLocatedBy(
                                productCards
                        )
                );

        return products.size() > 0;
    }

    // ==========================================
    // Product Details
    // ==========================================

    public void clickFirstProduct() {

        WebElement firstProduct =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                productLinks
                        )
                );

        firstProduct.click();
    }

    public boolean isProductDetailPageDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".product-content")
                )
        ).isDisplayed();
    }

    // ==========================================
    // Pagination
    // ==========================================

    public boolean isNextButtonDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        nextButton
                )
        ).isDisplayed();
    }

    public boolean isPreviousButtonDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        previousButton
                )
        ).isDisplayed();
    }

    public void clickNext() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        nextButton
                )
        ).click();

        wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        productCards
                )
        );
    }

    public void clickPrevious() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        previousButton
                )
        ).click();

        wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        productCards
                )
        );
    }
}