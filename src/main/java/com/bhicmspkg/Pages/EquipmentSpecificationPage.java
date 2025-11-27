package com.bhicmspkg.Pages;

import java.time.Duration;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.bhicmspkg.Helper.AlertHelper;
import com.bhicmspkg.Helper.DropdownHelper;
import com.bhicmspkg.Helper.GenericHelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Helper.WaitHelper;

public class EquipmentSpecificationPage {
	WebDriver driver;
	Properties pr=new Properties();
	GenericHelper gh;
	WaitHelper wh;
	PurchasePage puchpge;
	JavascriptHelper js=new JavascriptHelper(driver);
	private final Logger logger=LoggerHelper.getLogger(PurchasePage.class);
	
	public EquipmentSpecificationPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	private By Addequipments = By.xpath("//a[text()='Add Equipments']");
	private By Addequipmentspec = By.xpath("//a[text()='Add Equipments Specification']");
	private By equipmentspecname = By.id("EquipmentsSpecification_specification");
	
	private By equipspeccreatebtn = By.id("submitButton");
	private By Equipmentname = By.id("Equipments_equipment_name");
	private By SelMRcompany  = By.id("company_id");
	

	@FindBy(xpath="//*[@id='Equipments_equipment_unit']") public WebElement Equipmentunit;
	@FindBy(xpath="//*[@id='Equipments_specification']") public WebElement Equipmentspec;
	@FindBy(xpath="//*[@type='submit']")public WebElement equipspecification;
	
	@FindBy(xpath="//*[@id='equipments-form']/div/div[1]/div[3]/div/span")public WebElement equipspecfield;
	@FindBy(xpath="//*[@type='submit']")public WebElement equipcreatebtn;
	public void clickaddequipments()
	{
		driver.findElement(Addequipments).click();
	}
	public void Typeequipmentname(String Equipname)
	{
		driver.findElement(Equipmentname).sendKeys(Equipname);
	}
	public void selequipunit(String equipunit) 
	{
		WaitHelper wh =new WaitHelper(driver);
		wh.waitForElementvisible(driver, Equipmentunit, Duration.ofSeconds(20));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(Equipmentunit, equipunit);
	}
	public void selequipspec(String equipspec) 
	{
		//this.Equipmentspec.click();
		WaitHelper wh =new WaitHelper(driver);
		//wh.waitForElementvisible(driver, Equipmentspec, Duration.ofSeconds(20));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(Equipmentspec, equipspec);
	}
	public void clickequipcreatebtn()
	{
		this.equipcreatebtn.click();
		AlertHelper alert=new AlertHelper(driver);
		alert.AcceptAlert();
	}
	public void clickaddequipmentspecbtn()
	{
		driver.findElement(Addequipmentspec).click();
	}
	public void typeequipspecname(String eqpspecname) {
		driver.findElement(equipmentspecname).sendKeys(eqpspecname);
		
	}
	public void clickcreateequipmentspecbtn()
	{
		driver.findElement(equipspeccreatebtn).click();
	}
	public void clickcreateequipmentspecfield()
	{
		this.equipspecfield.click();
	}
	
}
