package com.bhicmspkg.Tests;

import java.awt.Robot;
import java.io.IOException;
import java.util.List;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.AlertHelper;
import com.bhicmspkg.Helper.GenericHelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.DailyExpensePage;
import com.bhicmspkg.Pages.HomePage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.ProjectcreationPage;
import com.bhicmspkg.Pages.PurchaseItemMasterPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.ReportDownloadPage;
import com.bhicmspkg.Pages.UserPage;
import com.bhicmspkg.Pages.WarehousePage;
import com.bhicmspkg.TestBase.TestBase;

public class DeleteDailyExpenseTest  extends TestBase{
	PurchaseItemMasterPage purchasemstr;
	 CompanyPage cmpnypge;
	 Robot robo;
	 LogoutPage logout;
	 Config con;
	 JavascriptHelper js;
	 GenericHelper gh;
	 WarehousePage whse;
	 PurchasePage puchpge;
	 Masterpage mstr;
	 ReportDownloadPage rptpge;
	 DailyExpensePage dexppge;
	 UserPage userpge;
	 HomePage hmpge;
	 ProjectcreationPage pjtpge;
	private static Logger logger=LoggerHelper.getLogger(DailyExpenseTest.class);
	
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
	 public void deletedailyexpenses()
	 {
		
		 AlertHelper alert;
		 try {
			   List<WebElement>lstdlyexp=driver.findElements(By.xpath("//table//tbody//tr"));
			   int cnt=lstdlyexp.size();
			   for(int i=1;i<=cnt;i++)
		 		{
		 			
		 				
		 					WebElement actionelem=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[1]//span"));
		 					js=new JavascriptHelper(driver);
		 					js.executeScript("arguments[0].click();",actionelem);
		 					Thread.sleep(2000);
		 					WebElement deleteelem=driver.findElement(By.xpath("//*[@class='popover-content']//ul//li//button[text()='Delete']"));
		 					js=new JavascriptHelper(driver);
		 					js.executeScript("arguments[0].click();",deleteelem);
		 					Thread.sleep(2000);
		 					
		 					alert=new AlertHelper(driver);
		 					 String alerttxt=alert.getAlertText();
		 					 if(alerttxt.equals("Can't delete !Reconciled Entry"))
		 					 {
		 						 alert.AcceptAlertIfPresent();
		 						 driver.navigate().refresh();
		 						 
		 					 }
		 					 else 
		 					 {
		 						 alert.AcceptAlertIfPresent();
		 						Thread.sleep(2000);
		 						 driver.navigate().refresh();
		 						Thread.sleep(2000);
		 						 i=i-1;
		 						 cnt=cnt-1;
		 					 }
		 			
		 		}}
		 				catch(Exception ex)
		 			 	{
		 			 		logger.info("Something went wrong .deletion is not possible");
		 			 	}
			   
	 }
	 @Test
	 public void DeleteDailyexp() throws InterruptedException
	 {
		/* mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 Thread.sleep(2000);
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 Thread.sleep(2000);
		 pjtpge=new ProjectcreationPage(driver);
		 pjtpge.clicksettingspjt();
		 Thread.sleep(2000);
		 String pjtnme=pjtpge.Getlastprojectname(cmpnyname);
		 Thread.sleep(2000);*/
		 DailyExpensePage dlyexppge=new DailyExpensePage(driver);
		 dlyexppge.clickdailyexpensemenu();
		 deletedailyexpenses();
		 Thread.sleep(2000);
	 }
		

