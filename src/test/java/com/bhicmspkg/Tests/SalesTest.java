package com.bhicmspkg.Tests;

import java.awt.AWTException;
import java.awt.Robot;
import java.io.IOException;
import java.time.LocalDate;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.AlertHelper;
import com.bhicmspkg.Helper.Dateselectionhelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.ClientPage;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.HomePage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.ProjectcreationPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.SalesPage;
import com.bhicmspkg.Pages.SubcontractorPage;
import com.bhicmspkg.Pages.UserPage;
import com.bhicmspkg.Pages.WarehousePage;
import com.bhicmspkg.TestBase.TestBase;

public class SalesTest extends TestBase{
	 Masterpage mstr;
	 Robot robo;
	 LogoutPage logout;
	 Config con;
	 UserPage userpge;
	 PurchasePage puchpge;
	 JavascriptHelper js;
	 WarehousePage whse;
	 SubcontractorPage subcntr;
	 AlertHelper alert;
	 HomePage hmpge;
	 ProjectcreationPage pjtpge;
	 CompanyPage cmpnypge;
	 SalesPage salespge;
	 private static Logger logger=LoggerHelper.getLogger(SalesTest.class);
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
	 
  @Test
  public void AddSalesquotation() throws InterruptedException, AWTException 
  {
	  
	  mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 impliciteWait(30);
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 impliciteWait(30);
		 pjtpge=new ProjectcreationPage(driver);
		 pjtpge.clicksettingspjt();
		 impliciteWait(30);
		 String pjtnme=pjtpge.getlastprojectname();
		 impliciteWait(30);
		 ClientPage clintpge=new ClientPage(driver);
		 mstr.clicksettingsmenu();
		 clintpge.Gotoclientpage();
		 String clientname=clintpge.Getclientname(cmpnyname);
		  salespge=new SalesPage(driver);
		 salespge.clickSalesmenu();
		 impliciteWait(30);
		 salespge.clickquotation();
		 impliciteWait(30);
		 salespge.clickaddquotation();
		 impliciteWait(30);
		 salespge.selcmpny(cmpnyname);
		 impliciteWait(30);
		 salespge.selclient(clientname);
		 impliciteWait(30);
		 salespge.selproject(pjtnme);
		 impliciteWait(30);
		 salespge.typequotno();
		impliciteWait(30);
		salespge.typetotalpjtcost();
		impliciteWait(30);
		
		/*
		salespge.typepaymntstge();
		impliciteWait(30);
		salespge.typepaymntpercentage();
		impliciteWait(30);
		salespge.typepaymntamount();
		impliciteWait(30);
		salespge.clickaddbtn();
		impliciteWait(30);
		*/
		
  }
	
