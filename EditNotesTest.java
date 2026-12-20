package com.bloomnotes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class EditNotesTest extends BaseTest {


	// TC_06: Edit Note Title
	@Test(priority=6)
	public void editNoteTitle() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    WebElement note = driver.findElement(
	    	    By.xpath("//div[@class='note-card' and .//div[@class='note-title' and normalize-space()='Automation Notes 1']]")
	    	);

	    // Click Edit button
	    note.findElement(By.className("edit-note")).click();

	    // Edit Note Title
	    WebElement title = driver.findElement(By.id("noteNameInput"));

	    title.clear();
	    title.sendKeys("Updated Automation Notes 1");

	    // Save Changes
	    driver.findElement(By.id("saveNoteBtn")).click();

	    // Verify Updated Title
	    boolean updated = wait.until(
	        d -> d.getPageSource().contains("Updated Automation Notes 1")
	    );

	    Assert.assertTrue(updated, "Note title was not updated");

	    System.out.println("Note title updated successfully!");
	}

	// TC_07: Edit Note Content
	@Test(priority=7)
	public void editNoteContent() {

	    // Find Automation Notes 1
	    WebElement note = driver.findElement(
	        By.xpath("//div[@class='note-card' and .//div[@class='note-title' and text()='Automation Notes 1']]")
	    );

	    // Click Edit button
	    note.findElement(By.className("edit-note")).click();

	    // Edit Note Content
	    WebElement content = driver.findElement(By.id("noteContentInput"));

	    content.clear();
	    content.sendKeys("Updated Selenium automation practice content.");

	    // Save Changes
	    driver.findElement(By.id("saveNoteBtn")).click();

	    System.out.println("Note content updated successfully!");
	}
	
	// TC_08: Verify Updated Note Details
	@Test(priority=8)
	public void verifyUpdatedNote() {

	    // Verify Updated Title
	    boolean titleUpdated = driver.getPageSource()
	            .contains("Updated Automation Notes 1");

	    Assert.assertTrue(titleUpdated, "Updated note title not found");

	    // Verify Updated Content
	    boolean contentUpdated = driver.getPageSource()
	            .contains("Updated Selenium automation practice content.");

	    Assert.assertTrue(contentUpdated, "Updated note content not found");

	    System.out.println("Updated note title and content verified successfully!");
	}
}