package com.bhicmspkg.TestBase;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;

import java.util.Properties;

import java.util.concurrent.TimeUnit;
import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.edge.EdgeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Helper.WaitHelper;

public class TestBase {
	private final Logger log = LoggerHelper.getLogger(TestBase.class);
	File properties;
	FileInputStream fin;
	protected Properties pr;
	protected static WebDriver driver;
	ExtentSparkReporter htmlreport;
	ExtentReports extreport;
	ExtentTest test;
	WaitHelper waitHelper ;
	public File folder;
	

	
	
	@BeforeClass
	//=======@Parameters("browser")//-----------------------
	public void Launchbrowser() throws IOException//(String browser)
	{
		LoadProperties();
		Config co=new Config(pr);
		 GetBrowser(co.Getbrowser());
		// GetBrowser(browser);
		 log.info("-----------Browser is launching---------");
		 log.info("-----------URL is getting---------");
		 	
		 driver.get(co.Geturl());
		 MAximizewindow();
		// driver.manage().timeouts().implicitlyWait(40, TimeUnit.SECONDS);
		    waitHelper = new WaitHelper(driver);
			waitHelper.setImplicitWait(co.getImplicitWait(), TimeUnit.SECONDS);
			waitHelper.setPageLoadTimeout(co.getPageLoadTimeOut(), TimeUnit.SECONDS);
		// co.getImplicitwait();
		 log.info("-----------Application is loaded----------------");
	}
public String getScreenShotbase64() throws IOException{
		
		/*if(imageName.equals("")){
		imageName = "blank";
		}*/
		String base64code = ((TakesScreenshot)driver).getScreenshotAs(OutputType.BASE64);
		String imagelocation = System.getProperty("user.dir")+"/Screenshots/";
		Calendar calendar = Calendar.getInstance();
		SimpleDateFormat formater = new SimpleDateFormat("dd_MM_yyyy_hh_mm_ss");
		String actualImageName = imagelocation+base64code+"_"+formater.format(calendar.getTime())+".png";
		File destFile = new File(actualImageName);
		
		//FileUtils.copyFile(base64code, destFile);
		return actualImageName;
	}
public String getScreenShot(String imageName) throws IOException{
		
		if(imageName.equals("")){
		imageName = "blank";
		}
		File image = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String imagelocation = System.getProperty("user.dir")+"/Screenshots/";
		Calendar calendar = Calendar.getInstance();
		SimpleDateFormat formater = new SimpleDateFormat("dd_MM_yyyy_hh_mm_ss");
		String actualImageName = imagelocation+imageName+"_"+formater.format(calendar.getTime())+".png";
		File destFile = new File(actualImageName);
		
		FileUtils.copyFile(image, destFile);
		return actualImageName;
	}
	
	public void captureScreen(WebDriver driver, String tname) throws IOException {
		getScreenShot(tname);
		/*
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File target = new File(System.getProperty("user.dir")+"/Screenshots/" + tname + ".png");
		FileUtils.copyFile(source, target);
		System.out.println("Screenshot taken");*/
	}
	/*@BeforeTest
	public void setupreport()
	{
		 htmlreport=new ExtentHtmlReporter(System.getProperty("user.dir")+"\\src\\main\\java\\com\\bhiawpkg\\Reports");
		htmlreport.config().setReportName("Automation Test Report_BHIAWM");
		htmlreport.config().setDocumentTitle("BHIAccounts&WarehouseManagement");
		htmlreport.config().setTheme(Theme.DARK);
		 extreport=new ExtentReports();
		extreport.attachReporter(htmlreport);
		extreport.setSystemInfo("Location", "Localhost");
		extreport.setSystemInfo("Platform", "Windows");
		extreport.setSystemInfo("Browser", "Chrome");
		extreport.setSystemInfo("TesterName", "Divya");
	}
	@AfterTest
	public void Aftertest()
	{
		extreport.flush();
	}*/
 /* @Test
  public void f() throws IOException {
	  TestBase test=new TestBase();
	  test.LoadProperties();
	  System.out.println("URL is"+test.pr.getProperty("URL"));
  }*/
	public void MAximizewindow()
	{
		driver.manage().window().maximize();
	}
  public void LoadProperties() throws IOException
  {
	  String log4jConfPath = "./Resources/log4j.properties";
		PropertyConfigurator.configure(log4jConfPath); 
	  properties=new File(System.getProperty("user.dir")+"\\src\\main\\java\\com\\bhicmspkg\\Properties\\common.properties");
	  fin=new FileInputStream(properties);
	  pr=new Properties();
	  pr.load(fin);
  }
  public void GetBrowser(String browser)
  {
	  /*
	  folder=new File(UUID.randomUUID().toString());
		folder.mkdir();
		//WebDriverManager.chromedriver().setup();
		ChromeOptions options=new ChromeOptions();
		Map<String, Object>prefs=new HashMap<String,Object>();
		prefs.put("profile.default_content_settings.popups", 0);
		prefs.put("download.default_directory", folder.getAbsolutePath());
		options.setExperimentalOption("prefs", prefs);
		*/
		//DesiredCapabilities cap=DesiredCapabilities.chrome();
		//cap.setCapability(ChromeOptions.CAPABILITY, options);
		if(System.getProperty("os.name").contains("Window")){
	  if(browser.equalsIgnoreCase("chrome"))
	  {
		  
		  //System.setProperty("webdriver.chrome.driver",System.getProperty("user.dir")+ "\\Drivers\\chromedriver.exe");
		  driver=new ChromeDriver();
		  //driver=new ChromeDriver(cap);
	  }else if(browser.equalsIgnoreCase("edge"))
	  {
		  System.setProperty("webdriver.edge.driver", System.getProperty("user.dir")+"\\drivers\\msedgedriver.exe");
			driver = new EdgeDriver();
	  }
	  
		}
  }
  
  public WebElement waitForElement1(WebDriver driver,Duration ofSeconds,WebElement element){
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		return wait.until(ExpectedConditions.elementToBeClickable(element));
	}
  public WebElement waitForElement(WebDriver driver,Duration i,WebElement element){
		WebDriverWait wait = new WebDriverWait(driver, i);
		return wait.until(ExpectedConditions.elementToBeClickable(element));
	}
  public boolean waitForElementTobeselect(WebDriver driver,Duration i,WebElement element){
		WebDriverWait wait = new WebDriverWait(driver, i);
		return wait.until(ExpectedConditions.elementToBeSelected(element));
	}
  public static WebElement waitForElementToBeClickable(WebDriver driver, WebElement locator, Duration timeout) {
      WebDriverWait wait = new WebDriverWait(driver, timeout);
      return wait.until(ExpectedConditions.elementToBeClickable(locator));
  }
	/*
	@SuppressWarnings("deprecation")//WebElement element
	public WebElement waitForElementWithPollingInterval(WebDriver driver,long time,WebElement element){
		WebDriverWait wait = new WebDriverWait(driver, time);
		wait.pollingEvery(5, TimeUnit.SECONDS);
		wait.ignoring(NoSuchElementException.class);
		return wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	*/
	public void impliciteWait(long time){
		driver.manage().timeouts().implicitlyWait(time, TimeUnit.SECONDS);
	}

@AfterClass
public void teardown()
{
/*	
	for(File file:folder.listFiles())
    {
  	  file.delete();
    }
    folder.delete();
   */
   driver.quit();
}
}
