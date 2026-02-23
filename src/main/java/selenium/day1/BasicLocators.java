package selenium.day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasicLocators {

    public static void main(String[] args) {

        // If Selenium Manager doesn't work, uncomment this:
        // System.setProperty("webdriver.chrome.driver", "C:\\drivers\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        // Username
        wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.name("username")))
                .sendKeys("Admin");

        // Password
        driver.findElement(By.name("password"))
              .sendKeys("admin123");

        // Login button (correct locator)
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        
        try {
			Thread.sleep(3);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        // Admin Menu - XPath contains text
        String adminXpath = "//span[text()='PIM')]";
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(adminXpath))).click();

        // Add Button - XPath with text
        driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();

        // ================= ADD USER FORM =================

        // User Role dropdown - XPath (index)
        driver.findElement(By.xpath("(//div[contains(@class,'oxd-select-text')])[1]")).click();
        driver.findElement(By.xpath("//span[text()='Admin']")).click();

        // Employee Name - XPath contains placeholder
        driver.findElement(By.xpath("//input[contains(@placeholder,'Type')]"))
              .sendKeys("Paul");

        try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} // wait for auto-suggestion
        driver.findElement(By.xpath("//span[contains(text(),'Paul')]")).click();

        // Status dropdown - XPath (index)
        driver.findElement(By.xpath("(//div[contains(@class,'oxd-select-text')])[2]")).click();
        driver.findElement(By.xpath("//span[text()='Enabled']")).click();

        // Username - XPath following-sibling
        driver.findElement(By.xpath("//label[text()='Username']/../following-sibling::div/input"))
              .sendKeys("AdminTest12345");

        // Password - XPath (1st password field)
        driver.findElement(By.xpath("(//input[@type='password'])[1]"))
              .sendKeys("Test@1234");

        // Confirm Password - XPath (2nd password field)
        driver.findElement(By.xpath("(//input[@type='password'])[2]"))
              .sendKeys("Test@1234");

        // Save Button - XPath normalize-space
        driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();

        // ================= END =================

        try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        driver.quit();

    }
}
