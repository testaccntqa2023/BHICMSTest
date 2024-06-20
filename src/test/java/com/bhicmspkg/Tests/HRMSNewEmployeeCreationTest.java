package com.bhicmspkg.Tests;

import java.util.regex.Pattern;
import java.util.concurrent.TimeUnit;
import org.testng.annotations.*;

import com.bhicmspkg.Utility.XLUTILS;

import static org.testng.Assert.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.RandomStringUtils;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

public class HRMSNewEmployeeCreationTest {
  private WebDriver driver;
  private String baseUrl;
  private boolean acceptNextAlert = true;
  private StringBuffer verificationErrors = new StringBuffer();
  private JavascriptExecutor js;
 Robot robo;
  @BeforeMethod()
  public void setUp() throws Exception {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\divya\\OneDrive\\Desktop\\Works\\JMETER\\chromedriver_win32\\chromedriver.exe");
    driver = new ChromeDriver();
   // baseUrl = "http://stagehrmsv2.lykaerp.xyz/index.php?";
    driver.get("http://stagehrmsv2.lykaerp.xyz/index.php?");
    driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);
    js = (JavascriptExecutor) driver;
    driver.findElement(By.xpath("//*[@id='LoginForm_username']")).sendKeys("bhiadmin");
    driver.findElement(By.xpath("//*[@id='LoginForm_password']")).sendKeys("bhipass123");
    driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();
    Thread.sleep(2000);
    driver.manage().window().maximize();
	Thread.sleep(2000);
	robo=new Robot();
	robo.keyPress(KeyEvent.VK_CONTROL);
    robo.keyPress(KeyEvent.VK_MINUS);
    robo.keyPress(KeyEvent.VK_MINUS);
    robo.keyRelease(KeyEvent.VK_CONTROL);
    robo.keyRelease(KeyEvent.VK_MINUS);
    Thread.sleep(2000);
    robo.keyPress(KeyEvent.VK_CONTROL);
    robo.keyPress(KeyEvent.VK_MINUS);
    robo.keyRelease(KeyEvent.VK_CONTROL);
    robo.keyRelease(KeyEvent.VK_MINUS);
    Thread.sleep(2000);
    
  }

  @Test(dataProvider = "NamesDetails")
  public void HRMSNewEmployeeCreationTest(String Name) throws Exception {
   // driver.get("http://stagehrmsv2.lykaerp.xyz/index.php?");
    //ERROR: Caught exception [unknown command []]
	
    //driver.get("http://stagehrmsv2.lykaerp.xyz/index.php?r=employee/default/create");
    driver.findElement(By.linkText("HRMS ⬇")).click();
    driver.findElement(By.linkText("Manage Employees")).click();
   // driver.get("http://stagehrmsv2.lykaerp.xyz/index.php?r=employee/default/index");
    driver.findElement(By.linkText("New Employee")).click();
    //driver.get("http://stagehrmsv2.lykaerp.xyz/index.php?r=employee/default/create");
    driver.findElement(By.id("Employee_salary_type")).click();
    new Select(driver.findElement(By.id("Employee_salary_type"))).selectByVisibleText("MONTHLY SALARY");
    driver.findElement(By.id("Employee_login_access_1")).click();
    Thread.sleep(2000);
    driver.findElement(By.id("Employee_firstname")).sendKeys(Name);
    driver.findElement(By.id("Employee_username")).sendKeys(Name+"@111");
    driver.findElement(By.id("Employee_passwd")).sendKeys(Name+"@111111");
    driver.findElement(By.id("Employee_confirmpasswd")).sendKeys(Name+"@111111");
     driver.findElement(By.id("Employee_email")).sendKeys(Name+"@gmail.com");
    driver.findElement(By.id("Employee_temp_type")).click();
    Thread.sleep(2000);
    new Select(driver.findElement(By.id("Employee_temp_type"))).selectByVisibleText("OFFICE SHIFT");
    driver.findElement(By.id("Employee_setting_template")).click();
    new Select(driver.findElement(By.id("Employee_setting_template"))).selectByVisibleText("OFFICE PUNCH");
    driver.findElement(By.linkText("Official Information")).click();
    driver.findElement(By.id("Employee_statutorydesignation")).click();
    new Select(driver.findElement(By.id("Employee_statutorydesignation"))).selectByVisibleText("MANAGER ADMINISTRATION");
    driver.findElement(By.id("Employee_user_type")).click();
    new Select(driver.findElement(By.id("Employee_user_type"))).selectByVisibleText("Administrator");
    driver.findElement(By.id("Employee_skill_id")).click();
    new Select(driver.findElement(By.id("Employee_skill_id"))).selectByVisibleText("ACCOUNTANT");
    driver.findElement(By.linkText("Personal Information")).click();
    driver.findElement(By.id("Employee_nationality")).click();
    driver.findElement(By.id("Employee_nationality")).clear();
    driver.findElement(By.id("Employee_nationality")).sendKeys("INDIAN");
    Thread.sleep(2000);
    driver.findElement(By.id("Employee_id_proof_type")).click();
    new Select(driver.findElement(By.id("Employee_id_proof_type"))).selectByVisibleText("ADHAAR");
    driver.findElement(By.id("Employee_id_proof_number")).click();
    Thread.sleep(2000);
    driver.findElement(By.id("Employee_id_proof_number")).clear();
    driver.findElement(By.id("Employee_id_proof_number")).sendKeys("234"+RandomStringUtils.randomNumeric(6));
    Thread.sleep(2000);
   
    //driver.findElement(By.id("Employee_personal_number")).sendKeys("8097776787");
    Thread.sleep(2000);
   driver.findElement(By.id("Employee_contact_no1")).sendKeys("8765"+RandomStringUtils.randomNumeric(6));
    //  Thread.sleep(2000);
    driver.findElement(By.linkText("Optional")).click();
    driver.findElement(By.id("Employee_department")).click();
    new Select(driver.findElement(By.id("Employee_department"))).selectByVisibleText("Accounts");
  //  driver.findElement(By.id("system_access_types_1")).click();
  //  driver.findElement(By.id("system_access_types_2")).click();
    driver.findElement(By.id("confirmation_date")).click();
    driver.findElement(By.xpath("//div[@id='ui-datepicker-div']/div/div/select")).click();
    driver.findElement(By.linkText("30")).click();
    driver.findElement(By.id("usersubmit")).click();
    Thread.sleep(2000);
    //driver.get("http://stagehrmsv2.lykaerp.xyz/index.php?r=employee/default/view&id=365");
  }
  @DataProvider(name="NamesDetails")
  public Object[][] getProjectDetails() throws InvalidFormatException, IOException
  {
	  String path="C:\\Users\\divya\\OneDrive\\Desktop\\Namesdata.xlsx";
	  //logger.info("file is getting!!!!!");
		  int rowcnt=XLUTILS.getrowcount(path, "Sheet1");
		  int colcnt=XLUTILS.getcellcount(path, "Sheet1",1);
		  Object [][]Projectdetails=new Object[rowcnt][colcnt];
		  for(int i=1;i<=rowcnt;i++)
		   {
			  int j=0;
			 // for(int j=0;j<=i;)
			  //{
				  Projectdetails[i-1][j]=XLUTILS.getCellData(path, "Sheet1", i, j);
			  //}
		  }
		 // loger.info("Excel data is returned");
		  return Projectdetails;
  }


  @AfterClass(alwaysRun = true)
  public void tearDown() throws Exception {
    driver.quit();
    String verificationErrorString = verificationErrors.toString();
    if (!"".equals(verificationErrorString)) {
      fail(verificationErrorString);
    }
  }

  @AfterMethod
  public void logout() throws InterruptedException
  {
	  driver.findElement(By.xpath("//a[contains(text(),'Profile ⬇')]")).click();
    Thread.sleep(2000);
    driver.findElement(By.xpath("//a[contains(text(),'Logout (Admin BHI)')]")).click();
    Thread.sleep(2000);
    driver.close();
   // driver.get("http://stagehrmsv2.lykaerp.xyz/index.php?");
     }

  private boolean isElementPresent(By by) {
    try {
      driver.findElement(by);
      return true;
    } catch (NoSuchElementException e) {
      return false;
    }
  }

  private boolean isAlertPresent() {
    try {
      driver.switchTo().alert();
      return true;
    } catch (NoAlertPresentException e) {
      return false;
    }
  }

  private String closeAlertAndGetItsText() {
    try {
      Alert alert = driver.switchTo().alert();
      String alertText = alert.getText();
      if (acceptNextAlert) {
        alert.accept();
      } else {
        alert.dismiss();
      }
      return alertText;
    } finally {
      acceptNextAlert = true;
    }
  }
}
