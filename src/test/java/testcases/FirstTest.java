package testcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class FirstTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {

        // Launch Chrome browser
        driver = new ChromeDriver();

        // Maximize browser window
        driver.manage().window().maximize();

        // Open DemoBlaze Home Page
        driver.get("https://www.demoblaze.com/index.html");
    }

    @AfterMethod
    public void tearDown() {

        // Close browser after test execution
        if (driver != null) {
            driver.quit();
        }
    }
}