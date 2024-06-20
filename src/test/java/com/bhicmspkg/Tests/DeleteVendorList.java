package com.bhicmspkg.Tests;

import java.awt.Robot;
import java.io.IOException;
import java.time.LocalDate;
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
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.DayBookPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.ProjectcreationPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.SubcontractorPage;
import com.bhicmspkg.Pages.VendorPage;
import com.bhicmspkg.TestBase.TestBase;

import net.bytebuddy.asm.Advice.Local;

public class DeleteVendorList extends TestBase{
	 Masterpage mstr;
	 DayBookPage daybookpge;
	 CompanyPage cmpnypge;
	 PurchasePage puchpge;
	 JavascriptHelper js;
	 VendorPage vndrpage;
	 SubcontractorPage subcntr;
	 ProjectcreationPage pjtpge;
	 Robot robo;
		private static Logger logger=LoggerHelper.getLogger(DeleteVendorList.class);
		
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
@Test
public void DeleteVendor() throws InterruptedException
{
	/*Check for 
	1.PO
	2.Purchase bills,
	3.Daybook entries
	4.Direct vendor payments,
	5.Purchase return
	*/
	LocalDate date=java.time.LocalDate.now();
	mstr=new Masterpage(driver);
	 mstr.clicksettingsmenu();
	 logger.info("----------user click settings-----------");
	 cmpnypge=new CompanyPage(driver);
	 logger.info("----------user click company-----------");
	 String cmpnyname=cmpnypge.getlastcmpnyname1();
	 Thread.sleep(2000);
	logger.info("company name "+cmpnyname);
	 Thread.sleep(2000);
	 ProjectcreationPage pjtpge=new ProjectcreationPage(driver);
	 Thread.sleep(2000);
	 mstr.clicksettingsmenu();
	 pjtpge.clicksettingspjt();
	 Thread.sleep(2000);
	 String pjtnme=pjtpge.getlastprojectname1(cmpnyname);
	 Thread.sleep(2000);
	 logger.info("Project name is "+pjtnme);
	 puchpge=new PurchasePage(driver);
	 puchpge.clickpurchasemenu();																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																									
	 logger.info("------click purchase Menu-----------");
	 puchpge.clickpurchaseorders();
	 logger.info("------click purchase Orders--------------------------");
	 VendorPage vndrpge=new VendorPage(driver);
	 vndrpge.Gotovendorlist();
	 String vndrnme=vndrpge.getvendorname(cmpnyname);
	 Thread.sleep(2000);
	 puchpge.Gotopurchasereturn();
	 Thread.sleep(2000);
	 String purrtrnbillno=puchpge.Getpurrtrnbillno();
	 Thread.sleep(2000);
	 logger.info("Purchase Return number "+purrtrnbillno);
	 Thread.sleep(2000);
	 puchpge.Gotopubill();
	 Thread.sleep(2000);
	 boolean purrtrnbillnostatus=puchpge.Verifybillnowithvndrnme(vndrnme,purrtrnbillno);
	 logger.info("Verifying purchase return billnumber existed in the purchase bill");
	 Thread.sleep(2000);
	 puchpge.GotoPurchaseOrders();
	 boolean popubillvndrstatus=VerifyvndrinPurchaseOrder(vndrnme);
	 logger.info("Verifying vendor existed in the purchaseOrders..");
	 puchpge.Gotopubill();
	 boolean pubillvndrstatus=VerifyvndrinPurchasebill(vndrnme);
	 logger.info("Verifying vendor existed in the purchase Bills..");
	 vndrpge.Gotovendorpayments();
	 logger.info("Vendor name  "+vndrnme);
	 vndrpge.typedate();
	 boolean vndrpaystatus=Verifyvndrinpayment(vndrnme);
	 logger.info("Getting vendor payment status..");
	 daybookpge=new DayBookPage(driver);
	 daybookpge.clickdaybook();
	 daybookpge.Senddate1(date);
	 boolean daybookvndrstatus=VerifyvndrinDaybook(vndrnme);
	 logger.info("Verifying vendor in daybook....");
	 if(purrtrnbillnostatus==true||popubillvndrstatus==true||pubillvndrstatus==true||daybookvndrstatus==true)
	 {
		 logger.info(" Cannot delete vendor , it may exist purchaseorder or  purchase bill or vendor payment or daybook transactions");
	 }
	 else if(purrtrnbillnostatus==true&&popubillvndrstatus==true&&pubillvndrstatus==true&&daybookvndrstatus==true)
	 {
		 //write code for delete. click delete button and accept alert.
		 logger.info("Cannot delete vendor details now, Developing...");
	 }
	/* 
	 if(purrtrnbillnostatus==true)
	 {
		 logger.info("billnumber existed in the purchase return table also displayed in purchase order table.S deletion is not possible");
		 
	 }
	 if(popubillvndrstatus==true)
	 {
		 logger.info("vendor existed in the purchaseOrders .so deletion is not possibile. "); 
	 }
	 
	 if(pubillvndrstatus==true)
	 {
		 logger.info("vendor existed in the purchase bill .so deletion is not possibile. "); 
	 }
	 if(daybookvndrstatus==true)
	 {
		 logger.info("vendor existed in the daybook  .so deletion is not possibile. "); 
	 }
	*/ 
}



public boolean VerifyvndrinPurchaseOrder(String vndrnme)
{
	 boolean status=false;
	   String vndrname=null;
	   List<WebElement> vndrlst=driver.findElements(By.xpath("//table//tbody//tr//td[6]"));
		for(int i=1;i<=vndrlst.size();i++)
		{
			if(i==1)
			{
				WebElement vndrnmeelem=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[6]"));
				new Actions(driver).moveToElement(vndrnmeelem).build().perform();
				vndrname=vndrnmeelem.getText();
				if(vndrnme.equals(vndrname))
				{
					status=true;
					break;
				}
			}
			else
			{
				int j=i-1;
				WebElement vndrelem1;
				try {
				 vndrelem1=driver.findElement(By.xpath("//table//tbody[2]//tr["+j+"]//td[6]"));
				 new Actions(driver).moveToElement(vndrelem1).build().perform();
					vndrname=vndrelem1.getText();
				}
				catch(Exception ex)
				{
					logger.info("No data existed!!!");
				}
				
			if(vndrnme.equals(vndrname))
			{
				status=true;
				break;
			}
			}
			
		}	
	   return status;
}





