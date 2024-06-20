package com.bhicmspkg.Tests;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.text.ParseException;
import java.time.LocalDate;
import java.util.List;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.AlertHelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.DayBookPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.ProjectcreationPage;
import com.bhicmspkg.Pages.PurchaseItemMasterPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.UserPage;
import com.bhicmspkg.Pages.VendorPage;
import com.bhicmspkg.Pages.WarehousePage;
import com.bhicmspkg.TestBase.TestBase;

public class DeletePurchaseBillsandOrdersTest extends TestBase{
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
	 VendorPage vndrpage;
	 LoginPage bhilogin;
	 AlertHelper alert;
	private static Logger logger=LoggerHelper.getLogger(DeletePurchaseBillsandOrdersTest.class);
	
	 @BeforeMethod
	  public void Login() throws InterruptedException, IOException {
		   bhilogin=new LoginPage(driver);
		   con=new Config(pr);
		  bhilogin.Login(con.Getusername(), con.Getpassword());
		  bhilogin.clickloginbtn();
		  impliciteWait(40);
		  logger.info("--------Login is doing------------");
		  
		 boolean status=bhilogin.verifysuccessfull();
		  	  if(status==true){
				
				impliciteWait(30);
				logger.info("==============login is sucessful=========================");
				Assert.assertTrue(true);
			}
			else{
				captureScreen(driver,"loginTest");
				 // Assert.assertTrue(false);
				Assert.assertTrue(false, "==============login is not sucessful=========================");
			}
		  	  
		  }
	 
	 @Test(enabled = false)
	 public void PurchaseOrderDelete() throws InterruptedException, AWTException, ParseException
	 {
		//mstr=new Masterpage(driver);
		 //mstr.clicksettingsmenu();
		/*--
		 logger.info("----------user click settings-----------");
		 cmpnypge=new CompanyPage(driver);
		 logger.info("----------user click company-----------");
		  con=new Config(pr);
		  String cmpnyname=con.Getcompanyname();
		  impliciteWait(30);
		  String pjtnme=con.Getactionproject();
		 impliciteWait(30);
		logger.info("company name "+cmpnyname);
		 logger.info("Project name is "+pjtnme);
		 String Partiallybilledstatus=con.Getpartilallybilledbillstatus();
		 
		 impliciteWait(30);
		  DeletePArtiallybilledstatus(Partiallybilledstatus, cmpnyname, pjtnme);
		  impliciteWait(30);
		  
		  ---*/
		 /*---
		String PonotissuedBillingstatus=con.Getpobillstatus();
		 puchpge=new PurchasePage(driver);
		 puchpge.clickpurchasemenu();
		 impliciteWait(30);
		 logger.info("------click purchase Menu-----------");
		 puchpge.clickpurchaseorders();
		 impliciteWait(30);
		 logger.info("------click purchase Orders--------------------------");
		 puchpge.setpobillstatus(PonotissuedBillingstatus);
		//- DeletePendingtoBilled("Pending to be Billed");
		 //impliciteWait(30);
		puchpge.clickpogobutton();
		 
		 DeletePOnotissued(PonotissuedBillingstatus);
		 //-DeleteFullyPO(billingstatus);
		//- DeletePurchaseOrders5();// for stagev2 Pending to be Billed
		 impliciteWait(30);
		 logger.info("Purchase order and bill deleted successfully!!");
		 ---*/
		 
	 }
	 @Test(enabled = false)
	 public void DeletePArtiallybilledstatus()
	 {
		 cmpnypge=new CompanyPage(driver);
		 logger.info("----------user click company-----------");
		  con=new Config(pr);
		  String cmpnyname=con.Getcompanyname();
		  impliciteWait(30);
		  String pjtnme=con.Getactionproject();
		 impliciteWait(30);
		logger.info("company name "+cmpnyname);
		 logger.info("Project name is "+pjtnme);
		 con=new Config(pr);
		 String Partiallybilledstatus=con.Getpartilallybilledbillstatus();
		 impliciteWait(30);
		 FilterPurchaseorder(Partiallybilledstatus);
		 impliciteWait(30);
		 JavascriptHelper js=new JavascriptHelper(driver);
		 try 
		 {
			 
			 
			 List<WebElement>lstnavelem=driver.findElements(By.xpath("//*[@id='yw2']//li"));
			
			 for(int i=3;i<=lstnavelem.size();i++)
			 {
				 
				 WebElement navelem=driver.findElement(By.xpath("//*[@id='yw2']//li["+i+"]"));
				 navelem.click();
				 List<WebElement>rowlist=driver.findElements(By.xpath("//table[@id='fixtable']//tbody//tr"));
				 
				 for(int j=1;j<=rowlist.size();j++)
				 {
					 WebElement actinelem=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr["+j+"]//td[1]//span"));
					 js.scrollToElemet(actinelem);
					 actinelem.click();
					 driver.findElement(By.xpath("//div[@class='popover-content']//ul//li[3]")).click();
					 driver.findElement(By.xpath("//a[contains(text(),'Delete Bill')]")).click();
					 AlertHelper alert=new AlertHelper(driver);
					 alert.AcceptAlertIfPresent();
					 
				 }
			 }
		 }catch(Exception ex)
		 {
			 List<WebElement>rowlist=driver.findElements(By.xpath("//table[@id='fixtable']//tbody//tr"));
			 
			 for(int j=1;j<=rowlist.size();j++)
			 {
				 WebElement actinelem=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr["+j+"]//td[1]//span"));
				 js.scrollToElemet(actinelem);
				 actinelem.click();
				 driver.findElement(By.xpath("//div[@class='popover-content']//ul//li[3]")).click();
				 driver.findElement(By.xpath("//a[contains(text(),'Delete Bill')]")).click();
				 AlertHelper alert=new AlertHelper(driver);
				 alert.AcceptAlertIfPresent();
				 
			 }
			 logger.info("Data to partially billed status is not exist");
			 Assert.assertTrue(true);
		 }
		 finally {
			
List<WebElement>rowlist=driver.findElements(By.xpath("//table[@id='fixtable']//tbody//tr"));
			 
			 for(int j=1;j<=rowlist.size();j++)
			 {
				  js=new JavascriptHelper(driver);
				 WebElement actinelem=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr["+j+"]//td[1]//span"));
				 //js.executeScript("arguments[0].click();", actinelem);
				 js.scrollToElemet(actinelem);
				 actinelem.click();
				 
				// actinelem.click();JavascriptHelper js=new JavascriptHelper(driver);
					//js.executeScript("arguments[0].click();", elem);
				 driver.findElement(By.xpath("//div[@class='popover-content']//ul//li[3]")).click();
				 driver.findElement(By.xpath("//a[contains(text(),'Delete Bill')]")).click();
				 AlertHelper alert=new AlertHelper(driver);
				 alert.AcceptAlertIfPresent();
				 impliciteWait(30);
				 FilterPurchaseorder(Partiallybilledstatus);
				 impliciteWait(30);
				 
			 }
			 logger.info("Data to partially billed status is not exist");
			 Assert.assertTrue(true);
		}
		 
	 }
	 // public void FilterPurchaseorder(String companyname,String Projectname,String status)
	 public void FilterPurchaseorder(String status)
	 {
		 puchpge=new PurchasePage(driver);
		 puchpge.clickpurchasemenu();
		 impliciteWait(30);
		 logger.info("------click purchase Menu-----------");
		 puchpge.clickpurchaseorders();
		 impliciteWait(30);
		 logger.info("------click purchase Orders--------------------------");
		 /*puchpge.selpowithoutpocmpny(companyname);
		 impliciteWait(30);
		 puchpge.selpuorderpjt(Projectname);
		 impliciteWait(30);
		 */
		 puchpge.setpobillstatus(status);
		 impliciteWait(30);
		 puchpge.clickpogobutton();
	 }
	 @Test(enabled = false)
	 public void DeletePurchaseBills() throws InterruptedException
	 {
		 puchpge=new PurchasePage(driver);
		 puchpge.clickpurchasemenu();
		 Thread.sleep(2000);
		 logger.info("------click purchase Menu-----------");
		// puchpge.clickpurchaseorders();
		 impliciteWait(30);
		 logger.info("------click purchase Orders--------------------------");
		 puchpge.clickpubillmenu();
		 impliciteWait(30);
		 puchpge.clickpubilldelete();
		 impliciteWait(30);
		 Thread.sleep(2000);
	 }
	 
