package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    // ==============================
    // Home Page Locators
    // ==============================

    // Logo
    By logo = By.cssSelector("a.navbar-brand");

    // Website Name
    By websiteName = By.cssSelector("a.navbar-brand");

    // Promotional Slider
    By promotionalSlider = By.id("carouselExampleIndicators");

    // Promotional Slider Image
    By sliderImage = By.cssSelector(
        "#carouselExampleIndicators .carousel-item.active img"
    );

    // Previous Slider Button
    By sliderPreviousButton = By.cssSelector(
        "#carouselExampleIndicators a.carousel-control-prev"
    );

    // Next Slider Button
    By sliderNextButton = By.cssSelector(
        "#carouselExampleIndicators a.carousel-control-next"
    );

    // ==============================
    // Constructor
    // ==============================

    public HomePage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(10)
        );
    }

    // ==============================
    // TC_HP_001
    // Verify Home Page Loading
    // ==============================

    public boolean isHomePageLoaded() {

        return driver.getTitle().equals("STORE");
    }

    // ==============================
    // TC_HP_002
    // Verify Home Page Logo
    // ==============================

    public boolean isLogoDisplayed() {

        return driver.findElement(logo).isDisplayed();
    }

    // ==============================
    // TC_HP_003
    // Verify Home Page Website Name
    // ==============================

    public boolean isWebsiteNameDisplayed() {

        return driver.findElement(websiteName)
                .getText()
                .equals("PRODUCT STORE");
    }

    // ==============================
    // TC_HP_005
    // Verify Promotional Slider Display
    // ==============================

    public boolean isPromotionalSliderDisplayed() {

        return driver.findElement(promotionalSlider).isDisplayed();
    }

    // ==============================
    // TC_HP_006
    // Verify Promotional Image
    // ==============================

    public boolean isPromotionalImageDisplayed() {

        return driver.findElement(sliderImage).isDisplayed();
    }

    // ==============================
    // TC_HP_007
    // Verify Slider Previous Button
    // ==============================

    public boolean isSliderPreviousButtonDisplayed() {

        return driver.findElement(sliderPreviousButton).isDisplayed();
    }

    // ==============================
    // TC_HP_008
    // Verify Slider Next Button
    // ==============================

    public boolean isSliderNextButtonDisplayed() {

        return driver.findElement(sliderNextButton).isDisplayed();
    }

    // ==============================
    // TC_HP_009
    // Verify Previous Slider Navigation
    // ==============================

    public void clickSliderPreviousButton() {

        WebElement previousButton = wait.until(
            ExpectedConditions.elementToBeClickable(sliderPreviousButton)
        );

        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].click();",
            previousButton
        );
    }

    // ==============================
    // TC_HP_010
    // Verify Next Slider Navigation
    // ==============================

    public void clickSliderNextButton() {

        WebElement nextButton = wait.until(
            ExpectedConditions.elementToBeClickable(sliderNextButton)
        );

        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].click();",
            nextButton
        );
    }

    // ==============================
    // Get Current Slider Image
    // ==============================

    public String getSliderImageSource() {

        WebElement image = wait.until(
            ExpectedConditions.visibilityOfElementLocated(sliderImage)
        );

        return image.getAttribute("src");
    }

    // ==============================
    // Wait For Slider Image Change
    // ==============================

    public boolean waitForSliderImageChange(String oldImageSource) {

        return wait.until(driver -> {

            WebElement image = driver.findElement(sliderImage);

            String newImageSource = image.getAttribute("src");

            return !newImageSource.equals(oldImageSource);
        });
    }
}