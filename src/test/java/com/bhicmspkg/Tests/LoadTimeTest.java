package com.bhicmspkg.Tests;

import java.awt.Robot;
import java.io.IOException;
import java.text.DecimalFormat;

import org.apache.log4j.Logger;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.DailyExpensePage;
import com.bhicmspkg.Pages.DayBookPage;
import com.bhicmspkg.Pages.HomePage;
import com.bhicmspkg.Pages.LabourReportPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.ProjectcreationPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.ReportDownloadPage;
import com.bhicmspkg.Pages.SalesPage;
import com.bhicmspkg.Pages.SubcontractorPage;
import com.bhicmspkg.Pages.VendorPage;
import com.bhicmspkg.Pages.WarehousePage;
import com.bhicmspkg.TestBase.TestBase;
import com.bhicmspkg.Utility.XLUTILS;

public class LoadTimeTest extends TestBase{
	 Masterpage mstr;
	 DayBookPage daybookpge;
	 HomePage homepage;
	 SalesPage salespge;
	 CompanyPage cmpnypge;
	 PurchasePage puchpge;
	 JavascriptHelper js;
	 VendorPage vndrpage;
	 SubcontractorPage subcntr;
	 ProjectcreationPage pjtpge;
	 WharehouseTest_pmwbwrwd whtst;
	 DailyExpensePage dailyexppge;
	 PurchasePage purchpge;
	 WarehousePage warehoupge;
	 LabourReportPage lbrrptpge;
	 VendorPage vendorpge;
	 SubcontractorPage subcntrpge;
	 Masterpage mstrpge;
	 ReportDownloadPage rptpage;
	 Robot robo;
	Config con;
	 PurchaseTest puchtest;
		private static Logger log=LoggerHelper.getLogger(UIMenuTest.class);
		
@BeforeClass
		  public void Login() throws InterruptedException, IOException {
			  LoginPage bhilogin=new LoginPage(driver);
			  Config con=new Config(pr);
			  bhilogin.Login(con.Getusername(), con.Getpassword());
			  bhilogin.clickloginbtn();
			  impliciteWait(40);
			  log.info("--------Login is doing------------");
			  
			 boolean status=bhilogin.verifysuccessfull();
			  	  if(status==true){
					Assert.assertTrue(true);
					impliciteWait(30);
					log.info("==============login is sucessful=========================");
					
				}
				else{
					captureScreen(driver,"loginTest");
					 // Assert.assertTrue(false);
					Assert.assertTrue(false, "==============login is not sucessful=========================");
				}
	 }
@Test(dataProvider = "LoadTime",priority = 1)
public void Createworktype(String URL,String loadtime) throws IOException

{
	 con=new Config(pr);
	 long startTime = System.currentTimeMillis();
	 driver.get(URL);
	 homepage=new HomePage(driver);
	 // Record the start time
       

	 	homepage.clickhomebtn();
	 	 long endTime = System.currentTimeMillis();

	        // Calculate the load time
	        long loadTime = endTime - startTime;
	     // Convert milliseconds to seconds
	        double currentloadtime = loadTime / 1000.0;
	        
	        // Format the time to two decimal places
	        DecimalFormat df = new DecimalFormat("#.00");
	        String formattedTime = df.format(currentloadtime);
	        // Output the load time
	        System.out.println("Home Page load time : " + formattedTime + " milliseconds");
	 	
	 	 	log.info("---------HOME PAGE load time  verified-----------");
	 	
		if(currentloadtime>5)
		{
			log.info("Home Page Took "+loadTime+"  milliseconds to load" );
			Assert.assertTrue(false, "Home Page Took "+loadTime+"  milliseconds to load");
			
		}
		else
		{
			log.info("Home Page Took "+loadTime+"  milliseconds to load");
			Assert.assertTrue(true, "Home Page Took "+loadTime+"  milliseconds to load");
			
		}
	 
}
@DataProvider(name="LoadTime")
public Object[][] getcompanydetails() throws InvalidFormatException, IOException 
{
	  		String path=System.getProperty("user.dir")+ "/src\\test\\java\\com\\bhicmspkg\\Testdata\\AGAGCMS.xlsx.";
	  		log.info("file is getting!!!!!");
	  		int rowcnt=XLUTILS.getrowcount(path, "LoadTime");
	  		int colcnt=XLUTILS.getcellcount(path, "LoadTime",1);
	  		Object [][]Addworktypedetails=new Object[rowcnt][colcnt];
	  		for(int i=1;i<=rowcnt;i++)
		   {
			  for(int j=0;j<colcnt;j++)
			  {
				 Addworktypedetails[i-1][j]=XLUTILS.getCellData(path, "LoadTime", i, j);
			  }
		  }
		  log.info("Excel data is returned");
		  return Addworktypedetails;
}
@AfterMethod
public void Logout(ITestResult result) throws InterruptedException, IOException
{
	 boolean status= homepage.verifysuccessfull();
	  impliciteWait(30);
		log.info("-------Verifying "+result.getName()+ " -------");
		//impliciteWait(30);
		if(status==true)
		{
		log.info("********"+result.getName() +" Details added successfully!!************");
		impliciteWait(30);
		log.info("**********************************************************************************************************");
		Assert.assertTrue(true);
		}
	else
	{
	captureScreen(driver,result.getName());
	Assert.assertTrue(false, "********"+result.getName() +" Details added  failed!!************");
	}
	
		 LogoutPage logout=new LogoutPage(driver);
		  logout.clickusericon();
		  logout.clickLogout();
		  Thread.sleep(2000);
	 
}
}
