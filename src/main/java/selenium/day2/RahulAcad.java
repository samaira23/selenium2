package selenium.day2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RahulAcad {
	  public static void main(String[] args) {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	        
	        driver.get("https://rahulshettyacademy.com/angularpractice/");
	        
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name")))
            .sendKeys("Admin");
	        

	        // 2. Name locator
	        driver.findElement(By.name("email")).sendKeys("samaira@test.com");
	        try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

	        // 3. CSS Selector
	        driver.findElement(By.cssSelector("input[type='password']")).sendKeys("Test@123");
	        try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

	        // 4. Class Name
	        driver.findElement(By.className("form-check-input")).click();
	        try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	        
	        WebElement genderDropdown = driver.findElement(By.tagName("select"));
	        Select gender = new Select(genderDropdown);
	        gender.selectByVisibleText("Female");
	        try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

	        // 6. XPath (Radio button - Student)
	        driver.findElement(By.name("inlineRadioOptions")).click();
	        try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

	        // 7. CSS Selector (Date of Birth)
	        driver.findElement(By.cssSelector("input[type='date']")).sendKeys("2002-05-15");
	        try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

	        // 8. XPath (Submit button)
	        driver.findElement(By.xpath("//input[@value='Submit']")).click();
	        try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	        
	        driver.quit();
	  }
	        

	        
}
