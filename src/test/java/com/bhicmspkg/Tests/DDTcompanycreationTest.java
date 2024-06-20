package com.bhicmspkg.Tests;

import java.awt.Robot;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import org.apache.commons.lang.RandomStringUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.ClientPage;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.ProjectcreationPage;
import com.bhicmspkg.TestBase.TestBase;
import com.bhicmspkg.Utility.XLUTILS;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;

public class DDTcompanycreationTest extends TestBase{
	Masterpage mstr;
	 CompanyPage cmppge;
	 Robot robo;
	 LogoutPage logout;
	 Config con;
	private static Logger loger=LoggerHelper.getLogger(DDTcompanycreationTest.class);
	
	 @BeforeMethod
	  public void Login() throws InterruptedException, IOException {
		  LoginPage bhilogin=new LoginPage(driver);
		  Config con=new Config(pr);
		  bhilogin.Login(con.Getusername(), con.Getpassword());
		  bhilogin.clickloginbtn();
		  Thread.sleep(4000);
		  loger.info("--------Login is doing------------");
		  loger.info("==============login is sucessful=========================");
		 boolean status=bhilogin.verifysuccessfull();
		  	  if(status==true){
				Assert.assertTrue(true);
				Thread.sleep(2000);
				
				loger.info("==============login is sucessful=========================");
				
			}
			else{
				captureScreen(driver,"loginTest");
				 // Assert.assertTrue(false);
				Assert.assertTrue(false, "==============login is not sucessful=========================");
			}
		  	
		}
		 
