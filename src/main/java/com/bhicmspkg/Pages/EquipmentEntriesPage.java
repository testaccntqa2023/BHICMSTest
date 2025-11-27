package com.bhicmspkg.Pages;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.bhicmspkg.Helper.DropdownHelper;
import com.bhicmspkg.Helper.GenericHelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Helper.WaitHelper;

public class EquipmentEntriesPage{
	WaitHelper wait;
WebDriver driver;
Properties pr=new Properties();
GenericHelper gh;
JavascriptHelper js;
SubcontractorPage subcntr;
WaitHelper wh;
private final Logger logger=LoggerHelper.getLogger(ConsumptionRequestPage.class);
public EquipmentEntriesPage(WebDriver driver)
{
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy(xpath="//li//a[contains(text(),'RMS')]")public WebElement RMSmenu;
@FindBy(xpath="//li//a[contains(text(),'Equipments Entries')]")public WebElement Equipmententries;
@FindBy(xpath="//div//input[@value='Add Entries']")public WebElement Addequipentirybtn;
@FindBy(xpath="//*[@id='EquipmentsEntries_company_id']")public WebElement selcmpny;
@FindBy(xpath="//*[@id='EquipmentsEntries_project_id']")public WebElement selequippjt;
@FindBy(xpath="//*[@id='EquipmentsEntries_subcontractor_id']")public WebElement selequipsubcntr;
@FindBy(xpath="//*[@id='EquipmentsEntries_expensehead_id']")public WebElement  selequipexphead;
@FindBy(xpath="//*[@id='EquipmentsEntries_description']")public WebElement selequipdescr;
@FindBy(xpath="//*[@id='EquipmentsEntries_date']")public WebElement equipmentdate;
@FindBy(xpath="//*[@name='EquipmentsItems[equipments][0][equipment_id]']")public WebElement equipmntname;
@FindBy(xpath="//*[@name='EquipmentsItems[0][unit]']")public WebElement equipmentunit;
@FindBy(xpath="//*[@name='EquipmentsItems[0][quantity]']")public WebElement equipmentquntity;
@FindBy(xpath="//*[@name='EquipmentsItems[equipments][0][quantity]']")public WebElement updateequipmentqnty;

@FindBy(xpath="//*[@name='EquipmentsItems[0][rate]']")public WebElement equipmntrate;
@FindBy(xpath="//*[@id='buttonsubmit']")public WebElement equipmntaddbtn;
@FindBy(xpath="//div//button[@id='buttonsubmit']")public WebElement equipmntupdatebutton;

public void clickElement(WebElement element) {
    try {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
        System.out.println("Clicked on the element successfully.");
    } catch (Exception e) {
        System.out.println("Failed to click on the element: " + e.getMessage());
    }
}
public void clickrmsmenu()
{
	this.RMSmenu.click();
}
public void ClickEquipmentEntries()
{
clickElement(Equipmententries);	
}
public void clickAddequipmententrybtn()
{
	clickElement(Addequipentirybtn);
}
public void selequipmentcompany(String companyname) throws InterruptedException
{
	wait=new WaitHelper(driver);
	wait.waitForElementvisible(driver, selcmpny, Duration.ofSeconds(40));
	DropdownHelper dpsel=new DropdownHelper(driver);
	dpsel.SelectUsingVisibleText(this.selcmpny, companyname);
	wait=new WaitHelper(driver);
	wait.waitForElementtoselect(driver, selcmpny, Duration.ofSeconds(90));
	Thread.sleep(2000);
	wait=new WaitHelper(driver);
	wait.waitForElementvisible(driver, selequippjt, Duration.ofSeconds(60));
}

public void selequipmentpjt(String pjtnme) throws InterruptedException
{
	wait=new WaitHelper(driver);
	wait.waitForElementvisible(driver, selequippjt, Duration.ofSeconds(40));
	DropdownHelper dpsel=new DropdownHelper(driver);
	dpsel.SelectUsingVisibleText(this.selequippjt, pjtnme);
	wait=new WaitHelper(driver);
	wait.waitForElementtoselect(driver, selequippjt, Duration.ofSeconds(40));

	wait=new WaitHelper(driver);
	wait.waitForElementvisible(driver, selequipsubcntr, Duration.ofSeconds(50));
}
public void selequipmentsubcntr(String subcntr)
{
	wait=new WaitHelper(driver);
	wait.waitForElementvisible(driver, selequipsubcntr, Duration.ofSeconds(40));
	DropdownHelper dpsel=new DropdownHelper(driver);
	dpsel.SelectUsingVisibleText(this.selequipsubcntr, subcntr);
	wait=new WaitHelper(driver);
	wait.waitForElementtoselect(driver, selequippjt, Duration.ofSeconds(40));
	wait=new WaitHelper(driver);
	wait.waitForElementvisible(driver, selequipexphead, Duration.ofSeconds(50));
}
public void selequipmentexphead(String exphead)
{
	wait=new WaitHelper(driver);
	wait.waitForElementvisible(driver, selequipexphead, Duration.ofSeconds(40));
	DropdownHelper dpsel=new DropdownHelper(driver);
	dpsel.SelectUsingVisibleText(this.selequipexphead, exphead);
	wait=new WaitHelper(driver);
	wait.waitForElementtoselect(driver, selequippjt, Duration.ofSeconds(40));
	//wait=new WaitHelper(driver);
	//wait.waitForElementvisible(driver, selwarehouse, Duration.ofSeconds(50));
}

public void typeequipdescr()
{
	this.selequipdescr.sendKeys("Equipment entries from Accounts");
}
public void typeequipdate()
{
	this.equipmentdate.clear();
	LocalDate Today_date=java.time.LocalDate.now();
	  this.equipmentdate.sendKeys(""+Today_date);
	this.equipmentdate.sendKeys(Keys.ENTER);
	wait=new WaitHelper(driver);
	wait.waitForElementvisible(driver, equipmntname, Duration.ofSeconds(50));
}
public void selequipmentname(String equipname)
{
	wait=new WaitHelper(driver);
	wait.waitForElementvisible(driver, equipmntname, Duration.ofSeconds(70));
	DropdownHelper dpsel=new DropdownHelper(driver);
	dpsel.SelectUsingVisibleText(this.equipmntname, equipname);
	wait=new WaitHelper(driver);
	wait.waitForElementtoselect(driver,equipmntname, Duration.ofSeconds(40));
	wait=new WaitHelper(driver);
	wait.waitForElementvisible(driver, equipmentunit, Duration.ofSeconds(50));
}
public void selequipmentunit(String equipunit)
{
	wait=new WaitHelper(driver);
	wait.waitForElementvisible(driver, equipmentunit, Duration.ofSeconds(70));
	DropdownHelper dpsel=new DropdownHelper(driver);
	dpsel.SelectUsingVisibleText(this.equipmentunit, equipunit);
	wait=new WaitHelper(driver);
	wait.waitForElementtoselect(driver,equipmntname, Duration.ofSeconds(40));
}
public void Typeequipqntity(String qntity)
{
	this.equipmentquntity.sendKeys(qntity);
}
public void Typeeditequipqntity(String qntity)
{
	this.updateequipmentqnty.sendKeys(Keys.BACK_SPACE);
	this.updateequipmentqnty.sendKeys(Keys.CLEAR);
	this.updateequipmentqnty.sendKeys(qntity);
}

public void typeequipmntrate(String rate)
{
	this.equipmntrate.sendKeys(rate);
}
public void clickequipmntadd()
{
	this.equipmntaddbtn.click();
}
public void GotoEquipmententriesList()
{
	clickElement(RMSmenu);
	clickElement(Equipmententries);
}
public void ApproveEquipmententries(String Projectname)
{
	List<WebElement>consumptionlst=driver.findElements(By.xpath("//table//tbody//tr"));
	for(int i=1;i<=consumptionlst.size();i++)
	{
		String pjtname=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[4]")).getText();
		String status=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[11]")).getText();
		if(Projectname.equals(pjtname)&&status.equals("Pending"))
		{
			driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[1]//span")).click();
			
			driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[1]/div[1]/div[2]//ul//li//a[@title='Approve']")).click();
			logger.info("-------Equipment Entries Approved successfully---------");
			break;
		}
	}
}
public void EditEquipmentEntries(String Projectname)
{
	List<WebElement>equipmentlst=driver.findElements(By.xpath("//table//tbody//tr"));
	for(int i=1;i<=equipmentlst.size();i++)
	{
		String pjtname=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[4]")).getText();
		String status=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[11]")).getText();
		if(Projectname.equals(pjtname)&&status.equals("Pending"))
		{
			driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[1]//span")).click();
			
			driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[1]//div[1]//div[2]//ul//li[1]//a[@title='Edit']")).click();
			Typeeditequipqntity("1");
			 clickElement(equipmntupdatebutton);
			logger.info("-------Consumption Request Updated successfully---------");
			break;
		}
	}
}

/*
 * public void GetAllSpecification() { List<WebElement>
 * specificationlst=driver.findElements(By.id(
 * "//*[@id='Specification_specification']//option")); for(int
 * i=0;i<=specificationlst.size();i++) { String
 * specificationtext=driver.findElement(By.id(
 * "//*[@id='Specification_specification']//option['+i+']")).getText();
 * System.out.println("specifications are"+specificationtext); } }
 */
public boolean verifysuccessfull() throws InterruptedException
{
	logger.info("----------------verify--------------------");
	Thread.sleep(2000);
	return driver.getPageSource().contains("Success");
	
}

}