package com.bhicmspkg.Tests;

import org.testng.annotations.Test;

import java.io.IOException;
import java.time.Duration;

import org.apache.log4j.Logger;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.ConsumptionRequestPage;
import com.bhicmspkg.Pages.EquipmentEntriesPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.TestBase.TestBase;
import com.bhicmspkg.Utility.XLUTILS;

public class EquipmentEntriesTest extends TestBase
{	
 
private static Logger logger=LoggerHelper.getLogger(ConsumptionRequestTest.class);
Config con;
@BeforeMethod
 public void Login() throws InterruptedException, IOException {
	  LoginPage bhilogin=new LoginPage(driver);
	  Config con=new Config(pr);
	  bhilogin.Login(con.Getusername(), con.Getpassword());
	  bhilogin.clickloginbtn();
	  impliciteWait(40);
	  logger.info("--------Login is doing------------");
	  
	 boolean status=bhilogin.verifysuccessfull();
	  	  if(status==true){
	  		Assert.assertTrue(true);
			impliciteWait(30);
			logger.info("==============login is sucessful=========================");
			
		}
		else{
			captureScreen(driver,"loginTest");
			 // Assert.assertTrue(false);
			Assert.assertTrue(false, "==============login is not sucessful=========================");
		}
}
  @Test(priority = 1)
  public void CreateEquipmententries() throws InterruptedException 
  {
	  
	  con=new Config(pr);
	  String projectname=con.Getactionproject();
	  String companyname=con.Getcompanyname();
	  String subcntrname=con.Getsubcontractorname();
	  EquipmentEntriesPage equipge=new EquipmentEntriesPage(driver);
	  equipge.clickrmsmenu();
	  equipge.ClickEquipmentEntries();
	  equipge.clickAddequipmententrybtn();
	  equipge.selequipmentcompany(companyname);
	  equipge.selequipmentpjt(projectname);
	  equipge.selequipmentsubcntr(subcntrname);
	  equipge.selequipmentexphead("Transportation");
	  equipge.typeequipdescr();
	  equipge.typeequipdate();
	  equipge.selequipmentname("JCB");
	  equipge.selequipmentunit("nos");
	  equipge.Typeequipqntity("1");
	 // equipge.typeequipmntrate();
	  equipge.clickequipmntadd();
	  logger.info("Equipment Entries created successfully!!");
  }
  @Test(priority = 2)
  public void EquipmentEntriesEdit()
  {
	  con=new Config(pr);
	  String projectname=con.Getactionproject();
	  String warehousename=con.getwarehousename();
	  EquipmentEntriesPage equipge=new EquipmentEntriesPage(driver);
	  equipge.GotoEquipmententriesList();
	  equipge.EditEquipmentEntries(projectname);
  }
  
  @Test(priority = 3)
  public void ApproveEquipmentEntries()
  {
	  con=new Config(pr);
	  String projectname=con.Getactionproject();
	  EquipmentEntriesPage equipge=new EquipmentEntriesPage(driver);
	  equipge.GotoEquipmententriesList();
	  equipge.ApproveEquipmententries(projectname);
  }
  @Test(dataProvider ="EquipmentEntries")
  public void Equipmententrycreation(String Comapnyname,String Project, String 	Subcontractorname,String Expensehead,String	Description	,String Date,
		  							String	Equipment,String Unit,String Quantity,String Rate,String Status) throws InterruptedException, IOException
  {
	  con=new Config(pr);
	  System.out.println(Comapnyname);
	  EquipmentEntriesPage equipge=new EquipmentEntriesPage(driver);
	  equipge.clickrmsmenu();
	  equipge.ClickEquipmentEntries();
	  equipge.clickAddequipmententrybtn();
	  equipge.selequipmentcompany(Comapnyname);
	  equipge.selequipmentpjt(Project);
	  equipge.selequipmentsubcntr(Subcontractorname);
	  equipge.selequipmentexphead(Expensehead);
	  equipge.typeequipdescr();
	  equipge.typeequipdate();
	  equipge.selequipmentname(Equipment);
	  equipge.selequipmentunit(Unit);
	  equipge.Typeequipqntity(Quantity);
	  equipge.typeequipmntrate(Rate);
	  equipge.clickequipmntadd();
	  logger.info("Equipment Entries created successfully!!");
	  boolean status=equipge.verifysuccessfull();
	  if(status==true)
	  {
		  String path=System.getProperty("user.dir")+ "/src/test/java/com/bhicmspkg/Testdata/CMS.xlsx";
		  XLUTILS.setCellData(path, "EquipmentEntries", 1, 10, "Pass");
		//  logger.info("********"+result.getName() +" Details added successfully!!************");
			impliciteWait(30);
			logger.info("**********************************************************");
			Assert.assertTrue(true);
	  }
	  else
	  {
		 
		 // captureScreen(driver,result.getName());
			 // Assert.assertTrue(false);
			//Assert.assertTrue(false, "********"+result.getName() +" Details added  failed!!************");
		  Assert.assertTrue(false);
	  }
	  
  }
  
  @DataProvider(name="EquipmentEntries")
  public Object[][] getequipmentdata() throws  IOException, InvalidFormatException
  {
	  String path=System.getProperty("user.dir")+ "/src/test/java/com/bhicmspkg/Testdata/CMS.xlsx";
	  logger.info("file is getting!!!!!");
		  int rowcnt=XLUTILS.getrowcount(path, "EquipmentEntries");
		  int colcnt=XLUTILS.getcellcount(path, "EquipmentEntries",1);
		  Object [][]EquipmentEntries=new Object[rowcnt][colcnt];
		  for(int i=1;i<=rowcnt;i++)
		   {
			  for(int j=0;j<colcnt;j++)
			  {
				  EquipmentEntries[i-1][j]=XLUTILS.getCellData(path, "EquipmentEntries", i, j);
			  }
		  }
		  logger.info("Excel data is returned");
		  return EquipmentEntries;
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
