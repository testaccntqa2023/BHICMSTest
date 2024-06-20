package com.bhicmspkg.Tests;

import java.awt.AWTException;
import java.awt.Robot;
import java.io.IOException;
import java.time.LocalDate;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.DayBookPage;
import com.bhicmspkg.Pages.HomePage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.PurchaseItemMasterPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.ReportDownloadPage;
import com.bhicmspkg.Pages.SubcontractorPage;
import com.bhicmspkg.Pages.UserPage;
import com.bhicmspkg.Pages.VendorPage;
import com.bhicmspkg.TestBase.TestBase;

public class VendorReportValidations extends TestBase{
	PurchaseItemMasterPage purchasemstr;
	CompanyPage cmppge;
	 Robot robo;
	 LogoutPage logout;
	 Config con;
	 UserPage userpge;
	 Masterpage mstr;
	 ReportDownloadPage rptdwnld;
	 SubcontractorPage subcntr;
	 VendorPage vndrpage;
	 CompanyPage cmpnypge;
	 HomePage homepge;
	 JavascriptHelper js;
	 String vndrpaymnttranid;
	 String vndrchqno;
	 String transactiontype;
	 VendorTest vndrtst;
	 PurchasePage puchpge;
	 DaybookTest daybktest;
	 DayBookPage daybookpge;
	private static Logger logger=LoggerHelper.getLogger(VendorReportValidations.class);
	
