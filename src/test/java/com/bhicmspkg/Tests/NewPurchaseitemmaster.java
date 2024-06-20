package com.bhicmspkg.Tests;

import java.io.IOException;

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
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.PurchaseItemMasterPage;
import com.bhicmspkg.TestBase.TestBase;

import freemarker.template.Template;

public class NewPurchaseitemmaster extends TestBase{
	private static Logger logger=LoggerHelper.getLogger(NewPurchaseitemmaster.class);
	Config con;
	 JavascriptHelper js;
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
				Assert.assertTrue(true);
				Thread.sleep(2000);
				logger.info("==============login is sucessful=========================");
				}
			else{
				captureScreen(driver,"loginTest");
				Assert.assertTrue(false, "==============login is not sucessful=========================");
			}
		  }
	 //stagev2-Archede
	@Test
	public void Importpurchaseitem() throws InterruptedException, IOException
	{
		  Masterpage mstr=new Masterpage(driver);
		  mstr.clicksettingsmenu();
		  logger.info("--click settings menu---");
		  PurchaseItemMasterPage puritmmstrpge=new PurchaseItemMasterPage(driver);
		  puritmmstrpge.clickpurchaseitems();
		  Thread.sleep(2000);
		// mstr.clickimportmenu();
		 puritmmstrpge.clickimprtpuritm(); 
		 logger.info("--click import  menu---");
		 puritmmstrpge.clickbrowsefile();
		 Thread.sleep(2000);
		 puritmmstrpge.Uploadpurchitmmstr(con.Getpurchaseitmmstrfile());
		 Thread.sleep(3000);
		  js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 Thread.sleep(2000);
		// driver.switchTo().defaultContent();
		 //Thread.sleep(2000);
		// driver.switchTo().frame(1);
		// puritmmstrpge.clickuploadbtn();
//		 puritmmstrpge.Saveitem("QACMS_2022-11-25");
		 puritmmstrpge.saveitem1("QACMS_2022-12-14");
		 
		 Thread.sleep(2000);
		 	
		 
	}
	 /*
  @Test
  public void Importpurchaseitems() throws IOException, InterruptedException {
	  Masterpage mstr=new Masterpage(driver);
	  mstr.clicksettingsmenu();
	  logger.info("--click settings menu---");
	  PurchaseItemMasterPage puritmmstrpge=new PurchaseItemMasterPage(driver);
	  puritmmstrpge.clickpurchaseitems();
		 Thread.sleep(2000);
	// mstr.clickimportmenu();
		puritmmstrpge.clickimprtpuritm(); 
	 logger.info("--click import  menu---"); 
	 /*
	 PurchaseItemMasterPage puritmmstrpge=new PurchaseItemMasterPage(driver);
	 puritmmstrpge.clickbrowsefile();
	 Thread.sleep(2000);
	 puritmmstrpge.Uploadpurchitmmstr(con.Getpurchaseitmmstrfile());
	 	Thread.sleep(3000);
	 driver.switchTo().defaultContent();
	// waitForElement(driver, 30, driver.findElement(By.xpath("//*[text()=' Upload ']")));
	 puritmmstrpge.clickuploadbutton();
	 Thread.sleep(2000);
	 WebElement tableElement= driver.findElement(By.xpath("//table//tbody"));
	 Actions actions=new Actions(driver);
	 actions.moveToElement(tableElement).perform();
	 Thread.sleep(2000);
	 WebElement nextelem= driver.findElement(By.xpath("//body/div[1]/div[1]/div[2]/div[1]/div[2]/div[2]/div[2]/form[1]/div[1]/div[2]/ul[1]/li[7]/a[1]"));
	js.scrollIntoViewAndClick(nextelem);
	 Thread.sleep(3000);
	 */
	 //JavascriptExecutor js = (JavascriptExecutor)driver; 
	// js=new JavascriptHelper(driver);
	//js.executeScript(script: "document.querySelector('//body/div[1]/div[1]/div[2]/div[1]/div[2]/div[2]/div[2]/form[1]/div[1]/div[2]/ul[1]/li[7]/a[1]').scrollBy(0.200)");
	 
	 
	 // js.executeScript("arguments[0].scrollIntoView(true)", tableElement);
	  
 // }
//*/
  @AfterMethod
  public void Logout() throws InterruptedException
  {
	  LogoutPage logout=new LogoutPage(driver);
	  logout.clickusericon();
	  logout.clickLogout();
	  Thread.sleep(2000);
  }
}