	public boolean VerifyvndrinPurchasebill(String vndrnme)
	{
		 boolean status=false;
		   String vndrname=null;
		   List<WebElement> vndrlst=driver.findElements(By.xpath("//table//tbody//tr//td[8]"));
			for(int i=1;i<=vndrlst.size();i++)
			{
				if(i==1)
				{
					WebElement vndrnmeelem=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[8]"));
					new Actions(driver).moveToElement(vndrnmeelem).build().perform();
					vndrname=vndrnmeelem.getText();
					if(vndrnme.equals(vndrname))
					{
						status=true;
						break;
					}
				}
				else
				{
					int j=i-1;
					WebElement vndrelem1;
					try {
					 vndrelem1=driver.findElement(By.xpath("//table//tbody[2]//tr["+j+"]//td[8]"));
					 new Actions(driver).moveToElement(vndrelem1).build().perform();
						vndrname=vndrelem1.getText();
					}
					catch(Exception ex)
					{
						logger.info("No data existed!!!");
					}
					
				if(vndrnme.equals(vndrname))
				{
					status=true;
					break;
				}
				}
				
			}	
		   return status;
}
	/* 
	 if(vndrpaystatus==true)
	 {
		 
		 logger.info("vendor existed in the vendor payment .so deletion is not possibile. ");
		 
	 }
	 
}
	*/	
public boolean VerifyvndrinDaybook(String vndrnme)
{
	 boolean status=false;
	   String vndrname=null;
	   List<WebElement> vndrlst=driver.findElements(By.xpath("//table//tbody//tr//td[8]"));
		for(int i=1;i<=vndrlst.size();i++)
		{
			if(i==1)
			{
				WebElement vndrnmeelem=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[8]"));
				new Actions(driver).moveToElement(vndrnmeelem).build().perform();
				vndrname=vndrnmeelem.getText();
				if(vndrnme.equals(vndrname))
				{
					status=true;
					break;
				}
			}
			else
			{
				int j=i-1;
				WebElement vndrelem1;
				try {
				 vndrelem1=driver.findElement(By.xpath("//table//tbody[2]//tr["+j+"]//td[8]"));
				 new Actions(driver).moveToElement(vndrelem1).build().perform();
					vndrname=vndrelem1.getText();
				}
				catch(Exception ex)
				{
					logger.info("No data existed!!!");
				}
				
			if(vndrnme.equals(vndrname))
			{
				status=true;
				break;
			}
			}
			
		}	
	   return status;
	
}

   public  boolean Verifyvndrinpayment(String vndrnme)
   {
	   boolean status=false;
	   String vndrname=null;
	  List<WebElement> vndrlst=driver.findElements(By.xpath("//table//tbody//tr//td[4]"));
		for(int i=1;i<=vndrlst.size();i++)
		{
			
			
			if(i==1)
			{
				try {
			WebElement vndrnmeelem=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[4]"));
				new Actions(driver).moveToElement(vndrnmeelem).build().perform();
				vndrname=vndrnmeelem.getText();
				if(vndrnme.equals(vndrname))
				{
					status=true;
					break;
				}
				}catch(Exception ex)
				{
					logger.info("No data existed!!!");
				}
			}
			else
			{
				int j=i-1;
				WebElement vndrelem1;
				try {
				 vndrelem1=driver.findElement(By.xpath("//table//tbody[2]//tr["+j+"]//td[4]"));
				 new Actions(driver).moveToElement(vndrelem1).build().perform();
					vndrname=vndrelem1.getText();
				}
				catch(Exception ex)
				{
					logger.info("No data existed!!!");
				}
				
			if(vndrnme.equals(vndrname))
			{
				status=true;
				break;
			}
			}
			
		}
	  
	   
	   return status;
	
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