  @Test
  public void Addpaymentstage() throws InterruptedException, AWTException
  {
	  
	  mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 impliciteWait(30);
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 impliciteWait(30);
		 pjtpge=new ProjectcreationPage(driver);
		 pjtpge.clicksettingspjt();
		 impliciteWait(30);
		 String pjtnme=pjtpge.getlastprojectname();
		 impliciteWait(30);
	  salespge=new SalesPage(driver);
		 salespge.clickSalesmenu();
		 impliciteWait(30);
		 salespge.clickquotation();
		 impliciteWait(30);
		 salespge.ClickEdit(cmpnyname, pjtnme);
		 impliciteWait(30);
		 salespge.typepaymntstge();
			impliciteWait(30);
			salespge.typepaymntpercentage();
			impliciteWait(30);
			//salespge.typepaymntamount();
			//impliciteWait(30);
			salespge.clickaddbtn();
			impliciteWait(30);
  }
  
	 
  @Test
  public void ConvertTOInvoice() throws InterruptedException, AWTException
  {
	  mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 impliciteWait(30);
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 impliciteWait(30);
		 pjtpge=new ProjectcreationPage(driver);
		 pjtpge.clicksettingspjt();
		 impliciteWait(30);
		 String pjtnme=pjtpge.getlastprojectname();
		 impliciteWait(30);
	  salespge=new SalesPage(driver);
		 salespge.clickSalesmenu();
		 impliciteWait(30);
		 salespge.clickquotation();
		 impliciteWait(30);
		 salespge.ClickEdit(cmpnyname, pjtnme);
		 impliciteWait(30);
		 salespge.ClickActionmenuOnsalesTable();
		 impliciteWait(30);
		 salespge.clickconverttoInvoice();
		 impliciteWait(30);
		 salespge.clickSalesmenu();
		 impliciteWait(30);
		 salespge.clickSalesoption();
		 impliciteWait(30);
		 HomePage homepge=new HomePage(driver);
			homepge.switchWindow();
			 salespge=new SalesPage(driver);
			salespge.clicksalessavebtn();
		 
  }
  @Test
	 public void addSavestatusofsalesInvoice() throws InterruptedException
	 {
		 cmpnypge=new CompanyPage(driver);
		 String cmpnyname=cmpnypge.Getcompanyname();
		 impliciteWait(30);
		 System.out.println("company name "+cmpnyname);
		 impliciteWait(30);
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 impliciteWait(30);
		 pjtpge=new ProjectcreationPage(driver);
		 pjtpge.clicksettingspjt();
		 impliciteWait(30);
		 String pjtnme=pjtpge.getlastprojectname();
		 impliciteWait(30);
		 SalesPage salespge=new SalesPage(driver);
		 salespge.clickSalesmenu();
		 impliciteWait(30);
		 salespge.clicksalessalesmenu();
		 impliciteWait(30);
		 String Invoiceno=salespge.ClickDraftToSaveStatus();
		
	 }
  /*
  @Test
  public void Addsalesinvoice() throws InterruptedException
  {
	  mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 impliciteWait(30);
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 impliciteWait(30);
		 pjtpge=new ProjectcreationPage(driver);
		 pjtpge.clicksettingspjt();
		 impliciteWait(30);
		 String pjtnme=pjtpge.getlastprojectname();
		 impliciteWait(30);
		 salespge=new SalesPage(driver);
		 salespge.clickSalesmenu();
		 impliciteWait(30);
		 salespge.clicksalesinvoice();
		 salespge.clickaddtimeentry();
		 
  }
  //salespge.typedate(date);
		// impliciteWait(30);
	/*	 salespge.typedescription();
		 impliciteWait(30);
		 salespge.typehsncode();
		 impliciteWait(30);            
		 salespge.typequantity();
		 impliciteWait(30);
		 salespge.typeunit();
		 impliciteWait(30);
		 salespge.typerate();
		 impliciteWait(30);
		 salespge.typesgst();
		 impliciteWait(30);
		 salespge.typecgst();
		 impliciteWait(30);
		 salespge.typeigst();
		 impliciteWait(30);
		 salespge.clicksavebutton();
		 impliciteWait(30);*/
//salespge.typequotno();
	 //impliciteWait(30);
	 /*
	 LocalDate todaydate=java.time.LocalDate.now();
		impliciteWait(30);
		 System.out.println("Today date is "+todaydate);
		 impliciteWait(30);
		 String [] Date=todaydate.toString().split("[-]");
		 impliciteWait(30);
		 String year=Date[0].toString();
		 impliciteWait(30);
		 //System.out.println("year is "+year);
		 String month=Date[1].toString();
		 impliciteWait(30);
		 //System.out.println("month is "+month);
		 String day=Date[2].toString();
		 impliciteWait(30);
	 */
     	//--String date1=salespge.getdateformat();
	       //--salespge.typedate(date1);
	// salespge.selecttaskstartdate(day,month,year);
	 //--impliciteWait(30);
  
  
  public String getdateformat() throws InterruptedException
	{
		LocalDate todaydate=java.time.LocalDate.now();
		impliciteWait(30);
		 System.out.println("Today date is "+todaydate);
		 impliciteWait(30);
		 String [] Date=todaydate.toString().split("[-]");
		 impliciteWait(30);
		 String year=Date[0].toString();
		 impliciteWait(30);
		 //System.out.println("year is "+year);
		 String month=Date[1].toString();
		 impliciteWait(30);
		 //System.out.println("month is "+month);
		 String day=Date[2].toString();
		 impliciteWait(30);
		// String date=day+"-"+month+"-"+year;
		 return day+"-"+month+"-"+year;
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
