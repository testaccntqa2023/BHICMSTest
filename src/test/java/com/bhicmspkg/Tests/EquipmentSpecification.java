package com.bhicmspkg.Tests;

import java.io.IOException;

import org.apache.log4j.Logger;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.EquipmentSpecificationPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.TestBase.TestBase;
import com.bhicmspkg.Utility.XLUTILS;

public class EquipmentSpecification extends TestBase{
	
	private static Logger logger=LoggerHelper.getLogger(MaterialREquisitionWithoutPOTest.class);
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
	@Test(dataProvider ="EquipmentCreation")
	public void CreateBillWithoutPO(String equipmname,String Unit,String Speciifcation) throws InterruptedException
	{
		/*
		 * con=new Config(pr); String projectname=con.Getactionproject(); String
		 * companyname=con.Getcompanyname(); String
		 * warehousename=con.getwarehousename(); String vendorname=con.Getvendorname();
		 */
		 Masterpage mp=new Masterpage(driver);
		 mp.clicksettingsmenu();
		 mp.clickequipments();
		 EquipmentSpecificationPage eqp=new EquipmentSpecificationPage(driver);
		 eqp.clickaddequipments();
		 eqp.Typeequipmentname(equipmname);
		 eqp.selequipunit("Nos.");
		 eqp.clickcreateequipmentspecfield();
		 eqp.selequipspec(Speciifcation);
		 eqp.clickequipcreatebtn();
		 
	}
	@Test(dataProvider ="EquipmentspecCreation",enabled = false  )
	public void Addequipmentspecification(String equipmname,String Unit,String Speciifcation)
	{
		 Masterpage mp=new Masterpage(driver);
		 mp.clicksettingsmenu();
		 mp.clickequipmentspec();
		 EquipmentSpecificationPage eqp=new EquipmentSpecificationPage(driver);
		 eqp.clickaddequipmentspecbtn();
		 eqp.typeequipspecname(Speciifcation);
		 eqp.clickcreateequipmentspecbtn();
	}
	@DataProvider(name="EquipmentCreation")
	  public Object[][] EquipmentSpecification() throws InvalidFormatException, IOException
	  {
		  String path=System.getProperty("user.dir")+ "/src/test/java/com/bhicmspkg/Testdata/CMS.xlsx";
		  logger.info("file is getting!!!!!");
			  int rowcnt=XLUTILS.getrowcount(path, "Equipmentspec");
			  int colcnt=XLUTILS.getcellcount(path, "Equipmentspec",1);
			  Object [][]Equipmentdetails=new Object[rowcnt][colcnt];
			  for(int i=1;i<=rowcnt;i++)
			   {
				  for(int j=0;j<colcnt;j++)
				  {
					  Equipmentdetails[i-1][j]=XLUTILS.getCellData(path, "Equipmentspec", i, j);
				  }
			  }
			  logger.info("Excel data is returned");
			  return Equipmentdetails;
		  
	  }
	@AfterMethod
	public void Logout(ITestResult tr) throws InterruptedException
	{
		  LogoutPage logout=new LogoutPage(driver);
		  logout.clickusericon();
		  logout.clickLogout();
		  impliciteWait(30);
	}
}
