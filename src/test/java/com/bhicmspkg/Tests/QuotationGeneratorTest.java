package com.bhicmspkg.Tests;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.IOException;

import org.apache.commons.lang.RandomStringUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.GenericHelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.ClientPage;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.Sales_QuotationGeneratorPage;
import com.bhicmspkg.TestBase.TestBase;

public class QuotationGeneratorTest  extends TestBase{
	 
		private static Logger logger=LoggerHelper.getLogger(Sales_QuotationGeneratorTest.class);
		Config con;
		Masterpage mstrpge;
		Sales_QuotationGeneratorPage sqgpge;
		ClientPage clientpge;
		JavascriptHelper js;
		CompanyPage cmpnypge;
		 @BeforeMethod
			public void Login() throws InterruptedException, IOException 
			{
			  LoginPage bhilogin=new LoginPage(driver);
			   con=new Config(pr);
			  bhilogin.Login(con.Getusername(), con.Getpassword());
			  bhilogin.clickloginbtn();
			  Thread.sleep(4000);
			  logger.info("--------Login is doing------------");
			  boolean status=bhilogin.verifysuccessfull();
			  	  if(status==true){
			  		  Thread.sleep(2000);
					 logger.info("==============login is sucessful=========================");
					Assert.assertTrue(true);
					
				}
				else{
					captureScreen(driver,"loginTest");
					Assert.assertTrue(false, "==============login is not sucessful=========================");
				}
			  }
		 @Test
		 public void AddsalesQuotation() throws InterruptedException, AWTException
		 {
			 mstrpge=new Masterpage(driver);
			 mstrpge.clicksettingsmenu();
			 logger.info("----------user click settings-----------");
			 cmpnypge=new CompanyPage(driver);
			 logger.info("----------user click company-----------");
			  con=new Config(pr);
			  String cmpnyname=con.Getcompanyname();
			  impliciteWait(30);
			  String pjtnme=con.Getactionproject();
			  sqgpge=new Sales_QuotationGeneratorPage(driver);
				sqgpge.clicksalesmenu();
				Thread.sleep(2000);
				 logger.info("--------click sales menu-----------------");
				sqgpge.clickquotationgenerator();
				Thread.sleep(2000);
				 logger.info("--------click Quotation Generator from sales menu-----------------");
				sqgpge.clickaddquotation();
				sqgpge.selcompany(cmpnyname);
				Thread.sleep(2000);
				 logger.info("--------user select the company-----------------");
				Thread.sleep(2000);
				//sqgpge.typeclientname("BHI CLIENT"+RandomStringUtils.randomAlphabetic(2));
				Thread.sleep(2000);
				 logger.info("--------user type the client-----------------");
				sqgpge.typesqaddress("D2R INTERIORS  NO : D2R.17230 ");
				 logger.info("--------user type the address----------------");
				sqgpge.typesqphoneno("7657"+RandomStringUtils.randomNumeric(4));
				Thread.sleep(2000);
				 logger.info("--------user type phone number----------------");
				sqgpge.typesqemail("bhisq"+RandomStringUtils.randomAlphabetic(2)+"@bhi.com");
				Thread.sleep(2000);
				 logger.info("--------user type email-----------------");
				sqgpge.sqdate();
				Thread.sleep(2000);
				 logger.info("--------take today date-----------------");
				 Thread.sleep(2000);
				sqgpge.selsqlocation();    
				Thread.sleep(2000);
				 logger.info("--------select the location-----------------");
				String quotationno=sqgpge.Getqquotationno();
				Thread.sleep(2000);
				System.out.println("New quotation number"+quotationno);
				Sales_QuotationGeneratorPage sqgpge=new Sales_QuotationGeneratorPage(driver);
				//sqgpge.selectcategory(ctgry);
				sqgpge.Typesectionname("A");
				impliciteWait(30);
				sqgpge.Typesubsectionname("First Floor");
				impliciteWait(30);
				sqgpge.clickAdditembutton();
				impliciteWait(30);
				sqgpge.Typeworktypelabel("label1");
				impliciteWait(30);
				sqgpge.selqutwrktypemstrcatgry("Stands");
				impliciteWait(30);
				sqgpge.selwrktypmstrctgryunit("nos");
				impliciteWait(30);
				JavascriptHelper js =new JavascriptHelper(driver);
				js.scrollDownByPixel();
				Thread.sleep(2000);
				sqgpge.Typeitemname0("Multiwood");
				impliciteWait(30);
				sqgpge.selworktypelabel0("TV stand");
				impliciteWait(30);
				sqgpge.selworktypeunit0("nos");
				impliciteWait(30);
				sqgpge.Typeitemlength0(10);
				impliciteWait(30);
				sqgpge.Typeitemwidth0(12);
				impliciteWait(30);
				sqgpge.Typeitemqty(2);
				impliciteWait(30);
				sqgpge.Typeitemqtyinnos(3);
				impliciteWait(30);
				/*
				 * GenericHelper genh=new GenericHelper(); Robot robo=new Robot();
				 * robo.keyPress(KeyEvent.VK_ENTER); robo.keyRelease(KeyEvent.VK_ENTER);
				 */
				//driver.findElement(By.xpath("//*[@id='qitem_table']//tfoot//tr//th//button[contains(text(),'Save')]")).click();
				sqgpge.clickitmosavebtn();
				Thread.sleep(2000);
			  
		 }
		 
		 
		 @AfterMethod
		  public void Logout() throws InterruptedException
		  {
			  LogoutPage logout=new LogoutPage(driver);
			  logout.clickusericon();
			  logout.clickLogout();
			  Thread.sleep(2000);
		  }
}
