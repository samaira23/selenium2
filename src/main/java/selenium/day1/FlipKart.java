package selenium.day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class FlipKart {

    public static void main(String[] args) {
      
        // 2. Open Chrome	
        WebDriver driver = new ChromeDriver();

        // 3. Maximize window
        driver.manage().window().maximize();

        // 4. Open Flipkart
        driver.get("https://www.flipkart.com/");

        // 5. Explicit wait (VERY IMPORTANT for real websites)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 6. Close login popup
//        wait.until(ExpectedConditions
//                .elementToBeClickable(By.xpath("//button[contains(text(),'✕')]")))
//                .click();

        // 7. Find search box and search for iphone
        wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.name("q")))
                .sendKeys("iphone", Keys.ENTER);

        // 8. Print title
        System.out.println("Page Title: " + driver.getTitle());

        // 9. Close browser
        driver.quit();
    }
}
