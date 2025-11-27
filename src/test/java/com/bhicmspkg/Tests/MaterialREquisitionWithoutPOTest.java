package com.bhicmspkg.Tests;

import java.io.IOException;

import org.apache.commons.lang.RandomStringUtils;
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
import com.bhicmspkg.Pages.ConsumptionRequestPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.TestBase.TestBase;
import com.bhicmspkg.Utility.XLUTILS;

public class MaterialREquisitionWithoutPOTest  extends TestBase
{	
 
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
  
@Test(dataProvider ="Basicdata", priority = 1)
public void CreateMRbase (String Company,String Project, String Task) throws InterruptedException
{
	  con=new Config(pr);
	  String projectname=con.Getactionproject();
	  String companyname=con.Getcompanyname();
	  String warehousename=con.getwarehousename();
	  String Taskname=con.Getmrtaskname();
	  MaterialRequisitionPage1 MR=new MaterialRequisitionPage1(driver);
	  MR.clickpurchasemenu();
	  Thread.sleep(2000);
	  MR.clickmaterialrequisition();
	  MR.clickaddmaterialrequisition();
	  Thread.sleep(2000);
	  MR.Selcompany(Company);
	  Thread.sleep(2000);
	  MR.SelMRproject(Project);
	  MR.Typetaskdescription(Task);
	  MR.clickcreatemrbtn();
	}

@Test( dataProvider ="MRCreation",  priority = 2)
  public void CreateMaterialRequisition(String Material,String Unit, String Quantity,String Date,String Remarks) throws InterruptedException  
  {
	  con=new Config(pr);
	  String projectname=con.Getactionproject();  
	  MaterialRequisitionPage1 MR=new MaterialRequisitionPage1(driver);
	  MR.clickpurchasemenu();
	  Thread.sleep(2000);
	  MR.clickmaterialrequisition();
	  MR.filterMRproject(projectname);
	  MR.selMRfrom("ACCOUNTS");
	  Thread.sleep(2000);
	  MR.clickEditmaterialrequisition();
	  MR.selrequisitionitem(Material);
	  Thread.sleep(2000);
	  MR.selrequisitionunit("nos");
	  Thread.sleep(2000);
	  MR.Typemrquantity(Quantity);
	  //MR.Typemrrequisitiondate(Date);
	  MR.Typemrrmks("mr test");
	  MR.clickmrcreatebtn();
	  Thread.sleep(2000);
  }
@Test(priority = 3)
public void CreateBillWithoutPO() throws InterruptedException
{
	 con=new Config(pr);
	  String projectname=con.Getactionproject();
	  String companyname=con.Getcompanyname();
	  String warehousename=con.getwarehousename();
	  String vendorname=con.Getvendorname();
	  MaterialRequisitionPage1 MR=new MaterialRequisitionPage1(driver);
	  MR.clickpurchasemenu();
	  Thread.sleep(2000);
	  MR.clickmaterialrequisition();
	  MR.filterMRproject(projectname);
	  MR.selMRfrom("ACCOUNTS");
	  Thread.sleep(2000);
	  MR.clickAddPOMR();
	  MR.clickMRitemcheckbox();
	  MR.ClickaddbillwithoutPO();
	  MR.selcompanymrWPO(companyname);
	  MR.selprojectmrWPO(projectname);
	  MR.selexpheadmrWPO("ceiling");
	  MR.selvendormrWPO(vendorname);
	  MR.selwarehousemrWPO(warehousename);
	  MR.Typemrbillno("CT"+org.apache.commons.lang3.RandomStringUtils.randomNumeric(3));
	  MR.Typemrdescr("test mr");
	  MR.Clickmrsavewpobtn();
	  
}

@Test(priority = 4)
public void CreateBillitemsWithoutPO() throws InterruptedException
{
	 con=new Config(pr);
	  String projectname=con.Getactionproject();
	  String companyname=con.Getcompanyname();
	  String warehousename=con.getwarehousename();
	  String vendorname=con.Getvendorname();
	  MaterialRequisitionPage1 MR=new MaterialRequisitionPage1(driver);
	  MR.clickpurchasemenu();
	  Thread.sleep(2000);
	  MR.clickmaterialrequisition();
	  MR.filterMRproject(projectname);
	  MR.selMRfrom("ACCOUNTS");
	  Thread.sleep(2000);
	  MR.clickAddPOMR();
	  MR.Clickaddbillitemrbtn();
	  MR.selbillitemsmrWPO();
	  MR.additemquantity();
	  MR.additemrate();
	  MR.selbillunitmrWPO();
	  Thread.sleep(2000);
	  MR.clickmrbillsavebtn();
}
@DataProvider(name="Basicdata")
public Object[][] BasicDetails() throws InvalidFormatException, IOException
{
	  String path=System.getProperty("user.dir")+ "/src/test/java/com/bhicmspkg/Testdata/CMS.xlsx";
	  logger.info("file is getting!!!!!");
		  int rowcnt=XLUTILS.getrowcount(path, "BasicDetails");
		  int colcnt=XLUTILS.getcellcount(path, "BasicDetails",1);
		  Object [][]BasicDetails=new Object[rowcnt][colcnt];
		  for(int i=1;i<=rowcnt;i++)
		   {
			  for(int j=0;j<colcnt;j++)
			  {
				  BasicDetails[i-1][j]=XLUTILS.getCellData(path, "BasicDetails", i, j);
			  }
		  }
		  logger.info("Excel data is returned");
		  return BasicDetails;
	  
}
  
  @DataProvider(name="MRCreation")
  public Object[][] MaterialRequisition() throws InvalidFormatException, IOException
  {
	  String path=System.getProperty("user.dir")+ "/src/test/java/com/bhicmspkg/Testdata/CMS.xlsx";
	  logger.info("file is getting!!!!!");
		  int rowcnt=XLUTILS.getrowcount(path, "MaterialRequisition");
		  int colcnt=XLUTILS.getcellcount(path, "MaterialRequisition",1);
		  Object [][]MRdetails=new Object[rowcnt][colcnt];
		  for(int i=1;i<=rowcnt;i++)
		   {
			  for(int j=0;j<colcnt;j++)
			  {
				  MRdetails[i-1][j]=XLUTILS.getCellData(path, "MaterialRequisition", i, j);
			  }
		  }
		  logger.info("Excel data is returned");
		  return MRdetails;
	  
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
