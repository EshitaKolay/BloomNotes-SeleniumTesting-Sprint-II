
package com.bloomnotes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchNotesTest extends BaseTest {

    // TC_04: Search note using full title
    @Test(priority = 4)
    public void searchNoteByFullTitle() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement searchBox = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("searchInput"))
        );

        searchBox.clear();
        searchBox.sendKeys("Automation Notes 1");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        Assert.assertTrue(
            driver.getPageSource().contains("Automation Notes 1"),
            "Note not found"
        );

        System.out.println("Note found using full title!");
    }

    // TC_05: Search note using partial title
    @Test(priority = 5)
    public void searchNoteByPartialTitle() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement searchBox = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("searchInput"))
        );

        searchBox.clear();
        searchBox.sendKeys("Automation");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        Assert.assertTrue(
            driver.getPageSource().contains("Automation Notes 1"),
            "Note not found using partial title"
        );

        System.out.println("TC_005:Note found using partial title!");
    }
}
