package com.bhicmspkg.Utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.TestListenerAdapter;
import org.testng.log4testng.Logger;

import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Helper.WaitHelper;
import com.bhicmspkg.TestBase.TestBase;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;


public class Reporting extends TestListenerAdapter{
	//public class Reporting extends TestListenerAdapter{
	
	private final org.apache.log4j.Logger log = LoggerHelper.getLogger(TestBase.class);
	File properties;
	FileInputStream fin;
	protected Properties pr;
	protected static WebDriver driver;
	ExtentSparkReporter htmlreport;
	ExtentReports extreport;
	ExtentTest extent;
	WaitHelper waitHelper ;
	public File folder;
	TestBase baseclass;
	//com.bhicmspkg.TestBase.TestBase baseclass;
	public void onStart(ITestContext testContext)
	{
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());//time stamp
		String Reportname="Test-Report-CostmsPMS  "+timeStamp+".html";
		
		htmlreport=new ExtentSparkReporter(System.getProperty("user.dir")+ "//test-output/"+Reportname);//specify location of the report
		
			try {
				htmlreport.loadXMLConfig(System.getProperty("user.dir")+ "/extent-config.xml");
			} 
			catch (IOException e) {
				
				e.printStackTrace();
			}
			extreport=new ExtentReports();
			extreport.attachReporter(htmlreport);
			extreport.setSystemInfo("Company Name", "Blue Horizon Infotech");
			extreport.setSystemInfo("Application","Cost Management System");
			extreport.setSystemInfo("Host name","localhost");
			extreport.setSystemInfo("Environemnt","QA");
			extreport.setSystemInfo("Tester","DIVYA");
			htmlreport.config().setDocumentTitle("BHI--Cost Management System"); // Title of report
			htmlreport.config().setReportName("CMS -- Functional/UI/LoadTime Test Automation Report"); // name of the report
		
		//htmlReporter.config().setTestViewChartLocation(ChartLocation.TOP); //location of the chart
			htmlreport.config().setTheme(Theme.DARK);
		 
	}
	
	public void onTestSuccess(ITestResult tr)
	{
		extent=extreport.createTest(tr.getName()); // create new entry in th report
		extent.log(Status.PASS,MarkupHelper.createLabel(tr.getName(),ExtentColor.GREEN)); // send the passed information to the report with GREEN color highlighted
		//logger.pass(tr.getName()+"-Passed");
		extent.log(Status.PASS, MarkupHelper.createLabel(tr.getTestName() + " Test Case PASSED", ExtentColor.GREEN));
		extent.pass(tr.getMethod().getMethodName()+ " is Passed ");
		tr.getMethod().getDescription();//--
		//tr.getTestContext();
	}
	public  String getScreenshot1(WebDriver driver,String screenshotname) throws Exception {
		String dateName = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
                //after execution, you could see a folder "FailedTestsScreenshots" under src folder
		String destination = System.getProperty("user.dir") + "/Screenshots/"+screenshotname+dateName+".png";
		File finalDestination = new File(destination);
		FileUtils.copyFile(source, finalDestination);
		return destination;
	}
	public void onTestFailure(ITestResult tr)
	{
		extent=extreport.createTest(tr.getName()); // create new entry in th report
		extent.log(Status.FAIL, MarkupHelper.createLabel(tr.getName(), ExtentColor.RED));
		extent.fail(tr.getMethod().getMethodName()+ " is failed ");
		String screenshotPath=System.getProperty("user.dir")+"/Screenshots/" +tr.getName()+ ".png";
		File f=new File(screenshotPath);	
		
		if(f.exists())
		{
			try {
			//String screenshotpath1=getScreenshot1(driver, tr.getName());
			String screenshotpath1=baseclass.getScreenShot(tr.getName());
			extent.addScreenCaptureFromPath(screenshotpath1);
			extent.fail("Screenshot is below:" + extent.addScreenCaptureFromPath(screenshotpath1));
			//logger.debug(tr.getMethod().getDescription());//--
			} 
		catch (IOException e) 
				{
				e.printStackTrace();
				} 
		}
		
	}
	
public void onTestSkipped(ITestResult tr)
	{
	extent=extreport.createTest(tr.getName()); // create new entry in th report
	extent.log(Status.SKIP,MarkupHelper.createLabel(tr.getName(),ExtentColor.ORANGE));
	extent.fail(tr.getName()+"-skipped");
		//logger.skip(tr.getThrowable());
	}
	
	public void onFinish(ITestContext testContext)
	{
		extreport.flush();
	}
/*public String getScreenShot(String imageName) throws IOException{
		
		if(imageName.equals("")){
		imageName = "blank";
		}
		File image = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String imagelocation = System.getProperty("user.dir")+"\\src\\main\\java\\com\\BHI\\Screenshots/";
		Calendar calendar = Calendar.getInstance();
		SimpleDateFormat formater = new SimpleDateFormat("dd_MM_yyyy_hh_mm_ss");
		String actualImageName = imagelocation+imageName+"_"+formater.format(calendar.getTime())+".png";
		File destFile = new File(actualImageName); 
		
		FileUtils.copyFile(image, destFile);
		return actualImageName;
	}*/
public String getScreenShot(String imageName) throws IOException{
		
		if(imageName.equals("")){
		imageName = "blank";
		}
		File image = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String imagelocation = System.getProperty("user.dir")+"\\src\\main\\java\\com\\BHCMS\\Screenshots/";
		Calendar calendar = Calendar.getInstance();
		SimpleDateFormat formater = new SimpleDateFormat("dd_MM_yyyy_hh_mm_ss");
		String actualImageName = imagelocation+imageName+"_"+formater.format(calendar.getTime())+".png";
		File destFile = new File(actualImageName);
		
		FileUtils.copyFile(image, destFile);
		return actualImageName;
	}

}
