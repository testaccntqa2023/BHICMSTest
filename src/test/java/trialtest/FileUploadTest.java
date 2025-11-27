package trialtest;

import java.io.IOException;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.PurchaseItemMasterPage;
import com.bhicmspkg.TestBase.TestBase;

import com.bhicmspkg.Utility.Fileupload;

public class FileUploadTest extends TestBase {
	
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
  public void UploadFile() throws IOException, InterruptedException {
	  con=new Config(pr);
      String path=con.Getfilename();//"C:\\Users\\divya\\OneDrive\\Desktop\\Works\\TESTCASES\\CMS\\purchaseitemmaster25.csv";
	  Masterpage mastr=new Masterpage(driver);
	  mastr.clicksettingsmenu();
	  PurchaseItemMasterPage purchmstrpge=new PurchaseItemMasterPage(driver);
	  purchmstrpge.clickpurchaseitems();
	  purchmstrpge.clickimprtpuritm();
	  purchmstrpge.clickbrowsfile();
	  purchmstrpge.clickuploadbtn();
	 Fileupload fileup=new Fileupload();
	  fileup.Fileuploadtest(path);
  }
}
