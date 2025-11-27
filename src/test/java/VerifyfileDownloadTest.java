import java.io.File;
import java.io.IOException;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.ReportDownloadPage;
import com.bhicmspkg.TestBase.TestBase;

import trialtest.FileUploadTest;

public class VerifyfileDownloadTest extends TestBase {

	private static Logger logger=LoggerHelper.getLogger(FileUploadTest.class);
	Config con;
	CompanyPage cmpnypge;
	Masterpage mstrpge;
	JavascriptHelper js;//=new JavascriptHelper(driver);
	 @BeforeMethod
		public void Login() throws InterruptedException, IOException 
		{
		  LoginPage bhilogin=new LoginPage(driver);
		   con=new Config(pr);
		   Thread.sleep(4000);
		  bhilogin.Login(con.Getusername(),con.Getpassword());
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
				captureScreen(driver, "FileUploadTest");
				Assert.assertTrue(false, "==============login is not sucessful=========================");
			}
		}
	 
  @Test
  public void ReportDownloadtest() {
	  con=new Config(pr);
	   String projectname=con.Getactionproject();
	  ReportDownloadPage rpt=new ReportDownloadPage(driver);
	  rpt.Clickreportmenu();
	  rpt.clickestimationreport();
	  rpt.selproject(projectname);
	  rpt.clickestrptgobutton();
	  rpt.clicksaveaspdfestimationrpt();
	  File downloaded=new File("C:\\Users\\divya\\Downloads\\Estimation_report.pdf");
	  Assert.assertTrue(downloaded.exists()); 
	  
  }
}
