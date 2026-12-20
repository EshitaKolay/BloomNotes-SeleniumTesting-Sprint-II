
package com.bloomnotes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class DeleteNoteTest extends BaseTest {

    // TC_009: Delete an existing note

    @Test(priority=9)
    public void deleteNotes() {

    	//waiting
        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        // Locate Automation Notes 1
        WebElement note = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'note-card')][.//div[@class='note-title' and normalize-space()='Automation Notes 1']]")
            )
        );

        // Click Delete button
        note.findElement(By.className("delete-note")).click();

        System.out.println("Delete button clicked");

        // Accept confirmation popup
        driver.switchTo().alert().accept();

        System.out.println("Delete confirmation accepted");

        // Verify note is deleted
        boolean deleted = wait.until(
            ExpectedConditions.invisibilityOf(note)
        );

        Assert.assertTrue(deleted, "Note deletion failed");

        System.out.println("Note deleted successfully!");
    }
    
    //TC_010: Delete an Existing Folder
    @Test(priority=10)
    public void deleteFolder() {

        // Find the active folder
        WebElement folder = driver.findElement(
            By.xpath("//div[@class='folder active']")
        );

        // Click Delete Folder
        folder.findElement(By.className("delete-folder")).click();

        // Accept confirmation popup
        driver.switchTo().alert().accept();

        // Verify folder deletion
        boolean deleted = driver.findElements(
            By.xpath("//div[@class='folder active']")
        ).isEmpty();

        Assert.assertTrue(deleted, "Folder deletion failed");

        System.out.println("Folder deleted successfully!");
    }
}
