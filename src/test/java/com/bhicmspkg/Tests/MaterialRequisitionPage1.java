package com.bhicmspkg.Tests;

import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang.RandomStringUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.bhicmspkg.Helper.DropdownHelper;
import com.bhicmspkg.Helper.GenericHelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Helper.WaitHelper;
import com.bhicmspkg.Pages.PurchasePage;

public class MaterialRequisitionPage1 {
	WebDriver driver;
	Properties pr=new Properties();
	GenericHelper gh;
	WaitHelper wh;
	PurchasePage puchpge;
	JavascriptHelper js=new JavascriptHelper(driver);
	private final Logger logger=LoggerHelper.getLogger(PurchasePage.class);
	
	public MaterialRequisitionPage1(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//@FindBy(xpath="//li//a[text()='Purchase']")public WebElement purchasemenu;
	//@FindBy(xpath="//li//a[text()='Material Requisition']")public WebElement materialrequisition;
	private By purchasemenu = By.xpath("//li//a[text()='Purchase']");
	private By materialrequisition = By.xpath("//li//a[text()='Material Requisition']");
	private By Addmaterialrequisitionbtn = By.id("materialrequest");
	private By SelMRcompany  = By.id("company_id");
	private By MraddPO = By.xpath("//*[@id='material-requisition-grid']/div[2]/table/tbody/tr[1]/td[8]/a[4][@title='Add PO']");
	//private By SelMRcompany = By.id("company_id");
	@FindBy(name="MaterialRequisition[company_id]") public WebElement selcomapny;
	@FindBy(id="project_id") public WebElement selmrproject;
	private By MRtaskdescription = By.id("requisition_task_description");
	private By Createmrbtn  = By.id("create_mr");
	@FindBy(id="requisition_item") public WebElement selmaterial;
	@FindBy(name="MaterialRequisition[project_id]") public WebElement selMRproject;
	@FindBy(name="MaterialRequisition[type_from]") public WebElement selMRfrom;
	@FindBy(xpath="//*[@id='material-requisition-grid']/div[2]/table/tbody/tr[1]/td[8]/a[6]") public WebElement EditMR;
	@FindBy(id="requisition_item") public WebElement Requisitionitemname;
	@FindBy(xpath="//*[@id='requisition_unit']") public WebElement Requisitionunit;
	private By requisitionquantity = By.id("requisition_quantity");
	private By requisitiondate = By.id("requisition_date");
	private By requisitionremarks = By.id("requisition_remarks");
	@FindBy(xpath="//*[@value='Create']") public WebElement Requisitioncreate;
	@FindBy(xpath="//*[@id='material-requisition-grid']/div[2]/table/tbody/tr[1]/td[8]/a[4]") public WebElement AddPOMR;
	private By  MRitemaddPOcheckbox= By.xpath("//table//tbody//tr[1]//td//input[@type='checkbox']");
	private By AddbillwithoutPOMR = By.id("addBillButton");
	private By AddbillwithPOMR = By.id("addPoButton");
	@FindBy(xpath="//*[@id='company_id']") public WebElement selmrcompany;
	@FindBy(xpath="//*[@id='project']") public WebElement selmrwithoutpoproject;
	@FindBy(xpath="//*[@id='expense_head']") public WebElement selmrexphead;
	@FindBy(xpath="//*[@id='vendor']") public WebElement selmrwithoutpovendor;
	@FindBy(xpath="//*[@id='Warehousestock_warehousestock_warehouseid']") public WebElement selmrwithoutpowarehouse;
	@FindBy(xpath="//*[@id='description']") public WebElement selmrbillitem;
	@FindBy(xpath="//*[@id='purchaseitem_unit']") public WebElement selmrbillitemunit;
	
	
	private By expheadsearch  = By.xpath("//*[@type='search']");
	private By mrwpobillno = By.id("bill_number");
	private By description  = By.id("descriptionfield");
	private By savemrdtailsbtn  = By.xpath("//*[@id='billModal']/div/div/div[3]/button");
	private By Addbillitemsmrbtn = By.xpath("//table//tbody//tr[1]//td[10]//button");
	private By  mrbillquantity= By.xpath("//*[@id='purchase_quantity']");
	private By mrbillrate = By.xpath("//*[@id='purchase_rate']");
	private By mrbillsavebtn  = By.xpath("//*[@value='Save']");
	private By mrpopuno  = By.id("purchaseno");
	private By addpomodalclosebtn  = By.xpath("//*[@id='poModal']/div/div/div[1]/button/span");
	
	/*
	
	private By mrpopuno  = By.id("purchaseno");
	
	
	private By  = By.xpath("");
	private By  = By.xpath("");
	private By  = By.xpath("");
	private By  = By.xpath("");
	private By  = By.xpath("");
	private By  = By.xpath("");
	private By  = By.xpath("");
	private By  = By.xpath("");
	*/
	
	
	
	/*public MaterialRequisitionPage(WebDriver driver)
	{
		
		this.driver=driver;
	}*/
public void clickpurchasemenu()
	{
		driver.findElement(purchasemenu).click();
		logger.info("----------click purchase menu--------------------");
	}
	public void clickmaterialrequisition()
	{
		driver.findElement(materialrequisition).click();
		logger.info("----------click material requisition option--------------------");
	}
	public void clickaddmaterialrequisition()
	{
		driver.findElement(Addmaterialrequisitionbtn).click();
		logger.info("----------click Addmaterialrequisition--------------------");
	}
	public void Selcompany(String Companyname)
	{			
		WaitHelper wh =new WaitHelper(driver);
		wh.waitForElementvisible(driver, selcomapny,Duration.ofSeconds(20));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(selcomapny, Companyname);
	}
	public void SelMRproject(String projectname)
	{			
		WaitHelper wh =new WaitHelper(driver);
		wh.waitForElementvisible(driver, selmrproject,Duration.ofSeconds(20));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(selmrproject, projectname);
	}
	public void Typetaskdescription(String tasknamedescr)
	{
		driver.findElement(MRtaskdescription).sendKeys(tasknamedescr);
	}
	public void clickcreatemrbtn()
	{
		driver.findElement(Createmrbtn).click();
	}
	public void selmaterial(String materialname) 
	{
		WaitHelper wh =new WaitHelper(driver);
		wh.waitForElementvisible(driver, selmaterial,Duration.ofSeconds(20));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(selmaterial, materialname);
	}
	public void filterMRproject(String projectname) 
	{
		WaitHelper wh =new WaitHelper(driver);
		wh.waitForElementvisible(driver, selMRproject,Duration.ofSeconds(20));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(selMRproject, projectname);
	}
	public void selMRfrom(String MRfrom) 
	{
		WaitHelper wh =new WaitHelper(driver);
		wh.waitForElementvisible(driver, selMRfrom,Duration.ofSeconds(20));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(selMRfrom, MRfrom);
	}
	public void clickEditmaterialrequisition()
	{
		this.EditMR.click();
		logger.info("----------click edit of the  material requisition option--------------------");
	}
	public void clickAddPOMR()
	{
		this.AddPOMR.click();
		logger.info("----------click ADD PO of the  material requisition option--------------------");
	}
	public void clickMRitemcheckbox()
	{
		driver.findElement(MRitemaddPOcheckbox).click();
	
		logger.info("----------click ADD PO of the  material requisition option--------------------");
	}
	
	public void selrequisitionitem(String requisitionitem) 
	{
		WaitHelper wh =new WaitHelper(driver);
		wh.waitForElementvisible(driver, Requisitionitemname,Duration.ofSeconds(20));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(Requisitionitemname, requisitionitem);
	}
	public void selrequisitionunit(String unit) 
	{
		WaitHelper wh =new WaitHelper(driver);
		wh.waitForElementvisible(driver, Requisitionunit,Duration.ofSeconds(20));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(Requisitionunit, unit);
		//wh.waitForElementtoselect(driver, Duration.ofSeconds(20),Requisitionunit);
	}
	public void Typemrquantity(String mrquantity)
	{
		driver.findElement(requisitionquantity).sendKeys(mrquantity);
	}
	public void Typemrrequisitiondate(String mrrequisitiondate)
	{
		driver.findElement(requisitiondate).sendKeys(mrrequisitiondate);
	}
	public void Typemrrmks(String mrremarks)
	{
		driver.findElement(requisitionremarks).sendKeys(mrremarks);
	}
	public void clickmrcreatebtn()
	{
		this.Requisitioncreate.click();
		
	}
	public void selprojectmrWPO(String project) 
	{
		WaitHelper wh =new WaitHelper(driver);
		wh.waitForElementvisible(driver, selmrwithoutpoproject,Duration.ofSeconds(20));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(selmrwithoutpoproject, project);
			}
	
	public void ClickaddbillwithoutPO()
	{
		WaitHelper wh =new WaitHelper(driver);
		driver.findElement(AddbillwithoutPOMR).click();
	}
	public void ClickaddbillwithPO()
	{
		WaitHelper wh =new WaitHelper(driver);
		driver.findElement(AddbillwithPOMR).click();
	}
	public void selcompanymrWPO(String Cmpny) 
	{
		WaitHelper wh =new WaitHelper(driver);
		wh.waitForElementvisible(driver, selmrcompany,Duration.ofSeconds(20));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(selmrcompany, Cmpny);
	}
	public void selexpheadmrWPO(String Exphead) 
	{
		WaitHelper wh =new WaitHelper(driver);
		wh.waitForElementvisible(driver, selmrexphead,Duration.ofSeconds(30));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(selmrexphead, Exphead);
	}
	public void selvendormrWPO(String vendorname) 
	{
		WaitHelper wh =new WaitHelper(driver);
		wh.waitForElementvisible(driver, selmrwithoutpovendor,Duration.ofSeconds(30));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(selmrwithoutpovendor, vendorname);
	}
	public void selwarehousemrWPO(String warehouse) 
	{
		WaitHelper wh =new WaitHelper(driver);
		wh.waitForElementvisible(driver, selmrwithoutpowarehouse,Duration.ofSeconds(30));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(selmrwithoutpowarehouse, warehouse);
	}
	public void Typemrbillno(String mrbillno)
	{
		driver.findElement(mrwpobillno).sendKeys(mrbillno);
	}
	public void Typemrpuno(String mrpuno)
	{
		driver.findElement(mrpopuno).sendKeys(mrpuno);
	}
	
	public void Typemrdescr(String mrdescr)
	{
		driver.findElement(description).sendKeys(mrdescr);
	}
	public void Clickmrsavewpobtn()
	{
		driver.findElement(savemrdtailsbtn).click();
	}
	public void Clickaddbillitemrbtn()
	{
		driver.findElement(Addbillitemsmrbtn).click();
	}
	public void selbillitemsmrWPO() 
	{
		WaitHelper wh =new WaitHelper(driver);
		wh.waitForElementvisible(driver, selmrbillitem,Duration.ofSeconds(30));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingIndex(selmrbillitem,1);
	}
	public void additemquantity()
	{
		driver.findElement(mrbillquantity).sendKeys(RandomStringUtils.randomNumeric(1));
	}
	public void additemrate()
	{
		driver.findElement(mrbillrate).sendKeys(RandomStringUtils.randomNumeric(1));
	}
	public void selbillunitmrWPO() 
	{
		WaitHelper wh =new WaitHelper(driver);
		wh.waitForElementvisible(driver, selmrbillitemunit,Duration.ofSeconds(30));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingIndex(selmrbillitemunit,0);
	}
	public void clickmrbillsavebtn()
	{
		driver.findElement(mrbillsavebtn).click();
	}
	public void clickmrmodalclosebtn()
	{
		driver.findElement(addpomodalclosebtn).click();
	}
	
}