		// String dlyexptransid=dlyexppge.Getdailexptrid();
		
		 
		 /*
		 try
		 	 {
			 String transid=null;
			 boolean status;
			   try {
				   List<WebElement>lstdlyexp=driver.findElements(By.xpath("//table//tbody//tr"));
				   int rowcnt=lstdlyexp.size();
				   if(rowcnt>=1)
				   {
				     status=false;
			         while(!status==true)
			         {
			        	 List<WebElement>dlyexplst=driver.findElements(By.xpath("//table//tbody//tr"));
			        	 for(int i=1;i<=dlyexplst.size();i++)
			        	 {
			        		 transid=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[1]")).getText();
			        		 if(transid!=null)
			        		 {
			        			 Thread.sleep(2000);
			        			 rptpge=new ReportDownloadPage(driver);
			        			 rptpge.GotoDailyexprptpge();
			        			 Thread.sleep(2000);
			        			 rptpge.Filterdailyexp(cmpnyname);
			        			 boolean rptstatus=Verifydlyexptrid(transid);
			        			 if(status==true)
			        			 {
			        				 dlyexppge=new DailyExpensePage(driver);
			        				 dlyexppge.clickdailyexpensemenu();
			        				 Thread.sleep(2000);
			        				 driver.findElement(By.xpath("//table//tbody//tr//td[16]//span")).click();
			        				 Thread.sleep(2000);
			        				 driver.findElement(By.xpath("//table//tbody//tr//td[16]//li[2]//button[text()='Delete']")).click();
			        				 Thread.sleep(2000);
			        				 AlertHelper alert=new AlertHelper(driver);
			        				 alert.AcceptAlertIfPresent();
			        				 Thread.sleep(2000);
			        			 
			        				 rptpge=new ReportDownloadPage(driver);
			        				 rptpge.GotoDailyexprptpge();
			        				 Thread.sleep(2000);
			        				 rptpge.Filterdailyexp(cmpnyname);
			        				 Thread.sleep(2000);
			        				 boolean status1=Verifydlyexptrid(transid);
			        				 Thread.sleep(2000);
			        				 if(status1==false)
			        				 {
			        					 logger.info("Daily expense delete successfully!!!");
			        					 Assert.assertTrue(true);
			        				 }
			        				 else
			        				 {
			        					 logger.info("Something went wrong, Daily expense delete failed!!!");
			        					 Assert.assertTrue(true); 
			        				 }
			        				 
			        			 }
			        			 else
		        				 {
		        					 logger.info("Something went wrong, Daily expense delete failed!!!");
		        					 Assert.assertTrue(false,"Something went wrong, Daily expense delete failed!!!"); 
		        				 }
			        		 }
			        		 
			        	 }
			         }
			         
				   }
				   logger.info("No data present in the daily expense table!!");
				   status=true;
			       }
			   catch(Exception ex)
			      {
				   
			      }
		     }
		 catch (Exception e) {
			// TODO: handle exception
		}
	 }
		/* Thread.sleep(2000);
		 rptpge=new ReportDownloadPage(driver);
		 rptpge.GotoDailyexprptpge();
		 Thread.sleep(2000);
		 rptpge.Filterdailyexp(cmpnyname);
		 boolean status=Verifydlyexptrid(dlyexptransid);
		 Thread.sleep(2000);
		 if(status==true)
		 {
			 dlyexppge=new DailyExpensePage(driver);
			 dlyexppge.clickdailyexpensemenu();
			 Thread.sleep(2000);
			 driver.findElement(By.xpath("//table//tbody//tr//td[16]//span")).click();
			 Thread.sleep(2000);
			 driver.findElement(By.xpath("//table//tbody//tr//td[16]//li[2]//button[text()='Delete']")).click();
			 Thread.sleep(2000);
			 AlertHelper alert=new AlertHelper(driver);
			 alert.AcceptAlertIfPresent();
			 Thread.sleep(2000);
			 rptpge=new ReportDownloadPage(driver);
			 rptpge.GotoDailyexprptpge();
			 Thread.sleep(2000);
			 rptpge.Filterdailyexp(cmpnyname);
			 Thread.sleep(2000);
			 boolean status1=Verifydlyexptrid(dlyexptransid);
			 Thread.sleep(2000);
			 if(status1==false)
			 {
				 logger.info("Daily expense delete successfully!!!");
				 Assert.assertTrue(true);
			 }
			 else
			 {
				 logger.info("Something went wrong, Daily expense delete failed!!!");
				 Assert.assertTrue(true); 
			 }
		 }
	 }*/
	 public boolean Verifydlyexptrid(String trid)
	 {
		 boolean status= false;
		 try {
			 while(!status)
			 {
			 List<WebElement>lst=driver.findElements(By.xpath("//table//tbody//tr"));
			 for(int i=0;i<=lst.size();i++)
			 {
				 String tranid=driver.findElement(By.xpath("//table//tbody//tr["+i+"]")).getText();
				 if(tranid.equals(trid))
				 {
					 status=true;
					 logger.info("transaction id existed in the daily expense report.");
				 }
			 }
			 }
			
		} 
		 catch (Exception e) {
			// TODO: handle exception
			 logger.info("Transaction id does not exist.");
		}
		 return status;
	 }
	 @AfterMethod
	 public void Logout() throws InterruptedException
	 {
	 	 
	 	  logout=new LogoutPage(driver);
	 	  logout.clickusericon();
	 	  logout.clickLogout();
	 	  Thread.sleep(2000);
	 }
}
