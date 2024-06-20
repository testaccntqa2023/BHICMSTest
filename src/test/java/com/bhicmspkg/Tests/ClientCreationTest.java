package com.bhicmspkg.Tests;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.IOException;
import org.apache.commons.lang.RandomStringUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.ClientPage;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.TestBase.TestBase;
public class ClientCreationTest extends TestBase {
	private static Logger logger=LoggerHelper.getLogger(ClientCreationTest.class);
	Config con;
	ClientPage clientpg;
	Masterpage mstrpge;
	JavascriptHelper js;//=new JavascriptHelper(driver);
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
  @Test
  public void ClientCreation() throws InterruptedException, AWTException, IOException {
	 /*
	  
	  mstrpge.clicksettingsmenu();
	  Thread.sleep(2000);
	  logger.info("--------click settings menu-----------------");
	  CompanyPage cmpge=new CompanyPage(driver);
	  cmpge.clickcompany();
	  String lastcmpname=cmpge.getlastcmpnyname();
	  */
	  Config con=new Config(pr);
	  String cmpnyname=con.Getcompanyname();
	  mstrpge=new Masterpage(driver);
	  mstrpge.clicksettingsmenu();
	  clientpg=new ClientPage(driver);
	  clientpg.clickclientsettings();
	  Thread.sleep(2000);
	Robot robo=new Robot();
	  robo.keyPress(KeyEvent.VK_CONTROL);
	  robo.keyPress(KeyEvent.VK_MINUS);
	  robo.keyRelease(KeyEvent.VK_CONTROL);
	  robo.keyRelease(KeyEvent.VK_MINUS);
	  Thread.sleep(3000);
	  clientpg.clickaddclient();
	  //clientpg.switchclientfr();
	  Thread.sleep(3000);
	  String clientname="NET core";
	  Thread.sleep(2000);
	  clientpg.typeclientname(clientname);
	  Thread.sleep(2000);
	  clientpg.selclienttype("Corporates");
	  Thread.sleep(2000);
	  clientpg.typeclientphone();
	  Thread.sleep(2000);
	  clientpg.typeclientaddr("Karnataka");
	  Thread.sleep(2000);
	  clientpg.typeclientemail("nimhans@bhi.com");
	  Thread.sleep(2000);
	  JavascriptHelper js=new JavascriptHelper(driver);
	  js.scrollDownByPixel();
	  Thread.sleep(2000);
	  clientpg.typeclientgstno("10AABCU9603R1Z2");
	  Thread.sleep(2000);
	  //clientpg.clickclientstatus();
	  //Thread.sleep(2000);
	  con=new Config(pr);
	 clientpg.clickallcmpny(cmpnyname);
	  Thread.sleep(2000);
	  clientpg.typedescr("client descr"+RandomStringUtils.randomAlphabetic(2));
	  Thread.sleep(2000);
	  clientpg.clickcreatebutton();
	  Thread.sleep(2000);
	 String createdclient=clientpg.getgrdclientname(clientname);
	 Thread.sleep(2000);
	  if(clientname.equals(createdclient))
	  {
		  logger.info("--------client created successfully------------");
		  Thread.sleep(2000);
		  Assert.assertTrue(true);
	  }
	  else
	  {
		  captureScreen(driver,"Client creation Test");
		  Thread.sleep(2000);
		  logger.info("--------client created failed!!--------------------");
		  Thread.sleep(2000);
		  Assert.assertTrue(false, "client creation failed");
	  }
  }
  public void selectcompany() throws InterruptedException
  {
  	
  	 int compnycnt=driver.findElements(By.xpath("//*[@class='col-md-6']//ul[@class='checkboxList']//span[@id='Clients_company_id']//li")).size();
  	 int cmpcnt=compnycnt;
  		WebElement chkbox=driver.findElement(By.xpath("//*[@id='Clients_company_id']//li["+cmpcnt+"]//label//input"));
  		JavascriptExecutor e =(JavascriptExecutor)driver;
         e.executeScript("arguments[0].click();", chkbox);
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