	 @Test(enabled = false)
	 public void DeletePendingToBebilled()
	 {
		 con=new Config(pr);
		 String PendintToBebilledstatus=con.GetPendingtobilledstatus();
		 impliciteWait(30);
		 FilterPurchaseorder(PendintToBebilledstatus);
		 impliciteWait(30);
		 JavascriptHelper js=new JavascriptHelper(driver);
		 try 
		 {
			 
			 
			 List<WebElement>lstnavelem=driver.findElements(By.xpath("//*[@id='yw2']//li"));
			
			 for(int i=3;i<=lstnavelem.size();i++)
			 {
				 
				 WebElement navelem=driver.findElement(By.xpath("//*[@id='yw2']//li["+i+"]"));
				 navelem.click();
				 List<WebElement>rowlist=driver.findElements(By.xpath("//table[@id='fixtable']//tbody//tr"));
				 
				 for(int j=1;j<=rowlist.size();j++)
				 {
					 WebElement actinelem=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr["+j+"]//td[1]//span"));
					 js.scrollToElemet(actinelem);
					 actinelem.click();
					 driver.findElement(By.xpath("//div[@class='popover-content']//ul//li[2]")).click();
					 AlertHelper alert=new AlertHelper(driver);
					 alert.AcceptAlertIfPresent();
					 impliciteWait(30);
					 FilterPurchaseorder(PendintToBebilledstatus);
					 impliciteWait(30);
				 }
			 }
		 }catch(Exception ex)
		 {
			 List<WebElement>rowlist=driver.findElements(By.xpath("//table[@id='fixtable']//tbody//tr"));
			 
			 for(int j=1;j<=rowlist.size();j++)
			 {
				 WebElement actinelem=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr["+j+"]//td[1]//span"));
				 js.scrollToElemet(actinelem);
				 actinelem.click();
				 driver.findElement(By.xpath("//div[@class='popover-content']//ul//li[2]")).click();
				 AlertHelper alert=new AlertHelper(driver);
				 alert.AcceptAlertIfPresent();
				 impliciteWait(30);
				 FilterPurchaseorder(PendintToBebilledstatus);
				 impliciteWait(30);
			 }
			 logger.info("Data to partially billed status is not exist");
			 Assert.assertTrue(true);
		 }
		 finally {
			
List<WebElement>rowlist=driver.findElements(By.xpath("//table[@id='fixtable']//tbody//tr"));
			 
			 for(int j=1;j<=rowlist.size();j++)
			 {
				  js=new JavascriptHelper(driver);
				 WebElement actinelem=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr["+j+"]//td[1]//span"));
				 //js.executeScript("arguments[0].click();", actinelem);
				 js.scrollToElemet(actinelem);
				 actinelem.click();
				 driver.findElement(By.xpath("//div[@class='popover-content']//ul//li[2]")).click();
				 AlertHelper alert=new AlertHelper(driver);
				 alert.AcceptAlertIfPresent();
				 impliciteWait(30);
				 FilterPurchaseorder(PendintToBebilledstatus);
				 impliciteWait(30);
				 
			 }
			 logger.info("Data to partially billed status is not exist");
			 Assert.assertTrue(true);
		}
	 }
	 public void DeletePendingtoBilled1(String billingstatus) throws InterruptedException
	 {
		 puchpge=new PurchasePage(driver);
		 puchpge.clickpurchasemenu();
		 Thread.sleep(2000);
		 logger.info("------click purchase Menu-----------");
		 puchpge.clickpurchaseorders();
		 impliciteWait(30);
		 logger.info("------click purchase Orders--------------------------");
		 puchpge.setpobillstatus(billingstatus);
		 Thread.sleep(2000);
		 puchpge.clickpogobutton();
		 Thread.sleep(2000);
		 List<WebElement> lstpos=driver.findElements(By.xpath("//*[@id='fixtable']//tbody//tr"));
			for(int j=1;j<=lstpos.size();j++)
			{
				 Thread.sleep(2000);
				int cnt=lstpos.size();
				boolean status;
				if(cnt>=0)
				{
					 status=true;
				}
				else {status=false;}
				
					
						WebElement actionelm=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[1]//span"));
						actionelm.click();
						driver.findElement(By.xpath("//tbody/tr/td[1]/div[1]/div[2]/ul[1]/li[2]/button[1]")).click();
						 Thread.sleep(2000);
						 alert=new AlertHelper(driver);
						alert.AcceptAlertIfPresent();
						 Thread.sleep(2000);
						puchpge=new PurchasePage(driver);
						 puchpge.clickpurchasemenu();
						 Thread.sleep(2000);
						 logger.info("------click purchase Menu-----------");
						 puchpge.clickpurchaseorders();
						 impliciteWait(30);
						 logger.info("------click purchase Orders--------------------------");
						 puchpge.setpobillstatus(billingstatus);
						 Thread.sleep(2000);
						 puchpge.clickpogobutton();
						 Thread.sleep(2000);
						 lstpos=driver.findElements(By.xpath("//*[@id='fixtable']//tbody//tr"));
						 Thread.sleep(2000);
			}
	 
	 
} 
	 public void DeletePOnotissued(String billingstatus) throws InterruptedException
	 {try {
		 List<WebElement>pagenavg=driver.findElements(By.xpath("//*[@id='yw2']//li"));
		 for(int i=3;i<=pagenavg.size();i++)
		 {
				WebElement navigelem=driver.findElement(By.xpath("//*[@id='yw2']//li["+i+"]"));
				//js=new JavascriptHelper(driver);
				//js.scrollToElemet(navigelem);
				Thread.sleep(2000);
				navigelem.click();
				Thread.sleep(2000);
				List<WebElement> lstpos=driver.findElements(By.xpath("//*[@id='fixtable']//tbody//tr"));
			for(int j=1;j<=lstpos.size();j++)
			{
				impliciteWait(30);
				int cnt=lstpos.size();
				boolean status;
				if(cnt>=0)
				{
					 status=true;
				}
				else {status=false;}
				try 
				{
					
						WebElement actionelm=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[1]//span"));
						actionelm.click();
						driver.findElement(By.xpath("//tbody/tr/td[1]/div[1]/div[2]/ul[1]/li[2]/button[1]")).click();
						impliciteWait(30);
						//puchpge.clickpodeletebtn();
						impliciteWait(30);
						 alert=new AlertHelper(driver);
						alert.AcceptAlertIfPresent();
						impliciteWait(30);
						puchpge=new PurchasePage(driver);
						 puchpge.clickpurchasemenu();
						 impliciteWait(30);
						 logger.info("------click purchase Menu-----------");
						 puchpge.clickpurchaseorders();
						 impliciteWait(30);
						 logger.info("------click purchase Orders--------------------------");
						 puchpge.setpobillstatus(billingstatus);
						 impliciteWait(30);
						 puchpge.clickpogobutton();
						 impliciteWait(30);
						  navigelem=driver.findElement(By.xpath("//*[@id='yw2']//li["+i+"]"));
							//js.scrollToElemet(navigelem);
							Thread.sleep(2000);
							navigelem.click();
							Thread.sleep(2000);
						}
						catch(Exception ex)
						{
							
						}
			
						}	
			}
	 }
	 finally
	 {
		 List<WebElement> lstpos=driver.findElements(By.xpath("//*[@id='fixtable']//tbody//tr"));
			for(int j=1;j<=lstpos.size();j++)
			{
				 Thread.sleep(2000);
				int cnt=lstpos.size();
				boolean status;
				if(cnt>=0)
				{
					 status=true;
				}
				else {status=false;}
				
					
						WebElement actionelm=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[1]//span"));
						actionelm.click();
						driver.findElement(By.xpath("//tbody/tr/td[1]/div[1]/div[2]/ul[1]/li[2]/button[1]")).click();
						 Thread.sleep(2000);
						 alert=new AlertHelper(driver);
						alert.AcceptAlertIfPresent();
						 Thread.sleep(2000);
						puchpge=new PurchasePage(driver);
						 puchpge.clickpurchasemenu();
						 Thread.sleep(2000);
						 logger.info("------click purchase Menu-----------");
						 puchpge.clickpurchaseorders();
						 impliciteWait(30);
						 logger.info("------click purchase Orders--------------------------");
						 puchpge.setpobillstatus(billingstatus);
						 Thread.sleep(2000);
						 puchpge.clickpogobutton();
						 Thread.sleep(2000);
						 lstpos=driver.findElements(By.xpath("//*[@id='fixtable']//tbody//tr"));
						 Thread.sleep(2000);
						}
	 }
	 }
	 
