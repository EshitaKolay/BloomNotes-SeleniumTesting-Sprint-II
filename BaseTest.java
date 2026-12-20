
package com.bloomnotes;

//import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();
        
        //loads the browser
        driver.get("https://eshitakolay.github.io/Bloom-Notes/");

        System.out.println("Bloom Notes website is opened...");
        System.out.println("Website Title: " + driver.getTitle());
    }

    @AfterMethod
    public void close() {

        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed");
        }
    }
}
