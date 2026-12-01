package testcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import utilities.ExcelUtils;

public class LoginDataDrivenTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.demoblaze.com/index.html");
    }

    @Test
    public void loginTest1() {

        // Create Excel test data
        ExcelUtils.createTestData();

        // Read data from Excel - Row 1
        String username = ExcelUtils.getCellData(1, 0);
        String password = ExcelUtils.getCellData(1, 1);

        System.out.println("Username: " + username);
        System.out.println("Password: " + password);

        LoginPage loginPage = new LoginPage(driver);

        // Login
        loginPage.clickLoginLink();
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();

        // Verify login
        Assert.assertTrue(
                loginPage.isLoginSuccessful(),
                "Login failed for username: " + username
        );
    }

    @Test
    public void loginTest2() {

        // Read data from Excel - Row 2
        String username = ExcelUtils.getCellData(2, 0);
        String password = ExcelUtils.getCellData(2, 1);

        System.out.println("Username: " + username);
        System.out.println("Password: " + password);

        LoginPage loginPage = new LoginPage(driver);

        // Login
        loginPage.clickLoginLink();
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();

        // Verify login
        Assert.assertTrue(
                loginPage.isLoginSuccessful(),
                "Login failed for username: " + username
        );
    }

    @Test
    public void loginTest3() {

        // Read data from Excel - Row 3
        String username = ExcelUtils.getCellData(3, 0);
        String password = ExcelUtils.getCellData(3, 1);

        System.out.println("Username: " + username);
        System.out.println("Password: " + password);

        LoginPage loginPage = new LoginPage(driver);

        // Login
        loginPage.clickLoginLink();
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();

        // Verify login
        Assert.assertTrue(
                loginPage.isLoginSuccessful(),
                "Login failed for username: " + username
        );
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}