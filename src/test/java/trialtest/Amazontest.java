package trialtest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.bhicmspkg.Helper.WaitHelper;
import com.bhicmspkg.TestBase.TestBase;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Amazontest extends TestBase{
  @Test
  public void Amazon() {
	  WebDriverManager.chromedriver().setup();
	  WebDriver driver= new ChromeDriver();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
	  driver.get("https://www.amazon.in/");
	  driver.manage().window().maximize();
	  driver.manage().deleteAllCookies();
	  WaitHelper waithelp=new WaitHelper(driver) ;
	  WebElement elem=driver.findElement(By.xpath("//li//div//a[contains(normalize-space(text()), 'New Releases')]"));
	  waithelp. waitForElement(driver, Duration.ofSeconds(40),elem);
	  driver.findElement(By.xpath("//li//div//a[contains(normalize-space(text()), 'New Releases')]")).click();
	  String Acttext=driver.findElement(By.xpath("//div//h1[contains(normalize-space(text()), 'Amazon Hot New Releases')]")).getText();
	  String Expectedtext="Amazon Hot New Releases";
	  Assert.assertEquals(Acttext, Expectedtext);
	  driver.close();
	  
  }
}
