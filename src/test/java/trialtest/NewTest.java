package trialtest;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.WaitHelper;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.TestBase.TestBase;

public class NewTest extends TestBase{
  @Test
  public void Windowhandling() throws InterruptedException {
	  driver.get("https://scv2.bhistage01.com/");
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	  LoginPage bhilogin=new LoginPage(driver);
	  Config con=new Config(pr);
	  bhilogin.Login(con.Getusername(), con.Getpassword());
	  bhilogin.clickloginbtn();
	  WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(40));
	  wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[@id='sidebarToggle']")));

	  //driver.findElement(By.xpath("//*[@id='sidebarToggle']")).click();
	  driver.findElement(By.xpath("//a[@title='! Pending Bills']")).click();
	  String parentwindow=driver.getWindowHandle();
	  Set<String> windohndles=driver.getWindowHandles();
	  for(String windowid:windohndles)
	  {
		  if (!windowid.equals(parentwindow)) 
		  {
		  driver.switchTo().window(windowid);
		  WebElement elem=driver.findElement(By.xpath("//h3[contains(text(),'Pending Bills')]"));
		  WaitHelper wh=new WaitHelper(driver);
		  wh.waitForElementvisible(driver, elem, Duration.ofSeconds(40));
		  String text=driver.findElement(By.xpath("//h3[contains(text(),'Pending Bills')]")).getText();
		  System.out.println("Text found: " + text);
		  }
	  }
	  
	  
	  
	  
  }
}
