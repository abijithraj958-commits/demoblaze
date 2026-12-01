package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    By loginLink = By.id("login2");

    By usernameField = By.id("loginusername");

    By passwordField = By.id("loginpassword");

    By loginButton = By.xpath("//button[text()='Log in']");

    public LoginPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );
    }

    public void clickLoginLink() {

        wait.until(
                ExpectedConditions.elementToBeClickable(loginLink)
        ).click();
    }

    public void enterUsername(String username) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        usernameField
                )
        ).clear();

        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        passwordField
                )
        ).clear();

        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLoginButton() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        loginButton
                )
        ).click();
    }

    public boolean isLoginSuccessful() {

        try {

            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("nameofuser")
                    )
            ).isDisplayed();

        } catch (Exception e) {

            return false;
        }
    }
}