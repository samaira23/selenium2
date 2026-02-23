package selenium.day2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DropDown {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // 1. Open OrangeHRM
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        // 2. Login
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")))
            .sendKeys("Admin");

        driver.findElement(By.name("password"))
              .sendKeys("admin123");

        driver.findElement(By.xpath("//button[@type='submit']")).click();

        // 3. Click Admin menu
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Admin']"))).click();

        // 4. Click Add button
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='Add']"))).click();

        // 5. Select User Role = Admin
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//div[contains(@class,'oxd-select-text')])[1]"))).click();

        driver.findElement(By.xpath("//span[text()='Admin']")).click();

        // 6. Enter Employee Name
        driver.findElement(By.cssSelector("input[placeholder='Type for hints...']"))
        .sendKeys("Paul Collings");

        try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} // wait for suggestions
        driver.findElement(By.xpath("//span[text()='Paul Collings']")).click();

        // 7. Select Status = Enabled
        driver.findElement(By.xpath("(//div[contains(@class,'oxd-select-text')])[2]")).click();
        driver.findElement(By.xpath("//span[text()='Enabled']")).click();

        // 8. Username
        String newUser = "admin" + System.currentTimeMillis();
        driver.findElements(By.tagName("input")).get(3).sendKeys(newUser);
        // 9. Password
        driver.findElements(By.cssSelector("input[type='password']")).get(0)
        .sendKeys("Admin@123");

        driver.findElement(By.xpath("(//input[@type='password'])[2]"))
              .sendKeys("Admin@123");

        // 10. Save
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        // 11. Validation (simple)
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(text(),'Successfully Saved')]")));

        System.out.println("Admin user created: " + newUser);

        driver.quit();
    }
}
