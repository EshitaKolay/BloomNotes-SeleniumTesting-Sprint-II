# BloomNotes – Selenium Automation Testing (Sprint II)

## 📌 Project Overview

**BloomNotes-SeleniumTesting-Sprint-II** is a web application automation testing project developed using **Java, Selenium WebDriver, TestNG, and Maven**.

The project focuses on automating the functional testing of the Bloom Notes application to verify that its major features work as expected.

The automation suite covers application loading, folder creation, note creation, searching, editing, and deletion.

**Application Under Test:** [Bloom Notes](https://eshitakolay.github.io/Bloom-Notes/)

**GitHub Repository:** [BloomNotes-SeleniumTesting-Sprint-II](https://github.com/EshitaKolay/BloomNotes-SeleniumTesting-Sprint-II)

---

## 🛠️ Technologies & Tools Used

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Selenium WebDriver | Browser automation |
| TestNG 7.10.2 | Test execution and assertions |
| Maven | Dependency management |
| Eclipse IDE | Development environment |
| Google Chrome | Browser for automation |
| XPath & Locators | Identifying web elements |

---

## 📂 Project Structure

The project is organized into separate Java classes for better test management and maintainability.

```text
BloomNotesAutomation
│
├── src/main/java
│   └── com.bloomnotes
│       ├── App.java
│       ├── BaseTest.java
│       ├── CreateNotesTest.java
│       ├── DeleteNoteTest.java
│       ├── EditNotesTest.java
│       └── SearchNotesTest.java
│
├── src/test/java
│   ├── (default package)
│   ├── com.bloomnotes
│   └── test.xml
│
├── JRE System Library [JavaSE-17]
├── Maven Dependencies
├── src
├── target
├── test-output
└── pom.xml
```

### Description of Main Files

- **BaseTest.java:** Initializes the Chrome browser, opens the Bloom Notes application, and closes the browser after each test.
- **CreateNotesTest.java:** Tests application loading, folder creation, and note creation.
- **SearchNotesTest.java:** Tests searching notes using full and partial titles.
- **EditNotesTest.java:** Tests editing note titles and content and verifying the updated details.
- **DeleteNoteTest.java:** Tests deleting existing notes and folders.
- **test.xml:** Configures the TestNG test suite and specifies the test classes to execute.
- **pom.xml:** Manages project dependencies and build configuration.

---

## 🧪 Test Cases Covered

A total of **10 functional test cases** are included in the automation suite.

| Test Case ID | Test Scenario |
|---|---|
| TC_001 | Verify Bloom Notes application loading |
| TC_002 | Create a new folder |
| TC_003 | Create a new note |
| TC_004 | Search note using full title |
| TC_005 | Search note using partial title |
| TC_006 | Edit note title |
| TC_007 | Edit note content |
| TC_008 | Verify updated note details |
| TC_009 | Delete an existing note |
| TC_010 | Delete an existing folder |

---

## ⚙️ Automation Framework

The project uses Selenium WebDriver with TestNG annotations to execute automated test cases.

Key automation concepts implemented:

- **WebDriver:** Controls the Chrome browser.
- **@BeforeMethod:** Launches the browser and opens the application before each test.
- **@AfterMethod:** Closes the browser after each test.
- **@Test:** Identifies individual test methods.
- **WebDriverWait:** Implements explicit waits for web elements and page conditions.
- **ExpectedConditions:** Waits for specific conditions such as element visibility and invisibility.
- **Assertions:** Verifies actual results against expected results.
- **XPath:** Locates specific elements on the application.

---

## ▶️ How to Run the Project

### Prerequisites

Make sure the following are installed:

1. Java Development Kit (JDK 17).
2. Eclipse IDE.
3. Apache Maven.
4. Google Chrome browser.
5. TestNG plugin for Eclipse.

### Steps to Execute

1. Clone the repository:

   ```bash
   git clone https://github.com/EshitaKolay/BloomNotes-SeleniumTesting-Sprint-II.git
   ```

2. Open Eclipse IDE.

3. Import the project as an existing Maven project.

4. Allow Maven to download the required dependencies.

5. Open `test.xml`.

6. Right-click on the file.

7. Select **Run As → TestNG Suite**.

8. Check the execution results in the Eclipse Console and TestNG Results window.

---

## 📊 Test Execution Summary

The following results were obtained during the latest test execution.

| Execution Details | Results |
|---|---:|
| Total Test Cases | 10 |
| Passed | 8 |
| Failed | 2 |
| Skipped | 0 |
| Pass Percentage | 80% |

**Execution Status:** 8 test cases passed successfully, while 2 test cases require further investigation.

The execution was performed using TestNG version 7.10.2.

---

## 🐞 Bug Tracking

Test execution results are reviewed to identify unexpected application behavior and automation failures.

Bug reports and test reports are maintained separately to document:

- Test case ID
- Bug description
- Expected result
- Actual result
- Status
- Remarks

---

## 🎯 Project Objectives

- To understand web application automation testing.
- To implement Selenium WebDriver using Java.
- To gain practical experience with TestNG annotations and assertions.
- To automate CRUD operations on folders and notes.
- To understand explicit waits and XPath locators.
- To execute and analyze automated test results.
- To prepare test reports and bug reports.

---

## 👩‍💻 Author

**Eshita Subrata Kolay**

B.Sc. Information Technology

**GitHub:** [EshitaKolay](https://github.com/EshitaKolay)

---

*Project: BloomNotes Selenium Automation Testing – Sprint II*
