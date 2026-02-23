package selenium.day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnXpath {
    public static void main(String[] args) throws InterruptedException {
        
        // Setup ChromeDriver
        WebDriver driver = new ChromeDriver();
        
        // Maximize browser window
        driver.manage().window().maximize();
        
        // Launch Facebook
        driver.get("https://www.facebook.com/");
        
        // Locate Email field using XPath and enter email/phone
        WebElement email = driver.findElement(By.xpath("//input[@id='email']"));
        email.sendKeys("your_email");
        
        // Locate Password field using XPath and enter password
        WebElement password = driver.findElement(By.xpath("//input[@id='pass']"));
        password.sendKeys("your_password");
        
        // Locate Login button using XPath and click
        WebElement loginBtn = driver.findElement(By.xpath("//button[@name='login']"));
        loginBtn.click();
        
        // Wait for few seconds to observe
        Thread.sleep(3000);
        
        // Close browser
        driver.quit();
    }
}