	 @Test
	 	 public void DeleteFullyPO() throws InterruptedException
	 {
		 cmpnypge=new CompanyPage(driver);
		 logger.info("----------user click company-----------");
		  con=new Config(pr);
		  String cmpnyname=con.Getcompanyname();
		  impliciteWait(30);
		  String pjtnme=con.Getactionproject();
		 impliciteWait(30);
		logger.info("company name "+cmpnyname);
		 logger.info("Project name is "+pjtnme);
		 con=new Config(pr);
		 String Fullybelledstatus=con.GetFullybilledstatus();
		 impliciteWait(30);
		 FilterPurchaseorder(Fullybelledstatus);
		 impliciteWait(30);
		 JavascriptHelper js=new JavascriptHelper(driver);
		
		 List<WebElement>pagenavg=driver.findElements(By.xpath("//*[@id='yw2']//li"));
		 int navgcnt=pagenavg.size()-2;
		 for(int i=3;i<=navgcnt;i++)
		 {
				WebElement navigelem=driver.findElement(By.xpath("//*[@id='yw2']//li["+i+"]"));
				//js=new JavascriptHelper(driver);
				//js.scrollToElemet(navigelem);
				Thread.sleep(2000);
				navigelem.click();
				Thread.sleep(2000);
				List<WebElement> lstpos=driver.findElements(By.xpath("//*[@id='fixtable']//tbody//tr"));
			for(int j=1;j<=lstpos.size();j++)
			{
				impliciteWait(30);
				int cnt=lstpos.size();
				boolean status;
				if(cnt>=0)
				{
					 status=true;
				}
				else {status=false;}
				//while(status==true)
				//{
				try 
				{
				lstpos=driver.findElements(By.xpath("//*[@id='fixtable']//tbody//tr"));
				WebElement actionelm=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr["+j+"]//td[1]//span"));
				 js=new JavascriptHelper(driver);
				 js.scrollToElemet(actionelm);
				 actionelm.click();
				//js.executeScript("arguments[0].click();",actionelm);
				puchpge.clickpopoverviewbills();
				impliciteWait(30);
				//driver.findElement(By.xpath("//div[@class='popover-content']//ul//li[3]")).click();
				//impliciteWait(30);
				puchpge.clickdeletebillbtn();
				impliciteWait(30);
				alert=new AlertHelper(driver);
				alert.AcceptAlertIfPresent();
				impliciteWait(30);
				puchpge=new PurchasePage(driver);
				 puchpge.clickpurchasemenu();
				 impliciteWait(30);
				 logger.info("------click purchase Menu-----------");
				 puchpge.clickpurchaseorders();
				 impliciteWait(30);
				 logger.info("------click purchase Orders--------------------------");
				 puchpge.setpobillstatus(Fullybelledstatus);
				 impliciteWait(30);
				 puchpge.clickpogobutton();
				 impliciteWait(30);
				  navigelem=driver.findElement(By.xpath("//*[@id='yw2']//li["+i+"]"));
					//js.scrollToElemet(navigelem);
					Thread.sleep(2000);
					navigelem.click();
					Thread.sleep(2000);
				}
				catch(Exception ex)
				{
					
				}
			
				
			
			}}	
			
	 }
	 public void DeletePurchaseOrders3(String cmpnme,String pjtnme) throws InterruptedException, AWTException
		{
		 LocalDate tdate=java.time.LocalDate.now();
		 puchpge=new PurchasePage(driver);
			js=new JavascriptHelper(driver);
			List<WebElement> lstpos=driver.findElements(By.xpath("//*[@id='fixtable']//tbody//tr"));
			String billingstatus=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[14]")).getText();
			
			try {
			for(int j=1;j<=lstpos.size();j++)
			{
				AlertHelper alert;
				driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[14]//span")).click();
				puchpge.clickpopoverpoedit();
				impliciteWait(30);
				puchpge.clickdeletebillbtn();
				impliciteWait(30);
				 alert=new AlertHelper(driver);
				alert.AcceptAlertIfPresent();
				impliciteWait(30);
				driver.navigate().to("http://stagev2.agacinteriors.xyz/index.php?r=purchase/admin");
				impliciteWait(30);
				String billingstatus1=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[13]")).getText();
				if(billingstatus1.equals("PO not issued"))
				{
				
					driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[14]//span")).click();
					impliciteWait(30);
					puchpge.clickpodeletebtn();
					impliciteWait(30);
					 alert=new AlertHelper(driver);
					alert.AcceptAlertIfPresent();
					impliciteWait(30);
				}
				puchpge.Getpuorderfilter(cmpnme, pjtnme, tdate);
				 impliciteWait(30);
			}
			}
			catch(Exception ex)
			{
				logger.info("No data exist!!");
			}
			}
	 
	 public void DeletePurchaseOrders4() throws InterruptedException, AWTException
		{
		 LocalDate tdate=java.time.LocalDate.now();
		 puchpge=new PurchasePage(driver);
			js=new JavascriptHelper(driver);
			//while(driver.findElement(By.xpath("//ul[@id='yw2']//li//a[text()='Next >']")).isDisplayed()||!driver.findElement(By.xpath("//ul[@id='yw2']//li//a[text()='Next >']")).isDisplayed())
			List<WebElement> lstpos=driver.findElements(By.xpath("//*[@id='fixtable']//tbody//tr"));
			impliciteWait(30);
			int cnt=lstpos.size();
			boolean status;
			if(cnt>=0)
			{
				 status=true;
			}
			else {status=false;}
			while(status==true)
			{
			try {
			lstpos=driver.findElements(By.xpath("//*[@id='fixtable']//tbody//tr"));
			 cnt=lstpos.size();
			String billingstatus=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[14]")).getText();
			
			for(int j=1;j<=cnt;j++)
			{
				 billingstatus=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[14]")).getText();
				AlertHelper alert;
				/*WebElement actionelm=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[14]//span"));
				JavascriptHelper js=new JavascriptHelper(driver);
				js.executeScript("arguments[0].click();",actionelm);*/
				if(billingstatus.equals("Fully Billed"))
				{
					WebElement actionelm=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[16]//span"));
					JavascriptHelper js=new JavascriptHelper(driver);
					js.executeScript("arguments[0].click();",actionelm);
				puchpge.clickpopoverviewbills();
				impliciteWait(30);
				puchpge.clickdeletebillbtn();
				impliciteWait(30);
				 alert=new AlertHelper(driver);
				alert.AcceptAlertIfPresent();
				impliciteWait(30);
				//driver.navigate().back();
				/*driver.navigate().to("http://stagev2.agacinteriors.xyz/index.php?r=purchase/admin");
				impliciteWait(30);
				con=new Config(pr);
				bhilogin.Login(con.Getusername(), con.Getpassword());
				impliciteWait(30);
				  bhilogin.clickloginbtn();
				  impliciteWait(40);*/
				  puchpge=new PurchasePage(driver);
					 puchpge.clickpurchasemenu();
					 impliciteWait(30);
					 logger.info("------click purchase Menu-----------");
					 puchpge.clickpurchaseorders();
					 impliciteWait(30);
					 logger.info("------click purchase Orders--------------------------");
				}
				String billingstatus1=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[14]")).getText();
				if(billingstatus1.equals("PO not issued"))
				{
					WebElement actionelm=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[16]//span"));
					//JavascriptHelper js=new JavascriptHelper(driver);
					//js.scrollIntoView(actionelm);
					//impliciteWait(30);
					actionelm.click();
					//js.executeScript("arguments[0].click();",actionelm);
					driver.findElement(By.xpath("//tbody/tr/td[16]/div[1]/div[2]/ul[1]/li[2]/button[1]")).click();
					impliciteWait(30);
					//puchpge.clickpodeletebtn();
					impliciteWait(30);
					 alert=new AlertHelper(driver);
					alert.AcceptAlertIfPresent();
					impliciteWait(30);
				
				}
				
				if(j==lstpos.size())
				 {
				 try 
					 {
						 WebElement elem= driver.findElement(By.xpath("//ul[@id='yw2']//li//a[text()='Next >']"));
						 impliciteWait(30);
						 JavascriptHelper js=new JavascriptHelper(driver);
						 js.scrollIntoView(elem);
						 impliciteWait(30);
						 elem.click();
						 impliciteWait(30);
						 driver.navigate().refresh();
							//impliciteWait(30);
						lstpos=driver.findElements(By.xpath("//*[@id='fixtable']//tbody//tr"));
							 cnt=lstpos.size();
							 billingstatus=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[14]")).getText();
							
							for(int i=1;i<=cnt;i++)
							{
								
								/*WebElement actionelm=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[14]//span"));
								JavascriptHelper js=new JavascriptHelper(driver);
								js.executeScript("arguments[0].click();",actionelm);*/
								if(billingstatus.equals("Fully Billed"))
								{
									WebElement actionelm=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[15]//span"));
									 js=new JavascriptHelper(driver);
									js.executeScript("arguments[0].click();",actionelm);
								puchpge.clickpopoverpoedit();
								impliciteWait(30);
								puchpge.clickdeletebillbtn();
								impliciteWait(30);
								 alert=new AlertHelper(driver);
								alert.AcceptAlertIfPresent();
								impliciteWait(30);
								driver.navigate().to("https://costmspms.bhiapp.net/costms/index.php?r=purchase/admin");
								//driver.navigate().to("http://stagev2.agacinteriors.xyz/index.php?r=purchase/admin");
								impliciteWait(30);
								}
								 billingstatus1=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[14]")).getText();
								if(billingstatus1.equals("PO not issued"))
								{
									WebElement actionelm=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[15]//span"));
									 js=new JavascriptHelper(driver);
									js.executeScript("arguments[0].click();",actionelm);
									//driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[14]//span")).click();
									impliciteWait(30);
									puchpge.clickpodeletebtn();
									impliciteWait(30);
									 alert=new AlertHelper(driver);
									alert.AcceptAlertIfPresent();
									impliciteWait(30);
								
								}
							}
					 }
						
					 catch (Exception e) {
							logger.info("no next pagination element exist");
						}
						
					} 
					}}
					
					 catch (Exception e) {
						 bhilogin.Login(con.Getusername(), con.Getpassword());
						  bhilogin.clickloginbtn();
						  impliciteWait(40);
						  puchpge=new PurchasePage(driver);
							 puchpge.clickpurchasemenu();
							 impliciteWait(30);
							 logger.info("------click purchase Menu-----------");
							 puchpge.clickpurchaseorders();
							 impliciteWait(30);
							 logger.info("------click purchase Orders--------------------------");
						//logger.info("no next pagination element exist");
							 impliciteWait(30);
					}
				 } 
			
		}
	 
	 
	 
