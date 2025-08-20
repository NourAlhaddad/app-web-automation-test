package org.web.auto.ui;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@Tag("ui")
@DisplayName("Account Web UI Selenium Tests")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class AccountWebUITest {

    private WebDriver driver;
    private WebDriverWait wait;
    private static final String BASE_URL = "http://localhost:8080";
    private static final int SLOW_DELAY_MS = 1500; // 1.5 second delay between actions

    @BeforeAll
    @DisplayName("Setup WebDriver manager")
    static void setupWebDriver() {
        // Automatically download and setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        System.out.println(">>> WebDriver Manager initialized for Chrome");
    }

    @BeforeEach
    @DisplayName("Initialize WebDriver and navigate to home page")
    void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        
        System.out.println(">>> Opening browser and navigating to " + BASE_URL);
        driver.navigate().to(BASE_URL);
        
        // Wait for page to load
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.className("container")));
        slowDown();
    }

    @AfterEach
    @DisplayName("Close WebDriver")
    void tearDown() {
        if (driver != null) {
            System.out.println(">>> Closing browser...");
            driver.quit();
        }
    }

    @Test
    @Order(1)
    @DisplayName("Should verify accounts list page loads correctly")
    void testAccountsListPageLoads() {
        System.out.println(">>> Testing accounts list page load...");
        
        // Verify page header
        WebElement header = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.cssSelector("h1.display-5"))
        );
        
        String headerText = header.getText();
        System.out.println("  - Page header found: " + headerText);
        assertTrue(headerText.contains("Account Management"), "Page should show Account Management header");
        slowDown();
        
        // Verify add account button exists
        WebElement addButton = driver.findElement(By.linkText("➕ Add New Account"));
        assertTrue(addButton.isDisplayed(), "Add Account button should be visible");
        System.out.println("  ✓ Add Account button is visible");
        slowDown();
    }

    @Test
    @Order(2)
    @DisplayName("Should navigate to add account form")
    void testNavigateToAddAccountForm() {
        System.out.println(">>> Testing navigation to add account form...");
        
        // Click Add Account button
        WebElement addButton = wait.until(
            ExpectedConditions.elementToBeClickable(By.linkText("➕ Add New Account"))
        );
        addButton.click();
        slowDown();
        
        // Wait for form page to load
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("accountForm")));
        
        // Verify form title
        WebElement formTitle = driver.findElement(By.cssSelector("h3.card-title"));
        String title = formTitle.getText();
        System.out.println("  - Form title: " + title);
        assertTrue(title.contains("Create New Account"), "Should see Create New Account form");
        
        System.out.println("  ✓ Successfully navigated to add account form");
        slowDown();
    }

    @Test
    @Order(3)
    @DisplayName("Should verify all form fields exist")
    void testFormFieldsExist() {
        System.out.println(">>> Verifying add account form fields...");
        
        // Navigate to add account form
        WebElement addButton = wait.until(
            ExpectedConditions.elementToBeClickable(By.linkText("➕ Add New Account"))
        );
        addButton.click();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("accountForm")));
        slowDown();
        
        // Check all required fields
        assertFieldExists("accountNumber", "Account Number field");
        assertFieldExists("ownerName", "Owner Name field");
        assertFieldExists("accountType", "Account Type field");
        assertFieldExists("balance", "Balance field");
        assertFieldExists("currency", "Currency field");
        assertFieldExists("status", "Status field");
        
        // Check submit button
        WebElement submitButton = driver.findElement(By.id("submitBtn"));
        assertTrue(submitButton.isDisplayed(), "Submit button should exist");
        System.out.println("  ✓ Submit button found");
        slowDown();
    }

    @Test
    @Order(4)
    @DisplayName("Should add 5 accounts via web UI with all fields")
    void testAddMultipleAccountsWithAllFields() {
        System.out.println(">>> Starting UI test: Adding 5 accounts with all fields");
        
        String[][] testAccounts = {
            {"ACC9001", "Selenium Test User 1", "SAVINGS", "1000.00", "USD", "ACTIVE"},
            {"ACC9002", "Selenium Test User 2", "CHECKING", "2500.00", "EUR", "ACTIVE"},
            {"ACC9003", "Selenium Test User 3", "BUSINESS", "5000.00", "USD", "ACTIVE"},
            {"ACC9004", "Selenium Test User 4", "INVESTMENT", "3500.00", "GBP", "ACTIVE"},
            {"ACC9005", "Selenium Test User 5", "STUDENT", "7500.00", "USD", "ACTIVE"}
        };

        for (int i = 0; i < testAccounts.length; i++) {
            System.out.println("\n>>> Adding account " + (i + 1) + " of " + testAccounts.length);
            String[] account = testAccounts[i];
            addAccountViaUI(account[0], account[1], account[2], account[3], account[4], account[5]);
        }
        
        System.out.println("\n>>> All 5 accounts added successfully via UI!");
    }

    private void addAccountViaUI(String accountNumber, String ownerName, String accountType, 
                                  String balance, String currency, String status) {
        try {
            // Navigate to add account form
            WebElement addButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.linkText("➕ Add New Account"))
            );
            addButton.click();
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("accountForm")));
            slowDown();
            
            // Fill Account Number
            System.out.println("  - Entering Account Number: " + accountNumber);
            WebElement accountNumberInput = driver.findElement(By.id("accountNumber"));
            accountNumberInput.clear();
            slowDown();
            accountNumberInput.sendKeys(accountNumber);
            slowDown();
            
            // Fill Owner Name
            System.out.println("  - Entering Owner Name: " + ownerName);
            WebElement ownerNameInput = driver.findElement(By.id("ownerName"));
            ownerNameInput.clear();
            slowDown();
            ownerNameInput.sendKeys(ownerName);
            slowDown();
            
            // Select Account Type
            System.out.println("  - Selecting Account Type: " + accountType);
            WebElement accountTypeSelect = driver.findElement(By.id("accountType"));
            Select typeDropdown = new Select(accountTypeSelect);
            typeDropdown.selectByValue(accountType);
            slowDown();
            
            // Fill Balance
            System.out.println("  - Entering Balance: " + balance);
            WebElement balanceInput = driver.findElement(By.id("balance"));
            balanceInput.clear();
            slowDown();
            balanceInput.sendKeys(balance);
            slowDown();
            
            // Select Currency
            System.out.println("  - Selecting Currency: " + currency);
            WebElement currencySelect = driver.findElement(By.id("currency"));
            Select currencyDropdown = new Select(currencySelect);
            currencyDropdown.selectByValue(currency);
            slowDown();
            
            // Select Status
            System.out.println("  - Selecting Status: " + status);
            WebElement statusSelect = driver.findElement(By.id("status"));
            Select statusDropdown = new Select(statusSelect);
            statusDropdown.selectByValue(status);
            slowDown();
            
            // Click Submit Button
            System.out.println("  - Clicking Submit Button");
            WebElement submitButton = driver.findElement(By.id("submitBtn"));
            slowDown();
            submitButton.click();
            slowDown();
            
            // Wait for redirect back to accounts list
            wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("h1.display-5")));
            slowDown();
            
            System.out.println("  ✓ Account added successfully: " + ownerName + " (" + accountNumber + ")");
            
        } catch (Exception e) {
            System.out.println("  ✗ Error adding account: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to add account: " + ownerName, e);
        }
    }

    /**
     * Helper method to assert that a field exists and is displayed
     */
    private void assertFieldExists(String fieldId, String fieldName) {
        WebElement field = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.id(fieldId))
        );
        assertTrue(field.isDisplayed(), fieldName + " should be visible");
        System.out.println("  ✓ " + fieldName + " found");
        slowDown();
    }

    /**
     * Slow down execution to make UI interactions visible
     */
    private void slowDown() {
        try {
            Thread.sleep(SLOW_DELAY_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