	 @BeforeMethod
	  public void Login() throws InterruptedException, IOException {
		  LoginPage bhilogin=new LoginPage(driver);
		  Config con=new Config(pr);
		  bhilogin.Login(con.Getusername(), con.Getpassword());
		  bhilogin.clickloginbtn();
		  impliciteWait(30);
		  logger.info("--------Login is doing------------");
		  logger.info("==============login is sucessful=========================");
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
	
	///*
	 @Test
 public void VendorPaymentreportValidation_ChequeorOnline() throws InterruptedException, AWTException, IOException
    {
 		// vndrpage.getbankname(cmpnyname);
		 /*
		 Masterpage mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 CompanyPage cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 impliciteWait(30);
		 System.out.println("company name "+cmpnyname);
		 impliciteWait(30);
		 VendorPage vndrpage=new VendorPage(driver);
		  vndrpage.clickvendorsmenu();
		  impliciteWait(30);
		  vndrpage.clickvendorslist();
		  impliciteWait(30);
		  vndrpage.serchcompany(cmpnyname);
		  impliciteWait(30);
		  String vndrnme=vndrpage.getvendorname(cmpnyname);
		  */
		 Config con=new Config(pr);
		  String cmpnyname=con.Getcompanyname();
		 Thread.sleep(2000);
		 System.out.println("company name "+cmpnyname);
		 Thread.sleep(2000); 
		 String pjtname=con.Getactionproject();
		 String vndrname =con.Getvendorname();
		  vndrpage.GetVendorpaymntReport();
		  rptdwnld=new ReportDownloadPage(driver);
		  //rptdwnld.Vendorpaymntfilter(vndrnme,cmpnyname);
		  LocalDate fromdate=java.time.LocalDate.now();
			 impliciteWait(30);
			 String [] Date=fromdate.toString().split("[-]");
			 String year=Date[0].toString();
			 System.out.println("year is "+year);
			 String month=Date[1].toString();
			 System.out.println("month is "+month);
			 String day=Date[2].toString();
			 String fromdte=day+"-"+month+"-"+year;
		 rptdwnld.Vendorpaymntfilterwithdate(vndrname,cmpnyname,fromdte);
		 rptdwnld.clickvndrgobtn();
		 impliciteWait(30);
		 logger.info("-------user click go button-----------");
		 js=new JavascriptHelper(driver);
		 js.scrollDownVertically();
		 impliciteWait(30);
		 String vndrpaymnttxt1=driver.findElement(By.xpath("//table[@class='table vendor_table reconcil_table']//thead//tr//th[text()='Direct Vendor Payment']")).getText();
		 String currentrptamnt;
		 Double currentrptamnt1=0.00;
		 currentrptamnt=driver.findElement(By.xpath("//table[6][@class='table vendor_table reconcil_table']//tbody//th[4]//b[1]")).getText();
		  String currentrptamntre=currentrptamnt.replaceAll("[^0-9.]", "");
		  currentrptamnt1=(Double)Double.parseDouble(currentrptamntre.toString());
		  impliciteWait(30);
		  System.out.println("Present vendor report amount is "+currentrptamnt1); 
		//balance with TDS amount 
		  String vndrrptprebalancewithtdsamnt=driver.findElement(By.xpath("//table[1][@class='table vendor_table reconcil_table']//tfoot[1]//tr[1]//th[6]")).getText();
			String 	vndrrptprebalancewithtdsamnt1= vndrrptprebalancewithtdsamnt.replaceAll("[^0-9.-]", "");
			Double currbalancewithTDSamount=(Double)Double.parseDouble(vndrrptprebalancewithtdsamnt1.toString());
				  impliciteWait(30);
				  System.out.println("------------------------------------------"+"\n");
					 logger.info("Before Cash transaction Balance with TDS Amount  in the vendor payment report " +vndrrptprebalancewithtdsamnt);
					 impliciteWait(30);
				
		  
//Doing Vendor payment by CREDIT			  
		   vndrtst=new VendorTest();
		  vndrtst.VendorPaymentChequewithoutreconciliation();
		  impliciteWait(30);
		 vndrpage=new VendorPage(driver);
		 vndrpage.clickvendorsmenu();
		  impliciteWait(30);
		  vndrpage.clickvndrpayment();
		  impliciteWait(30);
		  String vndrpaymnttranid=vndrpage.Getvndrtranid();
		  impliciteWait(30);
		  String vndrchqno=vndrpage.Getchequeno();
		  impliciteWait(30);
		  String transactiontype=vndrpage.transactiontype();
		  impliciteWait(30);
		  if(transactiontype.equals("Cheque/Online Payment"))
		  {
		  rptdwnld=new ReportDownloadPage(driver);
		  rptdwnld.Clickreportmenu();
		  impliciteWait(30);
		  rptdwnld.clickvendrpaymntreport();
		  impliciteWait(30);
		 
		 // rptdwnld.Vendorpaymntfilter(vndrnme,cmpnyname);
		   rptdwnld.Vendorpaymntfilterwithdate(vndrname,cmpnyname,fromdte);
		 rptdwnld.clickvndrgobtn();
		 impliciteWait(30);
		 logger.info("-------user click go button-----------");
		 js=new JavascriptHelper(driver);
		 js.scrollDownVertically();
		 impliciteWait(30);
		 try {
		 String vndrpaymnttxt=driver.findElement(By.xpath("//table[11][@class='table vendor_table reconcil_table']//thead//tr//th[text()='Direct Vendor Payment']")).getText();
		 String prvndrreconcilamnt;
		 int prevndrreconcilamont=0;
		double newbalancewithTDS;
		 if(vndrpaymnttxt.contains("Direct Vendor Payment"))
		 	{
			  prvndrreconcilamnt=driver.findElement(By.xpath("//table[6][@class='table vendor_table reconcil_table']//tbody//th[4]//b[1]")).getText();
			  String prvndrreconcilamount=prvndrreconcilamnt.replaceAll("[^0-9.]", "");
			  prevndrreconcilamont=(int)Double.parseDouble(prvndrreconcilamount.toString());
			  impliciteWait(30);
			  System.out.println("Previous reconnciliation amount is "+prevndrreconcilamont);
			  homepge=new HomePage(driver);
			   homepge.clickhomebtn();
			   impliciteWait(30);
			   homepge.clickpendingreconciiation();
			   impliciteWait(30);
			   homepge.Reconciliationfilter(cmpnyname, vndrchqno, "Pending");
			   //get transaction id of vendor payment and reconciliation here and chk this condition
			   String vndrreconcitranid=homepge.Getvndrpaymnttransactionid();
			   impliciteWait(30);
			   if(vndrpaymnttranid.equals(vndrreconcitranid))
			   {
			  // int amnt=homepge.Getpendingreconciliationamnt();
				   String vndrreconamount=homepge.Getvndrpendreconamnt(vndrreconcitranid);
				   Double amnt=(Double)Double.parseDouble(vndrreconamount.toString());
				   System.out.println(" Pending Reconciliation amount is  "+amnt);
				   homepge.typereconciladddate();
				   impliciteWait(30);
				   js=new JavascriptHelper(driver);
				   js.scrollDownByPixel();
				   impliciteWait(30);
				     homepge.clicksavebutton();
					impliciteWait(30);
					logger.info("Reconciliation done successfully!!!");
					// String vndrreconchqno=homepge.getrecchqno_dlyexp1(cmpnyname, vndrchqno);
					Double reportamnt=prevndrreconcilamont+amnt;
				      impliciteWait(30);
				      System.out.println("Amount should be display in the vendor payment report = "+ reportamnt);
				      impliciteWait(30);
				      newbalancewithTDS=currbalancewithTDSamount-amnt;
				      System.out.println("BAlance TDS Amount should be display in the vendor payment report = "+newbalancewithTDS);
				      rptdwnld=new ReportDownloadPage(driver);
					  rptdwnld.Clickreportmenu();
					  impliciteWait(30);
					  rptdwnld.clickvendrpaymntreport();
					  impliciteWait(30);
					 // rptdwnld.Vendorpaymntfilter(vndrnme,cmpnyname);
					  
					  rptdwnld.Vendorpaymntfilterwithdate(vndrname,cmpnyname,fromdte);
					  impliciteWait(30);
					 rptdwnld.clickvndrgobtn();
					 impliciteWait(30);
					 logger.info("-------user click go button-----------");
					 js=new JavascriptHelper(driver);
					 js.scrollDownVertically();
					 impliciteWait(30);
					 String vndrpaymntafterrecontxt=driver.findElement(By.xpath("//table[11][@class='table vendor_table reconcil_table']//tbody[1]//tr[1]//th[4]//b[1]")).getText();
					 impliciteWait(30);
					 System.out.println("Vendor Payment Amount after reconciliation from the Report = "+vndrpaymntafterrecontxt);
					 String vndrpaymntafterrecontxt1=vndrpaymntafterrecontxt.replaceAll("[^0-9.]", "");
					 int AfRecoamnt=(int)Double.parseDouble(vndrpaymntafterrecontxt1.toString());
					 impliciteWait(30);
			//balance with TDS
			  String aftrbalancewithTDS=driver.findElement(By.xpath("//table[1][@class='table vendor_table reconcil_table']//tfoot[1]//tr[1]//th[6]")).getText();
					 impliciteWait(30);
					// System.out.println("Vendor Payment Amount after reconciliation from the Report = "+vndrpaymntafterrecontxt);
					 String aftrbalancewithTDS1=aftrbalancewithTDS.replaceAll("[^0-9.-]", "");
					 int Aftrbalancetdsamnt=(int)Double.parseDouble(aftrbalancewithTDS1.toString());
					 logger.info("____________________________________________");
					   logger.info("Expected amount should display in the balance with TDS is  = "+newbalancewithTDS);
					   logger.info("____________________________________________");
					 if(reportamnt==AfRecoamnt)
					 {
						 
						 logger.info("______________Cheque or online transaction____________________________");
						 logger.info("-----------------------------------------------------------------------");
						 logger.info("Existed amount in the report "+prevndrreconcilamont);
						 logger.info("-----------------------------------------------------------------------");
						 logger.info(" Pending Reconciliation amount is  "+amnt);
						 logger.info("-----------------------------------------------------------------------");
						 logger.info("Expected Amount should be display in the vendor payment report after reconciliation = "+ reportamnt);
						 logger.info("-----------------------------------------------------------------------------------------");
						 logger.info("Vendor Payment Amount after reconciliation from the Report = "+vndrpaymntafterrecontxt);
						  System.out.println("______________Cheque or online transaction____________________________");
						 System.out.println("-----------------------------------------------------------------------");
						 System.out.println("Existed amount in the report "+prevndrreconcilamont);
						 System.out.println("-----------------------------------------------------------------------");
						 System.out.println(" Pending Reconciliation amount is  "+amnt);
						 System.out.println("-----------------------------------------------------------------------");
						 System.out.println("Expected Amount should be display in the vendor payment report after reconciliation = "+ reportamnt);
						 System.out.println("-----------------------------------------------------------------------------------------");
						  System.out.println("Vendor Payment Amount after reconciliation from the Report = "+vndrpaymntafterrecontxt);
						 System.out.println("-----------------------------------------------------------------------");
						 Assert.assertTrue(true);
						  if(newbalancewithTDS==Aftrbalancetdsamnt)
						 {
							 newbalancewithTDS=currbalancewithTDSamount-amnt;
							 logger.info("____________________________________________________________________________");
							 logger.info("Before Cheque transaction Balance with TDS Amount  in the vendor payment report " +vndrrptprebalancewithtdsamnt);
							 logger.info("_______________________________________________________________________________");
							 logger.info("Vendor payment  credit transaction amount is  "+amnt);
							 logger.info("_________________________________________________________________________________");
							   logger.info("Expected  balance TDS Amount should display in the vendor payment report is  = "+newbalancewithTDS);
							   logger.info("_________________________________________________________________________________");
						
							 logger.info("_______________________________________________________________________________");
							   logger.info("Balance TDS Amount is displayed in the vendor payment report is   = "+newbalancewithTDS);
							   logger.info("_____________________________________________________________________________");
						 }
						 else
						 {
							 captureScreen(driver, "--Vendorpayment report balance with TDS amount shows mismatch --");
							 Assert.assertTrue(false, "--Vendorpayment report balance with TDS amountshows mismatch --");
						 }
					 }
					 else
					 {
						 captureScreen(driver, "--Vendorpayment report shows mismatch --");
						 Assert.assertTrue(false, "--Vendorpayment report shows mismatch --");
					 }
		 	     }
			   }
		      else 
			  {
		    	  
		 		 captureScreen(driver, "--Pending reconciliation does not exist--");
				  Assert.assertTrue(false, "--Pending reconciliation does not exist--");
			  }
		 	
		 }
		 catch(Exception exp)
		  {
			 Assert.assertTrue(true,"Direct vendor payment not exist");
			  Assert.assertTrue(false, "Vendor Payment not done with these filter option, choose other filter");
		  }
		  
  }
 }

	 @Test
	 public void VendorPaymentreportValidation_Cash() throws InterruptedException, AWTException, IOException
	  {/*
			 mstr=new Masterpage(driver);
			 mstr.clicksettingsmenu();
			 logger.info("----------user click settings-----------");
			 cmpnypge=new CompanyPage(driver);
			 cmpnypge.clickcompany();
			 logger.info("----------user click company-----------");
			 String cmpnyname=cmpnypge.getlastcmpnyname();
			 impliciteWait(30);
			 System.out.println("company name "+cmpnyname);
			 impliciteWait(30);
			  vndrpage=new VendorPage(driver);
			  vndrpage.clickvendorsmenu();
			  impliciteWait(30);
			  vndrpage.clickvendorslist();
			  impliciteWait(30);
			  vndrpage.serchcompany(cmpnyname);
			  impliciteWait(30);
			  String vndrnme=vndrpage.getvndorname(cmpnyname);
			  */
			  Config con=new Config(pr);
			  String cmpnyname=con.Getcompanyname();
			 Thread.sleep(2000);
			 System.out.println("company name "+cmpnyname);
			 Thread.sleep(2000); 
			 String pjtname=con.Getactionproject();
			 String vndrname =con.Getvendorname();
			  
			 rptdwnld=new ReportDownloadPage(driver);
			  rptdwnld.Clickreportmenu();
			  impliciteWait(30);
			  rptdwnld.clickvendrpaymntreport();
			  impliciteWait(30);
			  LocalDate fromdate=java.time.LocalDate.now();
				 impliciteWait(30);
				 String [] Date=fromdate.toString().split("[-]");
				 String year=Date[0].toString();
				 System.out.println("year is "+year);
				 String month=Date[1].toString();
				 System.out.println("month is "+month);
				 String day=Date[2].toString();
				 String fromdte=day+"-"+month+"-"+year;
			  rptdwnld.Vendorpaymntfilterwithdate(vndrname,cmpnyname,fromdte);
			 // rptdwnld.Vendorpaymntfilter(vndrnme,cmpnyname);
			 rptdwnld.clickvndrgobtn();
			 impliciteWait(30);
			 logger.info("-------user click go button-----------");
			 js=new JavascriptHelper(driver);
			 js.scrollDownVertically();
			 impliciteWait(30);
			// String vndrpaymnttxt1=driver.findElement(By.xpath("//table[@class='table vendor_table reconcil_table']//thead//tr//th[text()='Direct Vendor Payment']")).getText();
			 String currentrptamntcredit;
			 Double currentrptamount=0.00;
			 try {
			 currentrptamntcredit=driver.findElement(By.xpath("//table[6][@class='table vendor_table reconcil_table']//tbody//th[4]//b[1]")).getText();
			
			 impliciteWait(30);	 
			 String currentrptamntrecredit=currentrptamntcredit.replaceAll("[^0-9.]", "");
			 impliciteWait(30);
				  currentrptamount=(Double)Double.parseDouble(currentrptamntrecredit.toString());
				  impliciteWait(30);
				  System.out.println("____________________________________________");
				  System.out.println("Present vendor report amount is "+currentrptamount);
				  System.out.println("____________________________________________");
	//balance with TDS amount			 
				  String vndrrptprebalancewithtdsamnt=driver.findElement(By.xpath("//table[1][@class='table vendor_table reconcil_table']//tfoot[1]//tr[1]//th[6]")).getText();
				  String vndrrptprebalancewithtdsamnt1=vndrrptprebalancewithtdsamnt.replaceAll("[^0-9.-]", "");
				  Double currbalancewithTDSamount=(Double)Double.parseDouble(vndrrptprebalancewithtdsamnt1.toString());
				  impliciteWait(30);
				  System.out.println("------------------------------------------"+"\n");
					 logger.info("Before Cash transaction Balance with TDS Amount  in the vendor payment report " +vndrrptprebalancewithtdsamnt);
					 impliciteWait(30);
					 
	//Doing Vendor payment by CREDIT			  
			   vndrtst=new VendorTest();
			  vndrtst.VendorPaymentCash();
			  impliciteWait(30);
			  vndrpage=new VendorPage(driver);
				 vndrpage.clickvendorsmenu();
				  impliciteWait(30);
				  vndrpage.clickvndrpayment();
				  impliciteWait(30);
				   vndrpaymnttranid=vndrpage.Getvndrtranid();
				  impliciteWait(30);
				   vndrchqno=vndrpage.Getchequeno();
				  impliciteWait(30);
				   transactiontype=vndrpage.transactiontype();
				  impliciteWait(30);
				 //CREDIT checking 
				  if(transactiontype.equals("Cash"))
				  {
					  double vndrreportamount;
					  Double newbalancewithTDS;
					  String vndrpaidamnt=vndrpage.Getvndrpaymntpaidamount();
					  Double vndrpaidamnt1=(Double)Double.parseDouble(vndrpaidamnt.toString());
					  impliciteWait(30);
					  
					  logger.info("____________________________________________");
					  logger.info("Present vendor report amount is "+currentrptamount);
					  logger.info("____________________________________________");
					  logger.info("____________________________________________");
					  logger.info("Cash amount by the vendor "+vndrpaidamnt1);
					  logger.info("____________________________________________");
					   vndrreportamount=currentrptamount+vndrpaidamnt1;
					   newbalancewithTDS=currbalancewithTDSamount-vndrpaidamnt1;
					  logger.info("____________________________________________");
					  logger.info("Expected amount should display in the vendor report by cash = "+vndrreportamount);
					  logger.info("____________________________________________");
					  System.out.println("____________________________________________");
					  System.out.println("Present vendor report amount is "+currentrptamount);
					  System.out.println("____________________________________________");
					  System.out.println("____________________________________________");
					  System.out.println("Cash amount by the vendor "+vndrpaidamnt1);
					  System.out.println("____________________________________________");
					  vndrreportamount=currentrptamount+vndrpaidamnt1;
					  System.out.println("____________________________________________");
					  System.out.println("Expected amount should display in the vendor report by cash = "+vndrreportamount);
					  System.out.println("____________________________________________");
					  /* fromdate=java.time.LocalDate.now();
						 impliciteWait(30);
						 String [] Date=fromdate.toString().split("[-]");
						 String year=Date[0].toString();
						 System.out.println("year is "+year);
						 String month=Date[1].toString();
						 System.out.println("month is "+month);
						 String day=Date[2].toString();
						 String fromdte=day+"-"+month+"-"+year;*/
		///*--			 
					  rptdwnld=new ReportDownloadPage(driver);
					  rptdwnld.Clickreportmenu();
					  impliciteWait(30);
					  rptdwnld.clickvendrpaymntreport();
					  impliciteWait(30);
					  rptdwnld.Vendorpaymntfilterwithdate(vndrname,cmpnyname,fromdte);
					 // rptdwnld.Vendorpaymntfilter(vndrnme,cmpnyname);
					 rptdwnld.clickvndrgobtn();
					 impliciteWait(30);
					 logger.info("-------user click go button-----------");
					 js=new JavascriptHelper(driver);
					 js.scrollDownVertically();
					 impliciteWait(30);
					 String vndrpaymntafterrecontxt=driver.findElement(By.xpath("//table[6][@class='table vendor_table reconcil_table']//tbody//th[4]//b[1]")).getText();
					 impliciteWait(30);
					// System.out.println("Vendor Payment Amount after reconciliation from the Report = "+vndrpaymntafterrecontxt);
					 String vndrpaymntafterrecontxt1=vndrpaymntafterrecontxt.replaceAll("[^0-9.]", "");
					 int AfRecoamnt=(int)Double.parseDouble(vndrpaymntafterrecontxt1.toString());
					 String aftrbalancewithTDS=driver.findElement(By.xpath("//table[1][@class='table vendor_table reconcil_table']//tfoot[1]//tr[1]//th[6]")).getText();
					 impliciteWait(30);
					// System.out.println("Vendor Payment Amount after reconciliation from the Report = "+vndrpaymntafterrecontxt);
					 String aftrbalancewithTDS1=aftrbalancewithTDS.replaceAll("[^0-9.-]", "");
					 int Aftrbalancetdsamnt=(int)Double.parseDouble(aftrbalancewithTDS1.toString());
					 logger.info("____________________________________________");
					   logger.info("Expected amount should display in the balance with TDS is  = "+newbalancewithTDS);
					   logger.info("____________________________________________");
					 if(vndrreportamount==AfRecoamnt)
					 { 
						 logger.info("_________________Cash transaction___________________________");
						 logger.info("Present vendor report amount is "+currentrptamount);
						 logger.info("____________________________________________");
						 logger.info("____________________________________________");
						 logger.info("Cash amount by the vendor "+vndrpaidamnt1);
						 logger.info("____________________________________________");
						   vndrreportamount=currentrptamount+vndrpaidamnt1;
						  
						   logger.info("____________________________________________");
						   logger.info("Expected amount should display in the vendor report by cash = "+vndrreportamount);
						   logger.info("____________________________________________");
						  // logger.info("Expected amount should display in the balance with TDS is  = "+newbalancewithTDS);
						 logger.info("____________________________________________");
						 logger.info("____________________________________________");
						 logger.info("--vendor payment cash amount added and displayed in the vendor report successfully!!! Amount ="+vndrreportamount);
						 logger.info("____________________________________________");
						  System.out.println("_________________Cash transaction___________________________");
						  System.out.println("Present vendor report amount is "+currentrptamount);
						  System.out.println("____________________________________________");
						  System.out.println("____________________________________________");
						  System.out.println("Cash amount by the vendor "+vndrpaidamnt1);
						  System.out.println("____________________________________________");
						  vndrreportamount=currentrptamount+vndrpaidamnt1;
						  System.out.println("____________________________________________");
						  System.out.println("Expected amount should display in the vendor report by cash = "+vndrreportamount);
						  System.out.println("____________________________________________");
						  System.out.println("____________________________________________");
						  logger.info("--vendor payment cash amount added and displayed in the vendor report successfully!!! Amount ="+vndrreportamount);
						  System.out.println("____________________________________________");
						// Assert.assertTrue(true);
						
						 if(newbalancewithTDS==Aftrbalancetdsamnt)
						 {
							 newbalancewithTDS=currbalancewithTDSamount-vndrpaidamnt1;
							 logger.info("____________________________________________________________________________");
							 logger.info("Before Cash transaction Balance with TDS Amount  in the vendor payment report " +vndrrptprebalancewithtdsamnt);
							 logger.info("_______________________________________________________________________________");
							 logger.info("Vendor payment  cash transaction amount is  "+vndrpaidamnt1);
							 logger.info("_________________________________________________________________________________");
							   logger.info("Expected  balance TDS Amount should display in the vendor payment report is  = "+newbalancewithTDS);
							   logger.info("_________________________________________________________________________________");
						
							 logger.info("_______________________________________________________________________________");
							   logger.info("Balance TDS Amount is displayed in the vendor payment report is   = "+newbalancewithTDS);
							   logger.info("_____________________________________________________________________________");
						 }
						 else
						 {
							 captureScreen(driver, "--Vendorpayment report balance with TDS amount shows mismatch --");
							 Assert.assertTrue(false, "--Vendorpayment report balance with TDS amountshows mismatch --");
						 }
					 }
					 else
					 {
						 captureScreen(driver, "--Vendorpayment report  shows mismatch --");
						 Assert.assertTrue(false, "--Vendorpayment report shows mismatch --");
					 }
					 
				  				
				  }
			 }
			 catch(Exception ex)
			 {
				 logger.info("No vendorpayment table exist");
			 } 
	  }
	//--*/
	 @Test
	 public void VendorReportvalidationDaybookChequetransaction() throws InterruptedException, IOException, AWTException
	 {
		 GetVendorReportwebpage();
		 impliciteWait(30);
		 String vndrrptpredaybookamnt="0.00";
		  //vndrrptpredaybookamnt=driver.findElement(By.xpath("//table[3][@class='table vendor_table reconcil_table']//tbody[1]//tr[1]//th[5]")).getText();
		 try {
			  vndrrptpredaybookamnt=driver.findElement(By.xpath("//table[3][@class='table vendor_table reconcil_table']//tbody[1]//tr[1]//th[5]")).getText();
			
			  }catch(Exception ex)
			  {
				  vndrrptpredaybookamnt="0.00";
			  }
			 
		 System.out.println("------------------------------------------"+"\n");
		 logger.info("Before cheque transaction Amount paid to vendor by day book transaction in the vendor payment report " +vndrrptpredaybookamnt);
		 System.out.println(" Before cheque transaction Amount paid to vendor by day book transaction  in the vendor payment report "+vndrrptpredaybookamnt);
		 System.out.println("------------------------------------------"+"\n");
		 Double prevndrdaybokamnt=(Double)Double.parseDouble(vndrrptpredaybookamnt.toString());
		 impliciteWait(30);
		 PurchaseTest purchtst=new PurchaseTest();
		 purchtst.PurchaseOrderCreation();
		 impliciteWait(30);
		 purchtst.PurchaseOrder_Approval();
		 impliciteWait(30);
		 purchtst.PurchaseOrder_Bill();
		 impliciteWait(30);
		  daybktest=new DaybookTest();
		 daybktest.Daybook_AddEntriesCheque();
		 impliciteWait(30);
		 daybktest.Daybookbankreconciliation();
		 impliciteWait(30);
		  daybookpge=new DayBookPage(driver);
		  daybookpge.clickdaybook();
		 impliciteWait(30);
		 String daybookchkamnt=daybookpge.Getdaybookchkamnt1();//-Getdaybookchkamnt1
		 int daybookchkamnt1=(int)Double.parseDouble(daybookchkamnt.toString());
		 System.out.println("Day book cheque transaction amnt is "+daybookchkamnt1); 
		 Double rptdisplyamnt=prevndrdaybokamnt+daybookchkamnt1;
		 System.out.println("Expected amount should display in the report  "+rptdisplyamnt); 
		 GetVendorReportwebpage();
		 impliciteWait(30);
		 String aftrvndrrptdaybookamnt="0.00";
		 try {
		  aftrvndrrptdaybookamnt=driver.findElement(By.xpath("//table[3][@class='table vendor_table reconcil_table']//tbody[1]//tr[1]//th[5]")).getText();
		 
		 }
		 catch(Exception ex)
		 {
			 aftrvndrrptdaybookamnt="0.00";
		 }
		 int  aftrvndrrptdaybokamnt=(int)Double.parseDouble(aftrvndrrptdaybookamnt.toString());
		if(rptdisplyamnt==aftrvndrrptdaybokamnt)
		{
			logger.info("Before cheque transaction Amount paid to vendor through day book transaction" +vndrrptpredaybookamnt);
			 System.out.println("Before cheque transaction Amount paid to vendor through day book transaction"+vndrrptpredaybookamnt);
			 System.out.println("------------------------------------------------------------------------------"+"\n");
			 logger.info("Day book cheque transaction amnt to reconciliation  "+daybookchkamnt1);
			 System.out.println("Day book cheque transaction amnt to reconciliation   "+daybookchkamnt1); 
			 System.out.println("____________________________________________");
			 System.out.println("Expected amount should display in the report  "+rptdisplyamnt); 
			 logger.info("Expected amount should display in the report  "+rptdisplyamnt);
			 logger.info("--Day book cheque or online transaction amount added and displayed in the vendor report successfully!!! --"+rptdisplyamnt);
			System.out.println("____________________________________________");
			 Assert.assertTrue(true);
		 }
		 else
		 {
			 captureScreen(driver, "--Vendorpayment report shows mismatch --");
			 Assert.assertTrue(false, "--Vendorpayment report shows mismatch --");
		 }
	 }
	///*-- 
	@Test
	 public void VendorReportvalidationDaybookCashtransaction() throws InterruptedException, IOException, AWTException
	 {
		 GetVendorReportwebpage();
		 impliciteWait(30);
		 String vndrrptpredaybookamnt="0.00";
		 try {
		  vndrrptpredaybookamnt=driver.findElement(By.xpath("//table[3][@class='table vendor_table reconcil_table']//tbody[1]//tr[1]//th[5]")).getText();
		 }catch(Exception ex)
		 {
			 vndrrptpredaybookamnt="0.00";
		 }
		 System.out.println("------------------------------------------"+"\n");
		 logger.info("Before Cash transaction Amount paid to vendor by day book transaction in the vendor payment report " +vndrrptpredaybookamnt);
		 System.out.println(" Before Cash transaction Amount paid to vendor by day book transaction  in the vendor payment report "+vndrrptpredaybookamnt);
		 System.out.println("------------------------------------------"+"\n");
		 Double prevndrdaybokamnt=(Double)Double.parseDouble(vndrrptpredaybookamnt.toString());
		 impliciteWait(30);
		 PurchaseTest purchtst=new PurchaseTest();
		 purchtst.PurchaseOrderCreation();
		 impliciteWait(30);
		 purchtst.PurchaseOrder_Approval();
		 impliciteWait(30);
		 purchtst.PurchaseOrder_Bill();
		 impliciteWait(30);
		  daybktest=new DaybookTest();
		 daybktest.DaybookCashtransaction();
		 impliciteWait(30);
		 impliciteWait(30);
		 DayBookPage daybookpge=new DayBookPage(driver);
		 daybookpge.clickdaybook();
		 impliciteWait(30);
		 String daybookchkamnt=daybookpge.Getdaybookchkamnt1();
		 int daybookchkamnt1=(int)Double.parseDouble(daybookchkamnt.toString());
		 System.out.println("Day book Cash transaction amnt is "+daybookchkamnt1); 
		 Double rptdisplyamnt=prevndrdaybokamnt+daybookchkamnt1;
		 System.out.println("Expected amount should display in the report  "+rptdisplyamnt); 
		 GetVendorReportwebpage();
		 impliciteWait(30);
		 String aftrvndrrptdaybookamnt=driver.findElement(By.xpath("//table[3][@class='table vendor_table reconcil_table']//tbody[1]//tr[1]//th[5]")).getText();
		 Double  aftrvndrrptdaybokamnt=(Double)Double.parseDouble(aftrvndrrptdaybookamnt.toString());
		if(rptdisplyamnt==aftrvndrrptdaybokamnt)
		{
			logger.info("________________________________________________________________________________________");
			logger.info("Before cash transaction Amount paid to vendor through day book transaction" +vndrrptpredaybookamnt);
			 System.out.println("Before cash transaction Amount paid to vendor through day book transaction"+vndrrptpredaybookamnt);
			 System.out.println("------------------------------------------------------------------------------"+"\n");
			 logger.info("Day book cash transaction amnt to reconciliation  "+daybookchkamnt1);
			 System.out.println("Day book cash transaction amnt to reconciliation   "+daybookchkamnt1); 
			 System.out.println("__________________________________________________________________________________");
			 System.out.println("Expected amount should display in the report  "+rptdisplyamnt); 
			 logger.info("Expected amount should display in the report  "+rptdisplyamnt);
			 logger.info("--Day book cash or online transaction amount added and displayed in the vendor report successfully!!! --"+rptdisplyamnt);
			System.out.println("___________________________________________________________________________________________-");
			 Assert.assertTrue(true);
		 }
		 else
		 {
			 captureScreen(driver, "--Vendorpayment report shows mismatch through daybook cash transaction--");
			 Assert.assertTrue(false, "--Vendorpayment report shows mismatch through daybook cash transaction----");
		 }
	 }
///*--	
	@Test
	 public void VendorReportvalidationDaybookCredittransaction() throws InterruptedException, IOException, AWTException
	 {
		 GetVendorReportwebpage();
		 impliciteWait(30);
		 String vndrrptpredaybookamnt=driver.findElement(By.xpath("//table[1][@class='table vendor_table reconcil_table']//tfoot[1]//tr[1]//th[6]")).getText();
		 System.out.println("------------------------------------------"+"\n");
		 logger.info("Before Credit transaction Balance with TDS Amount paid to vendor by day book transaction in the vendor payment report " +vndrrptpredaybookamnt);
		 System.out.println(" Before Credit transaction Balance with TDS Amount paid to vendor by day book transaction  in the vendor payment report "+vndrrptpredaybookamnt);
		 System.out.println("------------------------------------------"+"\n");
		 String prevndrdaybokamnt1=vndrrptpredaybookamnt.replaceAll("[^0-9.-]", "");
		 int prevndrdaybokamnt=(int)Double.parseDouble(prevndrdaybokamnt1.toString());
		 impliciteWait(30);
		 PurchaseTest purchtst=new PurchaseTest();
		 purchtst.PurchaseOrderCreation();
		 impliciteWait(30);
		 purchtst.PurchaseOrder_Approval();
		 impliciteWait(30);
		 purchtst.PurchaseOrder_Bill();
		 impliciteWait(30);
		  daybktest=new DaybookTest();
		 daybktest.DaybookCredittransaction();
		 impliciteWait(30);
		 impliciteWait(30);
		 DayBookPage daybookpge=new DayBookPage(driver);
		 daybookpge.clickdaybook();
		 impliciteWait(30);
		 String daybookchkamnt=daybookpge.Getdaybookchkamnt();
		 int daybookchkamnt1=(int)Double.parseDouble(daybookchkamnt.toString());
		 System.out.println("Day book Credit transaction amnt is "+daybookchkamnt1); 
		 if(prevndrdaybokamnt>0)
		 {
			 int rptdisplyamnt=daybookchkamnt1+prevndrdaybokamnt;
			 System.out.println("Expected amount should display in the report  "+rptdisplyamnt); 
			 GetVendorReportwebpage();
			 impliciteWait(30);
			 String aftrvndrrptdaybookamnt=driver.findElement(By.xpath("//table[1][@class='table vendor_table reconcil_table']//tfoot[1]//tr[1]//th[6]")).getText();
			 int  aftrvndrrptdaybokamnt=(int)Double.parseDouble(aftrvndrrptdaybookamnt.toString());
			if(rptdisplyamnt==aftrvndrrptdaybokamnt)
			{
				logger.info("________________________________________________________________________________________");
				logger.info("Before Credit transaction  balance with TDS Amount through day book transaction " +vndrrptpredaybookamnt);
				 System.out.println("Before Credit transaction  balance with TDS Amount through day book transaction "+vndrrptpredaybookamnt);
				 System.out.println("------------------------------------------------------------------------------"+"\n");
				 logger.info("Day book credit transaction amnt   "+daybookchkamnt1);
				 System.out.println("Day book credit transaction amnt   "+daybookchkamnt1); 
				 System.out.println("__________________________________________________________________________________");
				 System.out.println("Expected Balance with TDS amount should display in the report  "+rptdisplyamnt); 
				 logger.info("Expected Balance with TDSamount should display in the report  "+rptdisplyamnt);
				 logger.info("--Day book credit transaction amount added and displayed in the vendor report successfully!!! --"+rptdisplyamnt);
				System.out.println("___________________________________________________________________________________________-");
				 Assert.assertTrue(true);
			 }
			 else
			 {
				 captureScreen(driver, "--Vendorpayment report shows mismatch through daybook cash transaction--");
				 Assert.assertTrue(false, "--Vendorpayment report shows mismatch through daybook cash transaction----");
			 }
		 }
		 else if(prevndrdaybokamnt<0)
		 {
		   int rptdisplyamnt=prevndrdaybokamnt+daybookchkamnt1;
		   System.out.println("Expected amount should display in the report  "+rptdisplyamnt); 
			 GetVendorReportwebpage();
			 impliciteWait(30);
			 String aftrvndrrptdaybookamnt=driver.findElement(By.xpath("//table[1][@class='table vendor_table reconcil_table']//tfoot[1]//tr[1]//th[6]")).getText();
			 impliciteWait(30);
			 int  aftrvndrrptdaybokamnt=(int)Double.parseDouble(aftrvndrrptdaybookamnt.toString());
			 impliciteWait(30);
			if(rptdisplyamnt==aftrvndrrptdaybokamnt)
			{
				logger.info("________________________________________________________________________________________");
				logger.info("Before cash transaction Amount paid to vendor through day book transaction" +vndrrptpredaybookamnt);
				 System.out.println("Before cash transaction Amount paid to vendor through day book transaction"+vndrrptpredaybookamnt);
				 System.out.println("------------------------------------------------------------------------------"+"\n");
				 logger.info("Day book credit transaction amount "+daybookchkamnt1);
				 System.out.println("Day book credit transaction amount  "+daybookchkamnt1); 
				 System.out.println("__________________________________________________________________________________");
				 System.out.println("Expected Balance with TDS amountshould display in the report  "+rptdisplyamnt); 
				 logger.info("Expected Balance with TDS amount should display in the report  "+rptdisplyamnt);
				 logger.info("--Day book cash transaction amount added and displayed in the vendor report successfully!!! --"+rptdisplyamnt);
				System.out.println("___________________________________________________________________________________________-");
				 Assert.assertTrue(true);
			 }
			 else
			 {
				 captureScreen(driver, "--Vendorpayment report shows mismatch through daybook cash transaction--");
				 Assert.assertTrue(false, "--Vendorpayment report shows mismatch through daybook cash transaction----");
			 }
		 }
		 
	 }
	 //------*/
	 public void GetVendorReportwebpage() throws InterruptedException
	 {
		 /*
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 impliciteWait(30);
		 System.out.println("company name "+cmpnyname);
		 impliciteWait(30);
		  vndrpage=new VendorPage(driver);
		  vndrpage.clickvendorsmenu();
		  impliciteWait(30);
		  vndrpage.clickvendorslist();
		  impliciteWait(30);
		  vndrpage.serchcompany(cmpnyname);
		  impliciteWait(30);
		  String vndrnme=vndrpage.getvendorname(cmpnyname);
		  //String vndrnme=vndrpage.Getvndrname();
		  impliciteWait(30);
		  */
		 Config con=new Config(pr);
		  String cmpnyname=con.Getcompanyname();
		 Thread.sleep(2000);
		 System.out.println("company name "+cmpnyname);
		 Thread.sleep(2000); 
		 String pjtname=con.Getactionproject();
		 String vndrname =con.Getvendorname();
		  rptdwnld=new ReportDownloadPage(driver);
		  rptdwnld.Clickreportmenu();
		  impliciteWait(30);
		  rptdwnld.clickvendrpaymntreport();
		  impliciteWait(30);
		  LocalDate fromdate=java.time.LocalDate.now();
			 impliciteWait(30);
			 String [] Date=fromdate.toString().split("[-]");
			 String year=Date[0].toString();
			 System.out.println("year is "+year);
			 String month=Date[1].toString();
			 System.out.println("month is "+month);
			 String day=Date[2].toString();
			 String fromdte=day+"-"+month+"-"+year;
		  rptdwnld.Vendorpaymntfilterwithdate(vndrname,cmpnyname,fromdte);
		  impliciteWait(30);
		  //rptdwnld.Vendorpaymntfilter(vndrnme,cmpnyname);
		  rptdwnld.clickvndrgobtn();
		 impliciteWait(30);
		 logger.info("-------user click go button-----------");
		
	 }
	 
	 @AfterMethod
	 public void Logout() throws InterruptedException
	 {
	 	  LogoutPage logout=new LogoutPage(driver);
	 	  logout.clickusericon();
	 	  logout.clickLogout();
	 	  impliciteWait(30);
	 }
	/* 
	 @Test
 public void VendorPaymentreportValidation_Credit() throws InterruptedException, AWTException, IOException
  {
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 impliciteWait(30);
		 System.out.println("company name "+cmpnyname);
		 impliciteWait(30);
		  vndrpage=new VendorPage(driver);
		  vndrpage.clickvendorsmenu();
		  impliciteWait(30);
		  vndrpage.clickvendorslist();
		  impliciteWait(30);
		  vndrpage.serchcompany(cmpnyname);
		  impliciteWait(30);
		  String vndrnme=vndrpage.Getvndrname();
		 rptdwnld=new ReportDownloadPage(driver);
		  rptdwnld.Clickreportmenu();
		  impliciteWait(30);
		  rptdwnld.clickvendrpaymntreport();
		  impliciteWait(30);
		  rptdwnld.Vendorpaymntfilter(vndrnme,cmpnyname);
		 rptdwnld.clickvndrgobtn();
		 impliciteWait(30);
		 logger.info("-------user click go button-----------");
		 js=new JavascriptHelper(driver);
		 js.scrollDownVertically();
		 impliciteWait(30);
		// String vndrpaymnttxt1=driver.findElement(By.xpath("//table[@class='table vendor_table reconcil_table']//thead//tr//th[text()='Direct Vendor Payment']")).getText();
		 String currentrptamntcredit;
		 int currentrptamount=0;
		 currentrptamntcredit=driver.findElement(By.xpath("//table[10][@class='table vendor_table reconcil_table']//tbody//th[4]//b[1]")).getText();
			  String currentrptamntrecredit=currentrptamntcredit.replaceAll("[^0-9.]", "");
			  currentrptamount=(int)Double.parseDouble(currentrptamntrecredit.toString());
			  impliciteWait(30);
			  System.out.println("____________________________________________");
			  System.out.println("Present vendor report amount is "+currentrptamount);
			  System.out.println("____________________________________________");
//Doing Vendor payment by CREDIT			  
		   vndrtst=new VendorTest();
		  vndrtst.VendorPaymentCredit();
		  impliciteWait(30);
		  vndrpage=new VendorPage(driver);
			 vndrpage.clickvendorsmenu();
			  impliciteWait(30);
			  vndrpage.clickvndrpayment();
			  impliciteWait(30);
			   vndrpaymnttranid=vndrpage.Getvndrtranid();
			  impliciteWait(30);
			   vndrchqno=vndrpage.Getchequeno();
			  impliciteWait(30);
			   transactiontype=vndrpage.transactiontype();
			  impliciteWait(30);
			 //CREDIT checking 
			  if(transactiontype.equals("Credit"))
			  {
				  int vndrreportamount;
				  String vndrpaidamnt=vndrpage.Getvndrpaymntpaidamount();
				  int vndrpaidamnt1=(int)Double.parseDouble(vndrpaidamnt.toString());
				  impliciteWait(30);
				  logger.info("____________________________________________");
				  logger.info("Present vendor report amount is "+currentrptamount);
				  logger.info("____________________________________________");
				  logger.info("____________________________________________");
				  logger.info("Credited amount by the vendor "+vndrpaidamnt1);
				  logger.info("____________________________________________");
				   vndrreportamount=currentrptamount+vndrpaidamnt1;
				  logger.info("____________________________________________");
				  logger.info("Expected amount should display in the vendor report is  "+vndrreportamount);
				  logger.info("____________________________________________");
				  
				  
				  System.out.println("____________________________________________");
				  System.out.println("Present vendor report amount is "+currentrptamount);
				  System.out.println("____________________________________________");
				  System.out.println("____________________________________________");
				  System.out.println("Credited amount by the vendor "+vndrpaidamnt1);
				  System.out.println("____________________________________________");
				   vndrreportamount=currentrptamount+vndrpaidamnt1;
				  System.out.println("____________________________________________");
				  System.out.println("Expected amount should display in the vendor report is  "+vndrreportamount);
				  System.out.println("____________________________________________");
				  rptdwnld=new ReportDownloadPage(driver);
				  rptdwnld.Clickreportmenu();
				  impliciteWait(30);
				  rptdwnld.clickvendrpaymntreport();
				  impliciteWait(30);
				  rptdwnld.Vendorpaymntfilter(vndrnme,cmpnyname);
				 rptdwnld.clickvndrgobtn();
				 impliciteWait(30);
				 logger.info("-------user click go button-----------");
				 js=new JavascriptHelper(driver);
				 js.scrollDownVertically();
				 impliciteWait(30);
				 String vndrpaymntafterrecontxt=driver.findElement(By.xpath("//table[10][@class='table vendor_table reconcil_table']//tbody[1]//tr[1]//th[4]//b[1]")).getText();
				 impliciteWait(30);
				// System.out.println("Vendor Payment Amount after reconciliation from the Report = "+vndrpaymntafterrecontxt);
				 //String vndrpaymntafterrecontxt1=vndrpaymntafterrecontxt.replaceAll("[^0-9.]", "");
				 int AfRecoamnt=(int)Double.parseDouble(vndrpaymntafterrecontxt.toString());
				 if(vndrreportamount==AfRecoamnt)
				 {
					 System.out.println("________________Credit Transaction____________________________");
					  System.out.println("Present vendor report amount is "+currentrptamount);
					  System.out.println("____________________________________________");
					 System.out.println("____________________________________________");
					  System.out.println("Credited amount by the vendor "+vndrpaidamnt1);
					  System.out.println("____________________________________________");
					   vndrreportamount=currentrptamount+vndrpaidamnt1;
					  System.out.println("____________________________________________");
					  System.out.println("Expected amount should display in the vendor report is  "+vndrreportamount);
					  System.out.println("____________________________________________");
					 System.out.println("--vendor payment credited amount added and displayed in the vendor report successfully!!! --"+vndrreportamount);
					 logger.info("--vendor payment credited amount added and displayed in the vendor report successfully!!! --"+vndrreportamount);
					System.out.println("____________________________________________");
					 Assert.assertTrue(true);
				 }
				 else
				 {
					 captureScreen(driver, "--Vendorpayment report shows mismatch --");
					 Assert.assertTrue(false, "--Vendorpayment report shows mismatch --");
				 }
			  }
  }
	------------------*/ 
	
}
