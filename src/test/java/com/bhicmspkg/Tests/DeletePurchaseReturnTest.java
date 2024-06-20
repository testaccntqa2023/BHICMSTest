package com.bhicmspkg.Tests;

import java.awt.Robot;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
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
import com.bhicmspkg.Pages.ReportDownloadPage;
import com.bhicmspkg.Pages.UserPage;
import com.bhicmspkg.Pages.VendorPage;
import com.bhicmspkg.Pages.WarehousePage;
import com.bhicmspkg.TestBase.TestBase;

public class DeletePurchaseReturnTest extends TestBase{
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
	 ProjectcreationPage pjtpge;
	 AlertHelper alert;
	private static Logger logger=LoggerHelper.getLogger(DeletePurchaseReturnTest.class);
	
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
				
				Thread.sleep(2000);
				logger.info("==============login is sucessful=========================");
				Assert.assertTrue(true);
			}
			else{
				captureScreen(driver,"loginTest");
				 // Assert.assertTrue(false);
				Assert.assertTrue(false, "==============login is not sucessful=========================");
			}
		  	  
		  }
	 @Test
	 public void DeletePurchaseReturn() throws InterruptedException
	 {
		 LocalDate date= java.time.LocalDate.now();
		 cmpnypge=new CompanyPage(driver);
		 String cmpnyname=cmpnypge.Getcompanyname();
		 Thread.sleep(2000);
		 System.out.println("company name "+cmpnyname);
		 Thread.sleep(2000);
		 pjtpge=new ProjectcreationPage(driver);
		 String pjtnme=pjtpge.Getlastprojectname(cmpnyname);
		 Thread.sleep(2000);
		
		/* daybkpge.clickdaybook();
		 daybkpge.Senddate1(date);
		 Thread.sleep(2000);*/
		 PurchasePage purpge=new PurchasePage(driver);
		 purpge.Gotopurchasereturn();
		 Thread.sleep(2000);
		 List<WebElement>lstprtrnlst=driver.findElements(By.xpath("//table//tbody//tr"));
		 for(int i=1;i<=lstprtrnlst.size();i++)
		 {
			 purpge=new PurchasePage(driver);
			 purpge.Gotopurchasereturn();
			 Thread.sleep(2000);
			// String purrtrnno=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[4]")).getText();
			 String purrtrnno=driver.findElement(By.xpath("//table//tbody//tr["+lstprtrnlst.size()+"]//td[4]")).getText();
			 
			 //String purrtrnno="777";
			// String purrtrndate=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[5]")).getText();
			 String purrtrndate="06-07-2022";
			 DayBookPage daybkpge=new DayBookPage(driver);
			 String daybookdate="06-07-2022";
			 daybkpge.Gotodaybookstr(daybookdate);
			 Thread.sleep(2000);
			 List<WebElement >lstdaybook=driver.findElements(By.xpath("//table//tbody//tr"));
			 String returnno=null;
				String cmpname1=null;
				String pjtname1=null;
				for(int j=1;j<=lstdaybook.size();j++)
				{
					//String daybookdate=driver.findElement(By.xpath("//*[@id='Expenses_expense_date']")).getText();
					// daybookdate="24-06-2022";
					DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-YYYY");
					 
			        // Format LocalDateTime to String
			        String formattedDate = date.format(dateFormatter);
			        
					//if(date.equals(formattedDate))
					//{
					 returnno=driver.findElement(By.xpath("//table//tbody//tr["+j+"]//td[6]//a")).getText();
					 if(returnno.equals(purrtrnno))
					 {
						 logger.info("Purchase return number existed in the daybook "+returnno);
						 logger.info("Doing delete process of this returnnumber"+returnno);
						 WebElement actinelem,popoverdeleteelem;
						 actinelem=driver.findElement(By.xpath("//table//tbody//tr["+j+"]//td[23]//span"));
						 new Actions(driver).moveToElement(actinelem).build().perform();
						 actinelem.click();
						 popoverdeleteelem=driver.findElement(By.xpath("//table//tbody//tr["+j+"]//td[23]//li[3]//button[text()='Delete']"));
						 
						 new Actions(driver).moveToElement(actinelem).build().perform();popoverdeleteelem.click();
						 alert=new AlertHelper(driver);
						 alert.AcceptAlertIfPresent();
						 Thread.sleep(2000);
						 driver.navigate().refresh();
						 Thread.sleep(2000);
						// status=true;//*[@id='Expenses_expense_date']
						// break;
					 }
					
					}
				} 
				purpge=new PurchasePage(driver);
				 purpge.Gotopurchasereturn();
				 Thread.sleep(2000);
				 //List<WebElement>lstrtrnlst=driver.findElements(By.xpath("//table//tbody//tr"));	
				
			 
		  }	 
			/* 
			 * cmpname1=driver.findElement(By.xpath("//table//tbody//tr["+j+"]//td[2]")).getText();
					pjtname1=driver.findElement(By.xpath("//table//tbody//tr["+j+"]//td[3]")).getText();
					if(cmpname1.equals(cmpnyname)&&pjtname1.equals(pjtnme))
					{
			
			 boolean status=daybkpge.Verifydaybookreturnno(cmpnyname,pjtnme,rtrnno);
			 Thread.sleep(2000);
			 if(status==true)
			 {
				 daybkpge=new DayBookPage(driver);
					daybkpge.GotoDaybookreport();
					//boolean status1=daybkpge.Verifydaybooktransactionid1(tranid);
					Thread.sleep(2000);
					logger.info("Transaction id existed in the day book transaction report.");
					daybkpge.Gotodaybook(date);
					WebElement actionelem=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[9]//span"));
					new Actions(driver).moveToElement(actionelem).build().perform();
					actionelem.click();
					Thread.sleep(2000);
					driver.findElement(By.xpath("//*[@class='popover-content']//ul//li//button[text()='Delete']")).click();
					 alert=new AlertHelper(driver);
					alert.AcceptAlertIfPresent();
					Thread.sleep(2000);
					
					
					if(status1==false)
					{
						logger.info("Data deleted successfully from the daybook transaction report.");
						Assert.assertTrue(true);
					}
					else
					{
						logger.info("Data deleted faile from the daybook transaction ");
						Assert.assertTrue(false, "Data deleted faile from the daybook transaction");
					}
					logger.info("Return number existed in the daybook.So deletion is not possibile");
				 Assert.assertTrue(true);
			 }
			 else
			 {
				 WebElement elem=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[9]"));
				 new Actions(driver).moveToElement(elem).build().perform();
				 elem.click();
				
				 daybkpge=new DayBookPage(driver);
				daybkpge.GotoDaybookreport();
				
				*/
				 
			 
//	 }
	 
	 
	 @AfterMethod
	 public void Logout() throws InterruptedException
	 {
	 	  LogoutPage logout=new LogoutPage(driver);
	 	  logout.clickusericon();
	 	  logout.clickLogout();
	 	  Thread.sleep(2000);
	 }
}
