package SeleniumScripts;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;

public class OsfDigital {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      WebDriver driver = new ChromeDriver();
      driver.get("https://www.bonmarche.co.uk/");
      driver.manage().window().maximize();
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
      driver.findElement(By.className("CybotCookiebotDialogBodyButton")).click();
      JavascriptExecutor js = (JavascriptExecutor)driver;
      WebElement subs = driver.findElement(By.id("newsletterSubscriptionEmail"));
      js.executeScript("arguments[0].scrollIntoView(true);",subs);
      //driver.findElement(By.id("newsletterSubscriptionEmail")).click();
      driver.findElement(By.id("newsletterSubscriptionEmail")).sendKeys("shrutichoudhary1111@gmail.com");
      driver.findElement(By.id("newsletterSubscriptionEmail")).sendKeys(Keys.ENTER);
      
      }

}