	 public void DeletePurchaseOrders5() throws InterruptedException, AWTException
		{
		 LocalDate tdate=java.time.LocalDate.now();
		 puchpge=new PurchasePage(driver);
			js=new JavascriptHelper(driver);
			//while(driver.findElement(By.xpath("//ul[@id='yw2']//li//a[text()='Next >']")).isDisplayed()||!driver.findElement(By.xpath("//ul[@id='yw2']//li//a[text()='Next >']")).isDisplayed())
			List<WebElement> lstpos=driver.findElements(By.xpath("//*[@id='fixtable']//tbody//tr"));
			impliciteWait(30);
			int cnt=lstpos.size();
			boolean status;
			if(cnt>=0)
			{
				 status=true;
			}
			else {status=false;}
			while(status==true)
			{
			try {
			lstpos=driver.findElements(By.xpath("//*[@id='fixtable']//tbody//tr"));
			 cnt=lstpos.size();
			//String billingstatus=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr[2]//td[15]")).getText();
			 String billingstatus;
			for(int j=2;j<=cnt;j++)
			{
				 billingstatus=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr["+j+"]//td[15]")).getText();
				AlertHelper alert;
				/*WebElement actionelm=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[14]//span"));
				JavascriptHelper js=new JavascriptHelper(driver);
				js.executeScript("arguments[0].click();",actionelm);*/
				if(billingstatus.equals("Fully Billed"))
				{
					WebElement actionelm=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr["+j+"]//td[1]//span"));
					JavascriptHelper js=new JavascriptHelper(driver);
					js.executeScript("arguments[0].click();",actionelm);
				puchpge.clickpopoverviewbills();
				impliciteWait(30);
				puchpge.clickdeletebillbtn();
				impliciteWait(30);
				 alert=new AlertHelper(driver);
				alert.AcceptAlertIfPresent();
				impliciteWait(30);
				//driver.navigate().back();
				/*driver.navigate().to("http://stagev2.agacinteriors.xyz/index.php?r=purchase/admin");
				impliciteWait(30);
				con=new Config(pr);
				bhilogin.Login(con.Getusername(), con.Getpassword());
				impliciteWait(30);
				  bhilogin.clickloginbtn();
				  impliciteWait(40);*/
				  puchpge=new PurchasePage(driver);
					 puchpge.clickpurchasemenu();
					 impliciteWait(30);
					 logger.info("------click purchase Menu-----------");
					 puchpge.clickpurchaseorders();
					 impliciteWait(30);
					 logger.info("------click purchase Orders--------------------------");
					 puchpge.setpobillstatus(billingstatus);
					 impliciteWait(30);
					 puchpge.clickpogobutton();
					 impliciteWait(30);
				}
				String billingstatus1=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr["+j+"]//td[15]")).getText();
				if(billingstatus1.equals("PO not issued"))
				{
					WebElement actionelm=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[1]//span"));
					actionelm.click();
					driver.findElement(By.xpath("//tbody/tr/td[1]/div[1]/div[2]/ul[1]/li[2]/button[1]")).click();
					impliciteWait(30);
					//puchpge.clickpodeletebtn();
					impliciteWait(30);
					 alert=new AlertHelper(driver);
					alert.AcceptAlertIfPresent();
					impliciteWait(30);
				
				}
				String billingstatus2=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr["+j+"]//td[15]")).getText();
				if(billingstatus2.equals("Partially Billed"))
				{
					WebElement actionelm=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr["+j+"]//td[1]//span"));
					JavascriptHelper js=new JavascriptHelper(driver);
					js.scrollToElemet(actionelm);
					impliciteWait(30);
					actionelm.click();
					driver.findElement(By.xpath("//tbody//tr/td[1]/div[1]/div[2]/ul[1]/li[3]/button")).click();
					//js.executeScript("arguments[0].click();",actionelm);
					driver.findElement(By.xpath("//a[contains(text(),'Delete Bill')]")).click();
					impliciteWait(30);
					//puchpge.clickpodeletebtn();
					impliciteWait(30);
					 alert=new AlertHelper(driver);
					alert.AcceptAlertIfPresent();
					impliciteWait(30);
					
					 puchpge=new PurchasePage(driver);
					 puchpge.clickpurchasemenu();
					 impliciteWait(30);
					 logger.info("------click purchase Menu-----------");
					 puchpge.clickpurchaseorders();
					 impliciteWait(30);
				}
				
				if(j==lstpos.size())
				 {
				 try 
					 {
						 WebElement elem= driver.findElement(By.xpath("//ul[@id='yw2']//li//a[text()='Next >']"));
						 impliciteWait(30);
						 JavascriptHelper js=new JavascriptHelper(driver);
						 js.scrollIntoView(elem);
						 impliciteWait(30);
						 elem.click();
						 impliciteWait(30);
						 driver.navigate().refresh();
							//impliciteWait(30);
						lstpos=driver.findElements(By.xpath("//*[@id='fixtable']//tbody//tr"));
							 cnt=lstpos.size();
							 billingstatus=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[15]")).getText();
							
							for(int i=1;i<=cnt;i++)
							{
								
								/*WebElement actionelm=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[14]//span"));
								JavascriptHelper js=new JavascriptHelper(driver);
								js.executeScript("arguments[0].click();",actionelm);*/
								if(billingstatus.equals("Fully Billed"))
								{
									WebElement actionelm=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr["+j+"]//td[1]//span"));
									 js=new JavascriptHelper(driver);
									js.executeScript("arguments[0].click();",actionelm);
								puchpge.clickpopoverpoedit();
								impliciteWait(30);
								puchpge.clickdeletebillbtn();
								impliciteWait(30);
								 alert=new AlertHelper(driver);
								alert.AcceptAlertIfPresent();
								impliciteWait(30);
								driver.navigate().to("https://costmspms.bhiapp.net/costms/index.php?r=purchase/admin");
								//driver.navigate().to("http://stagev2.agacinteriors.xyz/index.php?r=purchase/admin");
								impliciteWait(30);
								}
								 billingstatus1=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[15]")).getText();
								if(billingstatus1.equals("PO not issued"))
								{
									WebElement actionelm=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[1]//span"));
									 js=new JavascriptHelper(driver);
									js.executeScript("arguments[0].click();",actionelm);
									//driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[14]//span")).click();
									impliciteWait(30);
									puchpge.clickpodeletebtn();
									impliciteWait(30);
									 alert=new AlertHelper(driver);
									alert.AcceptAlertIfPresent();
									impliciteWait(30);
									 puchpge.setpobillstatus(billingstatus);
									 impliciteWait(30);
									 puchpge.clickpogobutton();
									 impliciteWait(30);
								
								}
								//String billingstatus3=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr["+j+"]//td[15]")).getText();
								String billingstatus3=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr["+j+"]//td[15]")).getText();
								if(billingstatus3.equals("Partially Billed"))
								{
									WebElement actionelm=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr["+j+"]//td[1]//span"));
									 js=new JavascriptHelper(driver);
									js.scrollToElemet(actionelm);
									impliciteWait(30);
									actionelm.click();
									driver.findElement(By.xpath("//tbody//tr/td[1]/div[1]/div[2]/ul[1]/li[3]/button")).click();
									//js.executeScript("arguments[0].click();",actionelm);
									driver.findElement(By.xpath("//a[contains(text(),'Delete Bill')]")).click();
									impliciteWait(30);
									//puchpge.clickpodeletebtn();
									impliciteWait(30);
									 alert=new AlertHelper(driver);
									alert.AcceptAlertIfPresent();
									impliciteWait(30);
									 puchpge=new PurchasePage(driver);
									 puchpge.clickpurchasemenu();
									 impliciteWait(30);
									 logger.info("------click purchase Menu-----------");
									 puchpge.clickpurchaseorders();
									 impliciteWait(30);
								}
								
							}
					 }
						
					 catch (Exception e) {
							logger.info("no next pagination element exist");
						}
						
					} 
					}}
					
					 catch (Exception e) {
						 /*
						 con=new Config(pr);
						 bhilogin.Login(con.Getusername(), con.Getpassword());
						  bhilogin.clickloginbtn();
						  impliciteWait(4);
						  puchpge=new PurchasePage(driver);
							 puchpge.clickpurchasemenu();
							 impliciteWait(30);
							 logger.info("------click purchase Menu-----------");
							 puchpge.clickpurchaseorders();
							 impliciteWait(30);
							 logger.info("------click purchase Orders--------------------------");
							 */
						//logger.info("no next pagination element exist");
					}
				 } 
			
		} 
	 
	 
	 
	 
	 
	 
	 
