package trialtest;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.bhicmspkg.Helper.WaitHelper;
import com.bhicmspkg.TestBase.TestBase;

public class WindohandlingTest extends TestBase {
  @Test
  public void Windowhandling() {
	  driver.get("https://netbanking.hdfcbank.com/");
	  WebElement elem=driver.findElement(By.xpath("//table//tbody//tr//td//div//span//a[contains(text(),'Credit Card only? Login here')]"));
	  WaitHelper wait=new WaitHelper(driver);
	  wait.waitForElementvisible(driver, elem, Duration.ofSeconds(30));
	  elem.click();
	  Set<String> windows=driver.getWindowHandles();
	  Iterator<String>windowid=windows.iterator();
	  while(windowid.hasNext())
	  {
		  String firstwindow=windowid.next();
		  String secondwindow=windowid.next();
		  driver.switchTo().window(secondwindow);
		  driver.findElement(By.xpath("//*[@id='openMarketUID']")).sendKeys("test");
	  }
	  
	  
  }
}
