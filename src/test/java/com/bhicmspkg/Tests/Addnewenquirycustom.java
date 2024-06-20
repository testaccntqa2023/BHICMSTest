package com.bhicmspkg.Tests;

import java.util.regex.Pattern;
import java.util.concurrent.TimeUnit;
import org.testng.annotations.*;

import com.bhicmspkg.Helper.JavascriptHelper;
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
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

public class Addnewenquirycustom 
{
  private WebDriver driver;
  private String baseUrl;
  private boolean acceptNextAlert = true;
  private StringBuffer verificationErrors = new StringBuffer();
  private JavascriptExecutor js;
  Robot robo;

  @BeforeClass(alwaysRun = true)
  public void setUp() throws Exception {
   // System.setProperty("webdriver.chrome.driver", "C:\\Users\\divya\\OneDrive\\Desktop\\Works\\JMETER\\chromedriver_win32\\chromedriver.exe");
    driver = new ChromeDriver();
    baseUrl = "https://classic-crm-custom-field.bhiapp.net/index.php?r=site/login";
   // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    js = (JavascriptExecutor) driver;
    
    driver.get("http://classichomes.bhiapp.net/crm/index.php?");
    Thread.sleep(2000);
    driver.findElement(By.xpath("//*[@id='LoginForm_username']")).sendKeys("classiccrmadmin");
    //driver.findElement(By.id("LoginForm_password")).clear();
    driver.findElement(By.id("LoginForm_password")).sendKeys("Bhi@123");
    driver.findElement(By.name("yt0")).click();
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

  @Test(dataProvider ="NamesDetails")
  public void testAddnewenquirycustom(String EnquiryNames) throws Exception {
    
   // driver.get("https://classic-crm-custom-field.bhiapp.net/index.php?r=site/index");
  //  for(int c=1;c<=10;c++)
   // {
	  //robo=new Robot();
	  
    driver.findElement(By.xpath("//li//a[contains(text(),'Enquiries')]")).click();
    Thread.sleep(2000);
    driver.get("http://classichomes.bhiapp.net/crm/index.php?");
    //driver.findElement(By.name("yt0")).click();
    Thread.sleep(2000);
    driver.findElement(By.xpath("//*[@value='Add Enquiry']")).click();
    Thread.sleep(2000);
    //driver.findElement(By.xpath("//input[@id='CustomEnquiry_client_name']")).click();
    //Thread.sleep(2000);
   // driver.findElement(By.xpath("//input[@id='CustomEnquiry_client_name']")).clear();
    
    driver.findElement(By.xpath("/html/body/div[1]/div/div/div[9]/div/div[2]/div/form/div/div[1]/div[2]/input")).sendKeys(EnquiryNames);
    
    Thread.sleep(2000);
    
    driver.findElement(By.id("CustomEnquiry_email")).sendKeys("pc@gmail.com");
    
    Thread.sleep(2000);
    
    driver.findElement(By.id("CustomEnquiry_telephone")).sendKeys("80678736454");
       new Select(driver.findElement(By.id("CustomEnquiry_location"))).selectByVisibleText("Palakkad");
        new Select(driver.findElement(By.id("CustomEnquiry_project_type"))).selectByVisibleText("GA/TR/VILLA");
      driver.findElement(By.id("CustomEnquiry_company")).sendKeys("delco");
    driver.findElement(By.id("CustomEnquiry_bhk")).sendKeys("4");
    new Select(driver.findElement(By.id("CustomEnquiry_source"))).selectByVisibleText("Google Ad");
       driver.findElement(By.id("CustomEnquiry_budget_min")).sendKeys("400000");
      driver.findElement(By.id("CustomEnquiry_budget_max")).sendKeys("5000000");
       new Select(driver.findElement(By.id("CustomEnquiry_line_of_business_id"))).selectByVisibleText("Interiors");
        new Select(driver.findElement(By.id("project_id"))).selectByVisibleText("Classic homes");
    driver.findElement(By.id("enquiry_active_data")).click();
     driver.findElement(By.id("CustomEnquiry_followup_date")).click();
    driver.findElement(By.xpath("//input[@type='search']")).click();
        driver.findElement(By.id("CustomEnquiry_designer")).sendKeys("STR");
    driver.findElement(By.id("CustomEnquiry_address")).sendKeys("test");
       driver.findElement(By.id("CustomEnquiry_message")).sendKeys("test");
    driver.findElement(By.id("CustomEnquiry_Label1")).sendKeys("phonenumber1");
    driver.findElement(By.xpath("//form[@id='enquiry-form']/div/div[11]/div[2]/div/input")).sendKeys("name1");

    driver.findElement(By.xpath("//form[@id='enquiry-form']/div/div[11]/div[2]/div/input")).sendKeys("name2");
 
    driver.findElement(By.id("CustomEnquiry_Label1o")).sendKeys("name3");

    driver.findElement(By.id("CustomEnquiry_Label1dn")).sendKeys("name4");
    
    driver.findElement(By.id("CustomEnquiry_Label1F5E")).sendKeys("name5");
   
    driver.findElement(By.id("CustomEnquiry_TextarealS2OA")).sendKeys("testarea1");
    
    driver.findElement(By.id("CustomEnquiry_Textarea0LrPw")).sendKeys("textarea2");

    driver.findElement(By.id("CustomEnquiry_TextareanX0mD")).sendKeys("textarea3");
   
    driver.findElement(By.id("CustomEnquiry_Textarea41X1B")).sendKeys("textarea4");
   
    driver.findElement(By.id("CustomEnquiry_TextareaO2ozR")).sendKeys("textare5");

    new Select(driver.findElement(By.id("CustomEnquiry_DropdowngkFto"))).selectByVisibleText("MYR1");
    driver.findElement(By.id("CustomEnquiry_DropdownouYfN")).click();
    new Select(driver.findElement(By.id("CustomEnquiry_DropdownouYfN"))).selectByVisibleText("AED");
   
    new Select(driver.findElement(By.id("CustomEnquiry_DropdownmAIDq"))).selectByVisibleText("AUD");
    
    new Select(driver.findElement(By.id("CustomEnquiry_DropdownHssbE"))).selectByVisibleText("EUR");
  
    new Select(driver.findElement(By.id("CustomEnquiry_DropdownwrauI"))).selectByVisibleText("AED");
    driver.findElement(By.id("CustomEnquiry_RadiobuttonNYFDP_7")).click();
    driver.findElement(By.id("CustomEnquiry_Radiobutton63eUT_0")).click();
    driver.findElement(By.id("CustomEnquiry_RadiobuttondJmBh_1")).click();
    driver.findElement(By.id("CustomEnquiry_RadiobuttongsqCw_5")).click();
    driver.findElement(By.id("CustomEnquiry_RadiobuttonaME5V_3")).click();
    driver.findElement(By.id("CustomEnquiry_CheckboxKjkH0_8")).click();
    driver.findElement(By.id("CustomEnquiry_CheckboxLAFQf_9")).click();
    driver.findElement(By.id("CustomEnquiry_CheckboxtYAVy_11")).click();
    driver.findElement(By.id("CustomEnquiry_Checkbox6SXwL_10")).click();
    driver.findElement(By.id("CustomEnquiry_CheckboxWQOyt_13")).click();
    driver.findElement(By.id("CustomEnquiry_DatedVxKr")).click();
    driver.findElement(By.linkText("23")).click();
    driver.findElement(By.id("CustomEnquiry_DateC931I")).click();
    driver.findElement(By.linkText("24")).click();
    driver.findElement(By.xpath("//form[@id='enquiry-form']/div/div[24]/div[2]/div/label")).click();
    driver.findElement(By.id("CustomEnquiry_DatemPlxM")).click();
    driver.findElement(By.linkText("26")).click();
    driver.findElement(By.id("CustomEnquiry_DateGlVGc")).click();
    driver.findElement(By.linkText("23")).click();
    driver.findElement(By.id("CustomEnquiry_DateKJTci")).click();
    driver.findElement(By.linkText("25")).click();
    new Select(driver.findElement(By.id("CustomEnquiry_Multiselect4fXrb"))).selectByVisibleText("Existing client");
    driver.findElement(By.xpath("//option[@value='Existing client']")).click();
    new Select(driver.findElement(By.id("CustomEnquiry_Multiselect3W5uZ"))).selectByVisibleText("Direct Walk-in");
    driver.findElement(By.xpath("//select[@id='CustomEnquiry_Multiselect3W5uZ']/option[2]")).click();
    new Select(driver.findElement(By.id("CustomEnquiry_Multiselect51H2y"))).selectByVisibleText("BNI");
    driver.findElement(By.xpath("//select[@id='CustomEnquiry_Multiselect51H2y']/option")).click();
    new Select(driver.findElement(By.id("CustomEnquiry_MultiselectAJBis"))).selectByVisibleText("Facebook");
    driver.findElement(By.xpath("//select[@id='CustomEnquiry_MultiselectAJBis']/option[6]")).click();
    new Select(driver.findElement(By.id("CustomEnquiry_MultiselectD7R80"))).selectByVisibleText("Existing client");
    driver.findElement(By.xpath("//select[@id='CustomEnquiry_MultiselectD7R80']/option[4]")).click();
    JavascriptHelper js=new JavascriptHelper(driver);
    js.scrollDownByPixel();
    Thread.sleep(2000);
    driver.findElement(By.xpath("//input[@value='Create']")).click();
    Thread.sleep(3000);
   // driver.findElement(By.linkText("My Profile")).click();
    //Thread.sleep(2000);
    //driver.findElement(By.xpath("//a[contains(text(),'Logout (Concord)')]")).click();
   // Thread.sleep(2000);
   // driver.get("https://classic-crm-custom-field.bhiapp.net/index.php?r=site/login");
    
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
  /*
  @AfterMethod
  public void logout() throws InterruptedException
  {
	  driver.findElement(By.linkText("My Profile")).click();
    Thread.sleep(2000);
    driver.findElement(By.xpath("//a[contains(text(),'Logout (Concord)')]")).click();
    Thread.sleep(2000);
    driver.get("https://classic-crm-custom-field.bhiapp.net/index.php?r=site/login");
     }
 */ 
}