				//puchpge.Getpuorderfilter(cmpnme, pjtnme, tdate);
				// impliciteWait(30);
				/* *
			
			}
			catch(Exception ex)
			{
				logger.info("No data exist!!");
			}
	}
			//}
	 
	 public void DeletePurchaseOrders2(String cmpnme,String pjtnme) throws InterruptedException, AWTException
		{
		 LocalDate tdate=java.time.LocalDate.now();
		 puchpge=new PurchasePage(driver);
			js=new JavascriptHelper(driver);
			try {
				//puchpge.GotoPurchaseOrders();
				//puchpge.Getpuorderfilter(cmpnme, pjtnme, tdate);
				// impliciteWait(30);
			List<WebElement> lstpos=driver.findElements(By.xpath("//*[@id='fixtable']//tbody//tr"));
			for(int j=1;j<=lstpos.size();j++)
			{
				AlertHelper alert;
				puchpge=new PurchasePage(driver);
				puchpge.GotoPurchaseOrders();
				puchpge.Getpuorderfilter(cmpnme, pjtnme, tdate);
				 impliciteWait(30);
				 String billingstatus=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[13]")).getText();
				 String postatus=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[10]")).getText();
							if(billingstatus.equals("Fully Billed"))
							{
								driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[14]//span")).click();
								puchpge.clickpopoverpoedit();
								impliciteWait(30);
								puchpge=new PurchasePage(driver);
								puchpge.GotoPurchaseOrders();
								puchpge.Getpuorderfilter(cmpnme, pjtnme, tdate);
								 impliciteWait(30);
								driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[14]//span")).click();
								puchpge.clickpopoverpoedit();
							puchpge.clickdeletebillbtn();
							impliciteWait(30);
							 alert=new AlertHelper(driver);
							alert.AcceptAlertIfPresent();
							impliciteWait(30);
							//((Navigation) driver).back();
							driver.navigate().to("http://stagev2.agacinteriors.xyz/index.php?r=purchase/admin");
							impliciteWait(30);
							if(billingstatus.equals("PO not issued"))
							{
							
								driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[14]//span")).click();
								impliciteWait(30);
								puchpge.clickpodeletebtn();
								impliciteWait(30);
								 alert=new AlertHelper(driver);
								alert.AcceptAlertIfPresent();
								impliciteWait(30);
							}
							//}
							//else
							if(billingstatus.equals("PO not issued"))
							{
							
								driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[14]//span")).click();
								impliciteWait(30);
								puchpge.clickpodeletebtn();
								impliciteWait(30);
								 alert=new AlertHelper(driver);
								alert.AcceptAlertIfPresent();
								impliciteWait(30);
							}
							//else
							if(postatus.equals("Approval needed"))
							{
							
								driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[14]//span")).click();
								impliciteWait(30);
								puchpge.clickpodeletebtn();
								impliciteWait(30);
							}
							//else
							if(postatus.equals("Saved")||billingstatus.equals("Pending to be Billed"))
							{
								logger.info("Deletion  is not possibile .pending to be billed");
								
							}
							//else
							if(postatus.equals("Draft"))
							{
								
								driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[14]//span")).click();
								impliciteWait(30);
								//clickpopoverpoedit();
								//impliciteWait(30);
								puchpge.clickpodeletebtn();
								impliciteWait(30);
								 alert=new AlertHelper(driver);
								alert.AcceptAlertIfPresent();
								impliciteWait(30);
								driver.navigate().to("http://stagev2.agacinteriors.xyz/index.php?r=purchase/admin");
								impliciteWait(30);
								
							}
							}
							else
							{
							
								driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr//td[14]//span")).click();
								impliciteWait(30);
								puchpge.clickpopoverpoedit();
								impliciteWait(30);
								puchpge.clickdeletebillbtn();
								impliciteWait(30);
								 alert=new AlertHelper(driver);
								alert.AcceptAlertIfPresent();
								impliciteWait(30);
								driver.navigate().to("http://stagev2.agacinteriors.xyz/index.php?r=purchase/admin");
								impliciteWait(30);
								puchpge.clickpoactionmenu();
								impliciteWait(30);
								puchpge.clickpodeletebtn();
								impliciteWait(30);
							}
						
			
			
			}}catch (Exception e) {
				logger.info("Something went wrong! deletion  not possibile");
			}
		}

	 public void DeletePurchaseOrders1(String cmpnme,String pjtnme) throws InterruptedException, AWTException
		{
		 LocalDate tdate=java.time.LocalDate.now();
		 puchpge=new PurchasePage(driver);
			js=new JavascriptHelper(driver);
			try {
				puchpge.GotoPurchaseOrders();
				puchpge.Getpuorderfilter(cmpnme, pjtnme, tdate);
				 impliciteWait(30);
			List<WebElement> lstpos=driver.findElements(By.xpath("//*[@id='fixtable']//tbody//tr"));
			for(int j=1;j<=lstpos.size();j++)
			{
				puchpge=new PurchasePage(driver);
				puchpge.GotoPurchaseOrders();
				puchpge.Getpuorderfilter(cmpnme, pjtnme, tdate);
				 impliciteWait(30);
				 if(j==1||j==lstpos.size())
					{
						int i=1;
						String cmpname=driver.findElement(By.xpath("//*[@id='fixtable']//tbody[1]//tr[1]//td[3]")).getText();
						String pjtname=driver.findElement(By.xpath("//*[@id='fixtable']//tbody[1]//tr[1]//td[4]")).getText();
						String date=driver.findElement(By.xpath("//*[@id='fixtable']//tbody[1]//tr[1]//td[8]")).getText();
						String postatus=driver.findElement(By.xpath("//table[@id='fixtable']//tbody[1]//tr[1]//td[10]")).getText();
						String billingstatus=driver.findElement(By.xpath("//table[@id='fixtable']//tbody[1]//tr[1]//td[13]")).getText();
						
						if(cmpname.equals(cmpnme)&&pjtname.equals(pjtnme))
						{
							
							if(billingstatus.equals("Fully Billed"))
							{
								driver.findElement(By.xpath("//table[@id='fixtable']//tbody[1]//tr[1]//td[14]//span")).click();
								puchpge.clickpopoverpoedit();
								impliciteWait(30);
								puchpge=new PurchasePage(driver);
								puchpge.GotoPurchaseOrders();
								puchpge.Getpuorderfilter(cmpnme, pjtnme, tdate);
								 impliciteWait(30);
								driver.findElement(By.xpath("//table[@id='fixtable']//tbody[1]//tr[1]//td[14]//span")).click();
								puchpge.clickpopoverpoedit();
							puchpge.clickdeletebillbtn();
							impliciteWait(30);
							AlertHelper alert=new AlertHelper(driver);
							alert.AcceptAlertIfPresent();
							impliciteWait(30);
							//((Navigation) driver).back();
							driver.navigate().to("http://stagev2.agacinteriors.xyz/index.php?r=purchase/admin");
							impliciteWait(30);
							puchpge.GotoPurchaseOrders();
							puchpge.Getpuorderfilter(cmpnme, pjtnme, tdate);
							 impliciteWait(30);
							driver.findElement(By.xpath("//table[@id='fixtable']//tbody[1]//tr[1]//td[14]//span")).click();
							puchpge.clickpodeletebtn();
							impliciteWait(30);
							 alert=new AlertHelper(driver);
							alert.AcceptAlertIfPresent();
							impliciteWait(30);
							//i=i-1;
							logger.info("data deleted successfully!!!");
						}
							else if(billingstatus.equals("PO not issued"))
							{
							
								driver.findElement(By.xpath("//table[@id='fixtable']//tbody[1]//tr[1]//td[14]//span")).click();
								impliciteWait(30);
								puchpge.clickpodeletebtn();
								impliciteWait(30);
								AlertHelper alert=new AlertHelper(driver);
								alert.AcceptAlertIfPresent();
								impliciteWait(30);
							}
							else if(postatus.equals("Approval needed"))
							{
							
								driver.findElement(By.xpath("//table[@id='fixtable']//tbody[1]//tr[1]//td[14]//span")).click();
								impliciteWait(30);
								puchpge.clickpodeletebtn();
								impliciteWait(30);
							}
							else if(postatus.equals("Saved")||billingstatus.equals("Pending to be Billed"))
							{
								logger.info("Deletion  is not possibile .pending to be billed");
								
							}
							else if(postatus.equals("Draft"))
							{
								
								driver.findElement(By.xpath("//table[@id='fixtable']//tbody[1]//tr[1]//td[14]//span")).click();
								impliciteWait(30);
								//clickpopoverpoedit();
								//impliciteWait(30);
								puchpge.clickpodeletebtn();
								impliciteWait(30);
								AlertHelper alert=new AlertHelper(driver);
								alert.AcceptAlertIfPresent();
								impliciteWait(30);
								driver.navigate().to("http://stagev2.agacinteriors.xyz/index.php?r=purchase/admin");
								impliciteWait(30);
								
							}
							else
							{
							
								driver.findElement(By.xpath("//table[@id='fixtable']//tbody[1]//tr[1]//td[14]//span")).click();
								impliciteWait(30);
								puchpge.clickpopoverpoedit();
								impliciteWait(30);
								puchpge.clickdeletebillbtn();
								impliciteWait(30);
								AlertHelper alert=new AlertHelper(driver);
								alert.AcceptAlertIfPresent();
								impliciteWait(30);
								driver.navigate().to("http://stagev2.agacinteriors.xyz/index.php?r=purchase/admin");
								impliciteWait(30);
								puchpge.clickpoactionmenu();
								impliciteWait(30);
								puchpge.clickpodeletebtn();
								impliciteWait(30);
							}
						
						}
					
					}
					else
					{
						int i=j-1;
						puchpge=new PurchasePage(driver);
						puchpge.GotoPurchaseOrders();
						puchpge.Getpuorderfilter(cmpnme, pjtnme, tdate);
						 impliciteWait(30);
						WebElement cmpelem,pjtelem,postatuselem,billstatuselem;
						js.scrollDownByPixel();
						WebElement date1=driver.findElement(By.xpath("//*[@id='fixtable']//tbody[2]//tr["+j+"]//td[8]"));
						
						cmpelem=driver.findElement(By.xpath("//*[@id='fixtable']//tbody[2]//tr["+i+"]//td[3]"));
						new Actions(driver).moveToElement(cmpelem).build().perform();
						//js.scrollToElemet(cmpelem);
						String cmpname=cmpelem.getText();
						pjtelem=driver.findElement(By.xpath("//*[@id='fixtable']//tbody[2]//tr["+i+"]//td[4]"));
						js.scrollToElemet(pjtelem);
						String pjtname=pjtelem.getText();
						postatuselem=driver.findElement(By.xpath("//table[@id='fixtable']//tbody[2]//tr["+i+"]//td[10]"));
						js.scrollToElemet(postatuselem);
						String postatus=postatuselem.getText();
						billstatuselem=driver.findElement(By.xpath("//table[@id='fixtable']//tbody[2]//tr["+i+"]//td[13]"));
						js.scrollToElemet(billstatuselem);
						String billingstatus=billstatuselem.getText();
						new Actions(driver).moveToElement(date1).build().perform();
						String date=date1.getText();
						if(cmpname.equals(cmpnme)&&pjtname.equals(pjtnme))
						{
							if(billingstatus.equals("Fully Billed"))
							{
								driver.findElement(By.xpath("//table[@id='fixtable']//tbody[2]//tr["+i+"]//td[14]//span")).click();
								puchpge.clickpopoverpoedit();
								impliciteWait(30);
								puchpge=new PurchasePage(driver);
								puchpge.GotoPurchaseOrders();
								puchpge.Getpuorderfilter(cmpnme, pjtnme, tdate);
								 impliciteWait(30);
								driver.findElement(By.xpath("//table[@id='fixtable']//tbody[2]//tr["+i+"]//td[14]//span")).click();
								puchpge.clickpopoverpoedit();
								impliciteWait(30);
							puchpge.clickdeletebillbtn();
							impliciteWait(30);
							AlertHelper alert=new AlertHelper(driver);
							alert.AcceptAlertIfPresent();
							impliciteWait(30);
							driver.navigate().to("http://stagev2.agacinteriors.xyz/index.php?r=purchase/admin");
							impliciteWait(30);
							driver.findElement(By.xpath("//table[@id='fixtable']//tbody[2]//tr["+i+"]//td[14]//span")).click();
							puchpge.clickpodeletebtn();
							impliciteWait(30);
							 alert=new AlertHelper(driver);
							alert.AcceptAlertIfPresent();
							impliciteWait(30);
							}
							//i=i-1;
						}
						else if(billingstatus.equals("PO not issued"))
						{
							driver.findElement(By.xpath("//table[@id='fixtable']//tbody[2]//tr["+i+"]//td[14]//span")).click();
							puchpge.clickpodeletebtn();
							impliciteWait(30);
							AlertHelper alert=new AlertHelper(driver);
							alert.AcceptAlertIfPresent();
							impliciteWait(30);
						}
						else if(postatus.equals("Approval needed"))
						{
							driver.findElement(By.xpath("//table[@id='fixtable']//tbody[2]//tr["+i+"]//td[14]//span")).click();
							impliciteWait(30);
							puchpge.clickpodeletebtn();
							impliciteWait(30);
						}
						else if(postatus.equals("Saved")||billingstatus.equals("Pending to be Billed"))
						{
							logger.info("Deletion  is not possibile .pending to be billed");
							
						}
						else if(postatus.equals("Draft"))
						{
							driver.findElement(By.xpath("//table[@id='fixtable']//tbody[2]//tr["+i+"]//td[14]//span")).click();
							impliciteWait(30);
							//clickpopoverpoedit();
							//impliciteWait(30);
							puchpge.clickpodeletebtn();
							impliciteWait(30);
							AlertHelper alert=new AlertHelper(driver);
							alert.AcceptAlertIfPresent();
							impliciteWait(30);
							driver.navigate().to("http://stagev2.agacinteriors.xyz/index.php?r=purchase/admin");
							impliciteWait(30);
							
						}
						else
						{
							driver.findElement(By.xpath("//table[@id='fixtable']//tbody[2]//tr["+i+"]//td[14]//span")).click();
							impliciteWait(30);
							puchpge.clickpopoverpoedit();
							impliciteWait(30);
							puchpge.clickdeletebillbtn();
							impliciteWait(30);
							AlertHelper alert=new AlertHelper(driver);
							alert.AcceptAlertIfPresent();
							impliciteWait(30);
							driver.navigate().to("http://stagev2.agacinteriors.xyz/index.php?r=purchase/admin");
							impliciteWait(30);
							puchpge.clickpoactionmenu();
							impliciteWait(30);
							puchpge.clickpodeletebtn();
							impliciteWait(30);
						}
					}
					
				}
			
			
				}
				catch(Exception ex)
				{
					logger.info("Purchase order does not exist");
				}
		}
	 public void DeletePurchaseOrders(String cmpnme,String pjtnme) throws InterruptedException, AWTException
		{
		 LocalDate tdate=java.time.LocalDate.now();
		 puchpge=new PurchasePage(driver);
			js=new JavascriptHelper(driver);
			try {
				puchpge.GotoPurchaseOrders();
				puchpge.Getpuorderfilter(cmpnme, pjtnme, tdate);
				 impliciteWait(30);
			List<WebElement> lstpos=driver.findElements(By.xpath("//*[@id='fixtable']//tbody//tr"));
			for(int j=1;j<=lstpos.size();j++)
			{
				puchpge=new PurchasePage(driver);
				puchpge.GotoPurchaseOrders();
				puchpge.Getpuorderfilter(cmpnme, pjtnme, tdate);
				 impliciteWait(30);
				 /*
				puchpge=new PurchasePage(driver);
				puchpge.clickpurchasemenu();
				impliciteWait(30);
				puchpge.clickpurchaseorders();
				impliciteWait(30);
			
				puchpge.selpowithoutpocmpny(cmpnme);
				impliciteWait(30);
				puchpge.clickgobtn();
				impliciteWait(30);*/
				
