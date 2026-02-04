package SeleniumScripts;

import java.io.File;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TestCase1 {

public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.com/");
		String title = driver.getTitle();
//		System.out.println(title);
//		List<WebElement> wb = driver.findElements(By.tagName("div"));
//		System.out.println(wb.size());
//		//Set<String> windows =  driver.getWindowHandles();
//		//Iterator<String> it = wi	}
//		 //Alert a = driver.switchTo().alert();
//		 //TakesScreenshot ts = (TakesScreenshot)driver ;
//		//File src =  ts.getScreenshotAs(OutputType.FILE);
//		//File dest = new File("");
//		Actions a = new Actions(driver);
//	     a.moveToElement(null).build().perform();
//	     a.moveToElement(null).click().keyDown(Keys.SHIFT).build().perform();
		    
//            Set<String> windows = driver.getWindowHandles();
//            Iterator<String> it = windows.iterator();
//            String ParentId = it.next();
//            System.out.println(ParentId);
//            String ChildId = it.next();
//            driver.switchTo().frame(ChildId);
		
		TakesScreenshot ts = (TakesScreenshot)driver ;
		File src  = ts.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src , newFile());
		
	          
	        
	    }
	
	
}
