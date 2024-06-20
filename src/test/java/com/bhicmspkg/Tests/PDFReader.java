package com.bhicmspkg.Tests;

import java.awt.AWTException;
import java.awt.Robot;
import java.io.File;
import java.io.FileInputStream;

import java.io.IOException;

import org.apache.log4j.Logger;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CompanyPage;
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




public class PDFReader extends TestBase{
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
	 private static Logger logger=LoggerHelper.getLogger(PDFReader.class);
	 @BeforeMethod
	  public void Login() throws InterruptedException, IOException {
		  LoginPage bhilogin=new LoginPage(driver);
		  Config con=new Config(pr);
		  bhilogin.Login(con.Getusername(), con.Getpassword());
		  bhilogin.clickloginbtn();
		  Thread.sleep(4000);
		  logger.info("--------Login is doing------------");
		  logger.info("==============login is sucessful=========================");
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
 // @Test
  public String PreviousReadPDF() throws IOException {
	  File file=new File("C:\\Users\\divya\\OneDrive\\Desktop\\Works\\CMS_WORKSPACE\\Downloads\\Previous\\VENDOR-PAYMENT-REPORT.pdf");
	  FileInputStream fis=new FileInputStream(file);
	  PDDocument pdfDocument= PDDocument.load(fis);
	  System.out.println(pdfDocument.getPages().getCount());
	  PDFTextStripper pdftextstripper=new PDFTextStripper();
	  String docText=pdftextstripper.getText(pdfDocument);
	  System.out.println(docText);
	  return docText;
	  
  }
  public String AfterReadPDF() throws IOException {
	  File file=new File("C:\\Users\\divya\\OneDrive\\Desktop\\Works\\CMS_WORKSPACE\\Downloads\\Previous\\VENDOR-PAYMENT-REPORT (1).pdf");
	  FileInputStream fis=new FileInputStream(file);
	  PDDocument pdfDocument= PDDocument.load(fis);
	  System.out.println(pdfDocument.getPages().getCount());
	  PDFTextStripper pdftextstripper=new PDFTextStripper();
	  String docText=pdftextstripper.getText(pdfDocument);
	   System.out.println(docText);
	  return docText;
	  
  }
  @Test
	 public void VendorPaymentreportValidation_Cash() throws InterruptedException, AWTException, IOException
	  {
			 mstr=new Masterpage(driver);
			 mstr.clicksettingsmenu();
			 logger.info("----------user click settings-----------");
			 cmpnypge=new CompanyPage(driver);
			 cmpnypge.clickcompany();
			 logger.info("----------user click company-----------");
			 String cmpnyname=cmpnypge.getlastcmpnyname();
			 Thread.sleep(2000);
			 System.out.println("company name "+cmpnyname);
			 Thread.sleep(2000);
			  vndrpage=new VendorPage(driver);
			  vndrpage.clickvendorsmenu();
			  Thread.sleep(2000);
			  vndrpage.clickvendorslist();
			  Thread.sleep(2000);
			  vndrpage.serchcompany(cmpnyname);
			  Thread.sleep(2000);
			  String vndrnme=vndrpage.Getvndrname();
			 rptdwnld=new ReportDownloadPage(driver);
			 rptdwnld.clickvndrsaveaspdf(vndrnme, cmpnyname);
			 Thread.sleep(2000);
			 /* rptdwnld.Clickreportmenu();
			  Thread.sleep(2000);
			  rptdwnld.clickvendrpaymntreport();
			  Thread.sleep(2000);
			  rptdwnld.Vendorpaymntfilter(vndrnme,cmpnyname);
			 rptdwnld.clickvndrgobtn();
			 Thread.sleep(2000);
			 logger.info("-------user click go button-----------");
			 rptdwnld.clicksaveaspdf();
			 Thread.sleep(2000);
			 logger.info("-------User click Save as PDF----------------");
			 logger.info("--------Vendor payment Report save As Pdf button is clicked------------");*/
			 js=new JavascriptHelper(driver);
			 js.scrollDownVertically();
			 Thread.sleep(2000);
			// String vndrpaymnttxt1=driver.findElement(By.xpath("//table[@class='table vendor_table reconcil_table']//thead//tr//th[text()='Direct Vendor Payment']")).getText();
			 String currentrptamntcredit;
			 int currentrptamount=0;
			 currentrptamntcredit=driver.findElement(By.xpath("//table[10][@class='table vendor_table reconcil_table']//tbody//th[4]//b[1]")).getText();
				  String currentrptamntrecredit=currentrptamntcredit.replaceAll("[^0-9.]", "");
				  currentrptamount=(int)Double.parseDouble(currentrptamntrecredit.toString());
				  Thread.sleep(2000);
				  System.out.println("____________________________________________");
				  System.out.println("Present vendor report amount is "+currentrptamount);
				  System.out.println("____________________________________________");
	//Doing Vendor payment by CREDIT			  
			   vndrtst=new VendorTest();
			  vndrtst.VendorPaymentCash();
			  Thread.sleep(2000);
			  vndrpage=new VendorPage(driver);
				 vndrpage.clickvendorsmenu();
				  Thread.sleep(2000);
				  vndrpage.clickvndrpayment();
				  Thread.sleep(2000);
				   vndrpaymnttranid=vndrpage.Getvndrtranid();
				  Thread.sleep(2000);
				   vndrchqno=vndrpage.Getchequeno();
				  Thread.sleep(2000);
				   transactiontype=vndrpage.transactiontype();
				  Thread.sleep(2000);
				 //CREDIT checking 
				  if(transactiontype.equals("Cash"))
				  {
					  int vndrreportamount;
					  String vndrpaidamnt=vndrpage.Getvndrpaymntpaidamount();
					  Thread.sleep(2000);
					  int vndrpaidamnt1=(int)Double.parseDouble(vndrpaidamnt.toString());
					  Thread.sleep(2000);
					  logger.info("____________________________________________");
					  logger.info("Present vendor report amount is "+currentrptamount);
					  logger.info("____________________________________________");
					  logger.info("____________________________________________");
					  logger.info("Cash amount by the vendor "+vndrpaidamnt1);
					  logger.info("____________________________________________");
					   vndrreportamount=currentrptamount+vndrpaidamnt1;
					   String amountstr=String.valueOf(vndrreportamount);//
					  logger.info("____________________________________________");
					  logger.info("Expected amount should display in the vendor report by cash = "+vndrreportamount);
					  logger.info("____________________________________________");
					  
					  String pdfdoctxt=PreviousReadPDF();
					  Assert.assertTrue(pdfdoctxt.contains(currentrptamntcredit));
					  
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
					  rptdwnld=new ReportDownloadPage(driver);
					  rptdwnld.clickvndrsaveaspdf(vndrnme, cmpnyname);
					  Thread.sleep(2000);
				    //  rptdwnld=new ReportDownloadPage(driver);
					  rptdwnld.Clickreportmenu();
					  Thread.sleep(2000);
					  rptdwnld.clickvendrpaymntreport();
					  Thread.sleep(2000);
					  rptdwnld.Vendorpaymntfilter(vndrnme,cmpnyname);
					 rptdwnld.clickvndrgobtn();
					 Thread.sleep(2000);
					 logger.info("-------user click go button-----------");
					 js=new JavascriptHelper(driver);
					 js.scrollDownVertically();
					 Thread.sleep(2000);
					 String vndrpaymntafterrecontxt=driver.findElement(By.xpath("//table[10][@class='table vendor_table reconcil_table']//tbody[1]//tr[1]//th[4]//b[1]")).getText();
					 Thread.sleep(2000);
					 System.out.println("Vendor Payment Amount after reconciliation from the Report = "+vndrpaymntafterrecontxt);
					 String vndrpaymntafterrecontxt1=vndrpaymntafterrecontxt.replaceAll("[^0-9.]", "");
					 int AfRecoamnt=(int)Double.parseDouble(vndrpaymntafterrecontxt.toString());
					 String pdfvndrdoctxt=AfterReadPDF();
					 Thread.sleep(2000);
					  Assert.assertTrue(pdfvndrdoctxt.contains(vndrpaymntafterrecontxt));
					    Thread.sleep(2000);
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
						   logger.info("____________________________________________");
						 logger.info("--vendor payment cash amount added and displayed in the vendor report successfully!!! Amount =--"+vndrreportamount);
						 logger.info("____________________________________________");
						//ReadPDF();
						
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
						 logger.info("--vendor payment cash amount added and displayed in the vendor report successfully!!! Amount =--"+vndrreportamount);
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
  @AfterMethod
	 public void Logout() throws InterruptedException
	 {
		
	 	  LogoutPage logout=new LogoutPage(driver);
	 	  logout.clickusericon();
	 	  logout.clickLogout();
	 	  Thread.sleep(2000);
	 }
}