				// List<WebElement> lstpos=driver.findElements(By.xpath("//*[@id='fixtable']//tbody//tr"));
				/*
			if(j==1||j==lstpos.size())
			{
				int i=1;
				String cmpname=driver.findElement(By.xpath("//*[@id='fixtable']//tbody[1]//tr[1]//td[3]")).getText();
				String pjtname=driver.findElement(By.xpath("//*[@id='fixtable']//tbody[1]//tr[1]//td[4]")).getText();
				String date=driver.findElement(By.xpath("//*[@id='fixtable']//tbody[1]//tr[1]//td[8]")).getText();
				String postatus=driver.findElement(By.xpath("//table[@id='fixtable']//tbody[1]//tr[1]//td[10]")).getText();
				String billingstatus=driver.findElement(By.xpath("//table[@id='fixtable']//tbody[1]//tr[1]//td[13]")).getText();
				
				if(cmpname.equals(cmpnme)&&pjtname.equals(pjtnme))
				{
					
					if(billingstatus.equals("Fully Billed"))
					{
						driver.findElement(By.xpath("//table[@id='fixtable']//tbody[1]//tr[1]//td[14]//span")).click();
						puchpge.clickpopoverpoedit();
						impliciteWait(30);
						String billnum=puchpge.getpubilltodelete();
						impliciteWait(30);
						boolean status=checkpurchasebillindaybook(cmpname,pjtname,billnum,date);
						impliciteWait(30);
						boolean whbillstatus=checkpubillinwarehousereceipt(billnum);
						impliciteWait(30);
						if(status==true||whbillstatus==true)
						{
							DayBookPage daybkpge=new DayBookPage(driver);
							daybkpge.Deletedaybooktransaction(cmpname, pjtname);
							impliciteWait(30);
							logger.info("Purchase bill number existed in day book entry or warehouse receipt enty. So deletion is not possibile");
							
						}
						else
						{
							
							puchpge=new PurchasePage(driver);
							puchpge.GotoPurchaseOrders();
							puchpge.Getpuorderfilter(cmpnme, pjtnme, tdate);
							 impliciteWait(30);
							driver.findElement(By.xpath("//table[@id='fixtable']//tbody[1]//tr[1]//td[14]//span")).click();
							puchpge.clickpopoverpoedit();
						puchpge.clickdeletebillbtn();
						impliciteWait(30);
						AlertHelper alert=new AlertHelper(driver);
						alert.AcceptAlertIfPresent();
						impliciteWait(30);
						//((Navigation) driver).back();
						driver.navigate().to("http://stagev2.agacinteriors.xyz/index.php?r=purchase/admin");
						impliciteWait(30);
						puchpge.GotoPurchaseOrders();
						puchpge.Getpuorderfilter(cmpnme, pjtnme, tdate);
						 impliciteWait(30);
						driver.findElement(By.xpath("//table[@id='fixtable']//tbody[1]//tr[1]//td[14]//span")).click();
						puchpge.clickpodeletebtn();
						impliciteWait(30);
						 alert=new AlertHelper(driver);
						alert.AcceptAlertIfPresent();
						impliciteWait(30);
						//i=i-1;
						logger.info("data deleted successfully!!!");
					}
						/*if(whbillstatus==true)
						{
							logger.info("Purchase bill number existed in warehouse entry. So deletion is not possibile");
						}*/
				//	}
					/*else if(billingstatus.equals("PO not issued"))
					{
					
						driver.findElement(By.xpath("//table[@id='fixtable']//tbody[1]//tr[1]//td[14]//span")).click();
						impliciteWait(30);
						puchpge.clickpodeletebtn();
						impliciteWait(30);
						 alert=new AlertHelper(driver);
						alert.AcceptAlertIfPresent();
						impliciteWait(30);
					}
					else if(postatus.equals("Approval needed"))
					{
					
						driver.findElement(By.xpath("//table[@id='fixtable']//tbody[1]//tr[1]//td[14]//span")).click();
						impliciteWait(30);
						puchpge.clickpodeletebtn();
						impliciteWait(30);
					}
					else if(postatus.equals("Saved")||billingstatus.equals("Pending to be Billed"))
					{
						logger.info("Deletion  is not possibile .pending to be billed");
						
					}
					else if(postatus.equals("Draft"))
					{
						
						driver.findElement(By.xpath("//table[@id='fixtable']//tbody[1]//tr[1]//td[14]//span")).click();
						impliciteWait(30);
						//clickpopoverpoedit();
						//impliciteWait(30);
						puchpge.clickpodeletebtn();
						impliciteWait(30);
						 alert=new AlertHelper(driver);
						alert.AcceptAlertIfPresent();
						impliciteWait(30);
						driver.navigate().to("http://stagev2.agacinteriors.xyz/index.php?r=purchase/admin");
						impliciteWait(30);
						
					}
					else
					{
					
						driver.findElement(By.xpath("//table[@id='fixtable']//tbody[1]//tr[1]//td[14]//span")).click();
						impliciteWait(30);
						puchpge.clickpopoverpoedit();
						impliciteWait(30);
						puchpge.clickdeletebillbtn();
						impliciteWait(30);
						 alert=new AlertHelper(driver);
						alert.AcceptAlertIfPresent();
						impliciteWait(30);
						driver.navigate().to("http://stagev2.agacinteriors.xyz/index.php?r=purchase/admin");
						impliciteWait(30);
						puchpge.clickpoactionmenu();
						impliciteWait(30);
						puchpge.clickpodeletebtn();
						impliciteWait(30);
					}
				
				}
			
			}
			else
			{
				int i=j-1;
				puchpge=new PurchasePage(driver);
				puchpge.GotoPurchaseOrders();
				puchpge.Getpuorderfilter(cmpnme, pjtnme, tdate);
				 impliciteWait(30);
				WebElement cmpelem,pjtelem,postatuselem,billstatuselem;
				js.scrollDownByPixel();
				WebElement date1=driver.findElement(By.xpath("//*[@id='fixtable']//tbody[2]//tr["+j+"]//td[8]"));
				
				cmpelem=driver.findElement(By.xpath("//*[@id='fixtable']//tbody[2]//tr["+i+"]//td[3]"));
				new Actions(driver).moveToElement(cmpelem).build().perform();
				//js.scrollToElemet(cmpelem);
				String cmpname=cmpelem.getText();
				pjtelem=driver.findElement(By.xpath("//*[@id='fixtable']//tbody[2]//tr["+i+"]//td[4]"));
				js.scrollToElemet(pjtelem);
				String pjtname=pjtelem.getText();
				postatuselem=driver.findElement(By.xpath("//table[@id='fixtable']//tbody[2]//tr["+i+"]//td[10]"));
				js.scrollToElemet(postatuselem);
				String postatus=postatuselem.getText();
				billstatuselem=driver.findElement(By.xpath("//table[@id='fixtable']//tbody[2]//tr["+i+"]//td[13]"));
				js.scrollToElemet(billstatuselem);
				String billingstatus=billstatuselem.getText();
				new Actions(driver).moveToElement(date1).build().perform();
				String date=date1.getText();
				if(cmpname.equals(cmpnme)&&pjtname.equals(pjtnme))
				{
					if(billingstatus.equals("Fully Billed"))
					{
						driver.findElement(By.xpath("//table[@id='fixtable']//tbody[2]//tr["+i+"]//td[14]//span")).click();
						puchpge.clickpopoverpoedit();
						impliciteWait(30);
						String billnum=puchpge.getpubilltodelete();
						impliciteWait(30);
						boolean status=checkpurchasebillindaybook(cmpname,pjtname,billnum,date);
						if(status==true)
						{
							logger.info("Purchase bill number existed in day book entry. So deletion is not possibile");
							puchpge=new PurchasePage(driver);
							puchpge.GotoPurchaseOrders();
							puchpge.Getpuorderfilter(cmpnme, pjtnme, tdate);
							 impliciteWait(30);
							
						}
						else
						{
							puchpge=new PurchasePage(driver);
							puchpge.GotoPurchaseOrders();
							puchpge.Getpuorderfilter(cmpnme, pjtnme, tdate);
							 impliciteWait(30);
							driver.findElement(By.xpath("//table[@id='fixtable']//tbody[2]//tr["+i+"]//td[14]//span")).click();
							puchpge.clickpopoverpoedit();
							impliciteWait(30);
						puchpge.clickdeletebillbtn();
						impliciteWait(30);
						AlertHelper alert=new AlertHelper(driver);
						alert.AcceptAlertIfPresent();
						impliciteWait(30);
						driver.navigate().to("http://stagev2.agacinteriors.xyz/index.php?r=purchase/admin");
						impliciteWait(30);
						driver.findElement(By.xpath("//table[@id='fixtable']//tbody[2]//tr["+i+"]//td[14]//span")).click();
						puchpge.clickpodeletebtn();
						impliciteWait(30);
						 alert=new AlertHelper(driver);
						alert.AcceptAlertIfPresent();
						impliciteWait(30);
						}
						//i=i-1;
					}
					else if(billingstatus.equals("PO not issued"))
					{
						driver.findElement(By.xpath("//table[@id='fixtable']//tbody[2]//tr["+i+"]//td[14]//span")).click();
						puchpge.clickpodeletebtn();
						impliciteWait(30);
						AlertHelper alert=new AlertHelper(driver);
						alert.AcceptAlertIfPresent();
						impliciteWait(30);
					}
					else if(postatus.equals("Approval needed"))
					{
						driver.findElement(By.xpath("//table[@id='fixtable']//tbody[2]//tr["+i+"]//td[14]//span")).click();
						impliciteWait(30);
						puchpge.clickpodeletebtn();
						impliciteWait(30);
					}
					else if(postatus.equals("Saved")||billingstatus.equals("Pending to be Billed"))
					{
						logger.info("Deletion  is not possibile .pending to be billed");
						
					}
					else if(postatus.equals("Draft"))
					{
						driver.findElement(By.xpath("//table[@id='fixtable']//tbody[2]//tr["+i+"]//td[14]//span")).click();
						impliciteWait(30);
						//clickpopoverpoedit();
						//impliciteWait(30);
						puchpge.clickpodeletebtn();
						impliciteWait(30);
						AlertHelper alert=new AlertHelper(driver);
						alert.AcceptAlertIfPresent();
						impliciteWait(30);
						driver.navigate().to("http://stagev2.agacinteriors.xyz/index.php?r=purchase/admin");
						impliciteWait(30);
						
					}
					else
					{
						driver.findElement(By.xpath("//table[@id='fixtable']//tbody[2]//tr["+i+"]//td[14]//span")).click();
						impliciteWait(30);
						puchpge.clickpopoverpoedit();
						impliciteWait(30);
						puchpge.clickdeletebillbtn();
						impliciteWait(30);
						AlertHelper alert=new AlertHelper(driver);
						alert.AcceptAlertIfPresent();
						impliciteWait(30);
						driver.navigate().to("http://stagev2.agacinteriors.xyz/index.php?r=purchase/admin");
						impliciteWait(30);
						puchpge.clickpoactionmenu();
						impliciteWait(30);
						puchpge.clickpodeletebtn();
						impliciteWait(30);
					}
				}
				
			}
		}
		
			}
			catch(Exception ex)
			{
				logger.info("Purchase order does not exist");
			}
		
	}*/
	 public boolean  checkpurchasebillindaybook(String cmpname,String pjtname,String billno,String date) throws InterruptedException
	 {
		 DayBookPage daypge=new DayBookPage(driver);
		 daypge.clickdaybook();
		 impliciteWait(30);
		 daypge.Senddate(date);
		 impliciteWait(30);
		boolean status=daypge.verifybillno(cmpname, pjtname,billno );
		impliciteWait(30);
		return status;
		
		 
	 }
	 public boolean checkpubillinwarehousereceipt(String billno) throws InterruptedException
	 {
		 WarehousePage whpge=new WarehousePage(driver);
		 whpge.clickwarehousemenu();
		 whpge.clickwhreceipt();
		 impliciteWait(30);
			boolean status=whpge.verifywhbillno(billno );
			impliciteWait(30);
			return status;
		 
	 }
	 public void Getpurchaseno(String cmpnme,String pjtnme)
	 {
		 try {
			 
				List<WebElement> lstpos=driver.findElements(By.xpath("//*[@id='fixtable']//tbody//tr"));
				
				for(int j=1;j<=lstpos.size();j++)
				{
					String cmpname=null;
					String pjtname=null;
					puchpge=new PurchasePage(driver);
					puchpge.clickpurchasemenu();
					puchpge.clickpurchaseorders();
				
				if(j==1||j==lstpos.size())
				{
					int i=1;
					 cmpname=driver.findElement(By.xpath("//*[@id='fixtable']//tbody[1]//tr["+j+"]//td[3]")).getText();
					 pjtname=driver.findElement(By.xpath("//*[@id='fixtable']//tbody[1]//tr["+j+"]//td[4]")).getText();
					if(cmpname.equals(cmpnme)&&pjtname.equals(pjtnme))
					{
						String pno=driver.findElement(By.xpath("//*[@id='fixtable']//tbody[1]//tr["+j+"]//td[2]")).getText();
						logger.info("purchase number is "+pno);
					}
				}
				else
				{
					int i=j-1;
					WebElement cmpelem,pjtelem,postatuselem,billstatuselem;
					cmpelem=driver.findElement(By.xpath("//*[@id='fixtable']//tbody[2]//tr["+i+"]//td[3]"));
					new Actions(driver).moveToElement(cmpelem).build().perform();
					 cmpname=cmpelem.getText();
					pjtelem=driver.findElement(By.xpath("//*[@id='fixtable']//tbody[2]//tr["+i+"]//td[4]"));
					new Actions(driver).moveToElement(pjtelem).build().perform();
					 pjtname=pjtelem.getText();
					if(cmpname.equals(cmpnme)&&pjtname.equals(pjtnme))
					{
						String pno=driver.findElement(By.xpath("//*[@id='fixtable']//tbody[2]//tr["+i+"]//td[2]")).getText();
						logger.info("purchase number is "+pno);
					}
				}
				}}catch(Exception ex)
		 {
					logger.info("Purchase order does not exist");
		 }
	 }
	 @AfterMethod
	 public void Logout() throws InterruptedException
	 {
	 	  LogoutPage logout=new LogoutPage(driver);
	 	  logout.clickusericon();
	 	  logout.clickLogout();
	 	  impliciteWait(30);
	 }
}
