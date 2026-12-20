package com.bloomnotes;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class CreateNotesTest extends BaseTest {

	//TC_01 :Application Loading
	@Test(priority=1)
	public void verifyPageLoading() {

		//Verify website URL
	    Assert.assertTrue(
	        driver.getCurrentUrl().contains("Bloom-Notes"),
	        "Bloom Notes website is not loaded"
	    );
	    
	    Assert.assertEquals(
	            driver.getTitle(),
	            "Bloom Notes",
	            "TC_001: Website title is incorrect"
	        );


	    System.out.println("TC_001: Bloom Notes website loaded successfully!");
	}
	//TC_02 : Folder Creation
	@Test(priority=2)
	public void createFolder() {
		 // Create Folder
        driver.findElement(By.id("addFolderBtn")).click();

        driver.findElement(By.id("folderNameInput"))
              .sendKeys("Automation Folder");

        driver.findElement(By.id("saveFolderBtn")).click();
        
        Assert.assertTrue(
        	    driver.getPageSource().contains("Automation Folder"),
        	    "TC_002: Folder creation failed"
        	);

        System.out.println("TC_002: Folder created");
		
	}
	// TC_03: Note Creation
	@Test(priority=3)
	public void createNotes() {

	    // Create Folder
		//Every test method gets a new browser session.
	    driver.findElement(By.id("addFolderBtn")).click();

	    driver.findElement(By.id("folderNameInput"))
	          .sendKeys("Automation Folder");

	    driver.findElement(By.id("saveFolderBtn")).click();

	    System.out.println("Folder created");

	    // Select Automation Folder
	    driver.findElement(
	    		By.xpath("//span[@class='folder-name' and contains(text(),'Automation Folder')]")
	    		).click();

	    System.out.println("Folder selected");

	    // Enter Note Details
	    driver.findElement(By.id("noteTitle"))
	          .sendKeys("Automation Notes 1");

	    driver.findElement(By.id("editor"))
	          .sendKeys("This is Automation Notes 1");

	    System.out.println("Note details entered");

	    // Save Note
	    driver.findElement(By.id("saveNoteManualBtn")).click();

	    //click ok on pop up to save
	    driver.switchTo().alert().accept();

	    System.out.println("Popup accepted");

	    // Verify Note
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    boolean noteCreated = wait.until(
	        d -> d.getPageSource().contains("Automation Notes 1")
	    );

	    Assert.assertTrue(noteCreated, "TC_03: Note creation failed");

	    System.out.println("TC_03: Note created successfully!");
	}
}