  @Test(dataProvider ="Companycreation")
  public void AssignedTask(String Companyname,String Pincode,String Phone,String Email,String CompanyGSTNo,String CompanyTolerance,
		  String SubcontractorPaymentLimit) throws InterruptedException, IOException
  {
	  con=new Config(pr);
	  mstr=new Masterpage(driver);
	 mstr.clicksettingsmenu();
	 loger.info("----------user click settings-----------");
	 cmppge=new CompanyPage(driver);
	 cmppge.clickcompany();
	 loger.info("----------user click company-----------");
	 Thread.sleep(2000);
	 cmppge.clickaddcompany();
	 Thread.sleep(2000);
	 loger.info("----------user click add company-----------");
	 LocalDate Today_date=java.time.LocalDate.now();	
	 //String companyname="QACMSCMP"+RandomStringUtils.randomAlphabetic(2)+"_"+ Today_date;
	// String companyname="CMScmp"+"_"+ Today_date;;
	 String companyname=Companyname+"_"+ Today_date;
		//BHI Test Company
	// String companyname=cmppge.getlastcmpnyname();
	 cmppge.typecompanynme(companyname);
	 loger.info("----------user type company name-----------");
	 Thread.sleep(2000);
	 cmppge.typecmpnypincode(Pincode+RandomStringUtils.randomNumeric(4));
	 Thread.sleep(2000);
	 loger.info("----------user type company pincode-----------");
	 cmppge.typecmpnyphone(Phone+RandomStringUtils.randomNumeric(1));
	 Thread.sleep(2000);
	 loger.info("----------user type company phone number-----------");
	 JavascriptHelper js=new JavascriptHelper(driver);
	 js.scrollDownByPixel();
	 Thread.sleep(2000);
	 cmppge.typecmpnyemail(Email+RandomStringUtils.randomAlphabetic(2)+"@email.com");
	 Thread.sleep(2000);
	 loger.info("----------user type company company email-----------");
	 //cmppge.typecmpnyGSTno("BC"+RandomStringUtils.randomAlphabetic(3));
	 cmppge.typecmpnyGSTno(CompanyGSTNo);
	 Thread.sleep(2000);
	 loger.info("----------user type company GST no-----------");
	 cmppge.typecmpnytolerance(CompanyTolerance+RandomStringUtils.randomNumeric(4));
	 Thread.sleep(2000);
	 loger.info("----------user type company tolerance-----------");
	 cmppge.typesubcntrpaylmt(RandomStringUtils.randomNumeric(4));
	 Thread.sleep(2000);
	 loger.info("----------user type company subcntr payment limit-----------");
	 cmppge.clickcmpnypopermission();
	 loger.info("----------user click company PO permission-----------");
	 cmppge.typecmpnyexp();
	 Thread.sleep(2000);
	 String subcntremailnotuser=con.GetAssignedusername();
	 cmppge.clicksubcontremailnot1(subcntremailnotuser);
	 Thread.sleep(2000);
	 //clicksubcontremailnot(subcntremailnotuser);
	 
	loger.info("-----------click subcontractor email notification user----------------");
	// cmppge.clicksubcntremailnotification();
	// loger.info("----------user click subcntractor email notification-----------");
	//clickPOemailnot();
	cmppge.clickPOemailnot1(subcntremailnotuser);
	Thread.sleep(2000);
	 loger.info("----------user click PO email notification-----------");
	 cmppge.typedescription("company description");
	 Thread.sleep(2000);
	 loger.info("----------user type company description-----------");
	 cmppge.typecmpnyaddress("Orient Square, 2nd floor, Sahodaran Ayyappan Rd, Kadavanthra Junction, Kochi, Kerala 682020");
	 loger.info("----------user type company address-----------");
	// clickinvoiceemailnot();
	cmppge.clickinvoiceemailnot1(subcntremailnotuser);
	 Thread.sleep(2000);
	 loger.info("----------user click invoice email notification----------");
	 cmppge.clickcmpnycreatebtn();
	 loger.info("----------user click cmpny create button---------");
	 Thread.sleep(2000);
	 String Newcmpny=getcompanyname(companyname);
	 Thread.sleep(2000);
	 if(companyname.equals(Newcmpny))
	 {
		 loger.info("-----Company creation successfully done!!------------");
		 Assert.assertTrue(true);
	 }
	 else
	 {
		 loger.info("-----Company creation failed------------");
		 Assert.assertTrue(false,"--Something went wrong. Company creation failed!"); 
	 }
  }

 
  @DataProvider(name="Companycreation")
  public Object[][] getcompanydetails() throws InvalidFormatException, IOException, org.apache.poi.openxml4j.exceptions.InvalidFormatException
  {
	  String path=System.getProperty("user.dir")+ "/src/test/java/com/bhicmspkg/Testdata/AGAGCMS.xlsx";
	  loger.info("file is getting!!!!!");
		  int rowcnt=XLUTILS.getrowcount(path, "Companycreation");
		  int colcnt=XLUTILS.getcellcount(path, "Companycreation",1);
		  Object [][]Addcompanydetails=new Object[rowcnt][colcnt];
		  for(int i=1;i<=rowcnt;i++)
		   {
			  for(int j=0;j<colcnt;j++)
			  {
				  Addcompanydetails[i-1][j]=XLUTILS.getCellData(path, "Companycreation", i, j);
			  }
		  }
		  loger.info("Excel data is returned");
		  return Addcompanydetails;
  }
  @AfterMethod
  public void Verifysuccessful(ITestResult result) throws IOException, InterruptedException
  {
	 /*AT=new AssignedtaskPage(driver);
	  boolean taskstatus=AT.verifysuccessfull();
	  
	  Thread.sleep(2000);
		logger.info("-------Verifying "+result.getName()+ " -------");
		//Thread.sleep(2000);
		if(taskstatus==true)
		{
		logger.info("********"+result.getName() +" Details added successfully!!************");
		Thread.sleep(2000);
		logger.info("**********************************************************************************************************");
		Assert.assertTrue(true);
		}
	else
	{
	captureScreen(driver,result.getName());
	 // Assert.assertTrue(false);
	Assert.assertTrue(false, "********"+result.getName() +" Details added  failed!!************");
	}*/
		Thread.sleep(2000);
		LogoutPage logout=new LogoutPage(driver);
		logout.clickusericon();
		Thread.sleep(2000);
		logout.clickLogout();
		Thread.sleep(2000);
		driver.get("http://stagev2.agacinteriors.xyz/index.php?");
  }
 public String getcompanyname(String cmpname)
	 {
		 String cmpanyname=null;
		 
		 List<WebElement> cmpnynames=driver.findElements(By.xpath("//table//tbody//tr//td[2]"));
		 for(WebElement we:cmpnynames)
		 { 
			 cmpanyname=we.getText();			 
			 try {
			if(cmpname.equals(we.getText()))
			{
			 System.out.println(we.getText());
			//Assert.assertTrue(true);
			loger.info("------------company creation successfully!!!--------------------------");
			}}
			 catch(Exception ex)
			 {
				 Assert.assertTrue(false,"----------something went wrong, company cannot create-----------------------");
			 }
		 
		 }
		 return cmpanyname;
	 }
}
