package com.bhicmspkg.Tests;

import java.awt.Robot;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.AlertHelper;
import com.bhicmspkg.Helper.Dateselectionhelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.PurchaseItemMasterPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.UpdateDeletePage;
import com.bhicmspkg.Pages.UserPage;
import com.bhicmspkg.Pages.WarehousePage;
import com.bhicmspkg.TestBase.TestBase;

public class TestClass extends TestBase{
	PurchaseItemMasterPage purchasemstr;
	 CompanyPage cmpnypge;
	 Masterpage mstr;
	 Robot robo;
	 LogoutPage logout;
	 Config con;
	 UserPage userpge;
	 PurchasePage puchpge;
	 JavascriptHelper js;
	 WarehousePage whse;
	 UpdateDeletePage updelpge ;
	 Dateselectionhelper dateselect;
	private static Logger logger=LoggerHelper.getLogger(PurchaseTest.class);
	/*------------------------
	 @BeforeMethod
	  public void Login() throws InterruptedException, IOException {
		  LoginPage bhilogin=new LoginPage(driver);
		  Config con=new Config(pr);
		  bhilogin.Login(con.Getusername(), con.Getpassword());
		  bhilogin.clickloginbtn();
		  Thread.sleep(4000);
		  logger.info("--------Login is doing------------");
		  
		 boolean status=bhilogin.verifysuccessfull();
		  	  if(status==true){
				Assert.assertTrue(true);
				Thread.sleep(2000);
				logger.info("==============login is sucessful=========================");
				
			}
			else{
				captureScreen(driver,"loginTest");
				 // Assert.assertTrue(false);
				Assert.assertTrue(false, "==============login is not sucessful=========================");
			}
		  }
	 ----------------*/
	
	 @Test
	 public void PurchaseOrder_Bill() throws InterruptedException, ScriptException
	 {
	 	/*mstr=new Masterpage(driver);
	 	 mstr.clicksettingsmenu();
	 	 Thread.sleep(2000);
	 	 logger.info("----------user click settings-----------");
	 	 cmpnypge=new CompanyPage(driver);
	 	 cmpnypge.clickcompany();
	 	 Thread.sleep(2000);
	 	 
	 	 logger.info("----------user click company-----------");
	 		 
	 	 String cmpnyname=cmpnypge.getlastcmpnyname();
	 	 Thread.sleep(2000);
	 	 whse=new WarehousePage(driver);
	 	 whse.clickwarehousemenu();
	 	 Thread.sleep(2000);
	 	 whse.clickwarehouseoption();
	 	 Thread.sleep(2000);
	 	 
	 	String whsename=whse.getwarehousename();
	 	Thread.sleep(2000);
	 	con=new Config(pr);
	 	whse.whassignee(con.Getcompanyusername());
	 	
	 	
	 	puchpge=new PurchasePage(driver);
	 	 puchpge.clickpurchasemenu();																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																									
	 	 logger.info("------click purchase Menu-----------");
	 	 puchpge.clickpurchaseorders();
	 	 Thread.sleep(2000);
	 	 logger.info("------click purchase Orders--------------------------");
	 	String editpno=Getlastcreatedpuno();
	 	Thread.sleep(2000);
	 	try
	 	{
	 	if(puchpge.Getposavedstatus().equals("Saved"))
	 	{
	 		puchpge.clickpurchasemenu();																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																									
	 		 logger.info("------click purchase Menu-----------");
	 		 puchpge.clickpurchasebill();
	 		 logger.info("------click purchase Bill--------------------------");
	 		 puchpge.clickaddbill();
	 		 Thread.sleep(2000);
	 		 logger.info("-----click add bill-----------------");
	 		 puchpge.clickselcmpnybill();
	 		 logger.info("-------select company-----------");
	 		 puchpge.typevalue(cmpnyname);
	 		// puchpge.typeselcmpny(cmpnyname);
	 		 Thread.sleep(2000);
	 		 puchpge.clickpubill();
	 		 puchpge.typevalue(editpno);
	 		 Thread.sleep(2000);
	 		 String bilno="billno"+RandomStringUtils.randomNumeric(2);
	 		 puchpge.typebillno(bilno);
	 		 Thread.sleep(2000);
	 		 puchpge.clickselwarehouse();
	 		 puchpge.typevalue(whsename);
	 		 Thread.sleep(2000);
	 		 js=new JavascriptHelper(driver);
	 		 js.scrollDownByPixel();
	 		 Thread.sleep(2000);
	 		 puchpge.typequantity("1");
	 		 Thread.sleep(2000);
	 		 puchpge.clickpubillcreatebutton();
	 		 Thread.sleep(2000);
	 	}
	 	}
	 catch (Exception e) {
	 str = str. replaceAll("[^a-zA-Z0-9]", " ");
	 	logger.info("--------Status is not saved, so you cannot bill--------");
	 }*/
		 
		 
			   
			    
	/*	 String b1="1,000.00";
		
		String b=b1.replaceAll("[^0-9.]", "");
		
		System.out.println("Value of b is "+b);
		
		// System.out.println("After parsing value is"+Integer.parseInt(b));str.split("[, ?.@]+");
		 String a="500.00";
		 int value1 = (int) Double.parseDouble(a.toString());
		 int value2=(int) Double.parseDouble(b.toString());
		 int result=value2-value1;
		 System.out.println("Result is "+result);*/
		 //String [] b1=a.split("[.]");
		 //for (String value : b1)
			// System.out.println(Integer.parseInt(value));
	          //  System.out.println(value);
		 //System.out.println(b1);
		 //int a1=b1;
		 //int c=b1-a1;
		 
		 con=new Config(pr);
		 String vndrpaymentdate=con.GetVendorpaymentdate();
		 String updatedeleteuer=con.Getusername();
		 String dayfrom=con.Getdayfrom();
		 String dayto=con.Getdayto();
		 String month=con.GetMonth();
		 String Year=con.GetYear();
		  updelpge=new UpdateDeletePage(driver);
	 	  updelpge.clickfromdate();
	 	  dateselect=new Dateselectionhelper(driver);
	 	  dateselect.selectDatewpr(dayfrom,month,Year);
	 	  updelpge.clicktodate();
	 	  dateselect.selectDatewpr(dayto,month,Year);
	 	  updelpge=new UpdateDeletePage(driver);
	 	  updelpge.selectuser(updatedeleteuer);
	 	  updelpge.clickgobutton();
		 
		 
		 
		 
		 LocalDate todaydate=java.time.LocalDate.now();
		 System.out.println("Today date is "+todaydate);
		 String [] Date=todaydate.toString().split("[-]");
		 String year=Date[0].toString();
		 System.out.println("year is "+year);
		// String month=Date[1].toString();
		 System.out.println("month is "+month);
		 String day=Date[2].toString();
		 System.out.println("day is "+day);     
		 System.out.println("Date is "+day+"-"+month+"-"+year); 
	 }

	 	 public String Getlastcreatedpuno()
	 		{
	 			return driver.findElement(By.xpath("//*[@id='fixtable']/tbody[1]/tr/td[2]/div")).getText();
	 		}
	 public String Getlastvendorname() throws InterruptedException
		{
			List<WebElement>vndrlst=driver.findElements(By.xpath("//table[@id='vendortable']//tbody//tr//td[2]"));
			
			Thread.sleep(2000);
			int vndrlstcnt=vndrlst.size();
			WebElement elem=driver.findElement(By.xpath("//table[@id='vendortable']/tbody//tr["+vndrlstcnt+"]//td[2]"));
			String vendorname=elem.getText();
			return vendorname;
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
