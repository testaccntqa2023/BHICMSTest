package com.bhicmspkg.Pages;

import java.awt.Robot;
import java.time.LocalDate;
import java.util.Properties;

import org.apache.commons.lang.RandomStringUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.bhicmspkg.Helper.DropdownHelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;

public class CashbalancePage {
	WebDriver driver;
	Robot robo;
	Properties pr=new Properties();
	private final Logger logger=LoggerHelper.getLogger(CashbalancePage.class);
		
	public CashbalancePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//li//a[text()='Cash Balance']") public WebElement cashbalance;
	@FindBy(xpath = "//a[text()='Add Cash Balance']") public WebElement addcashbalance;
	@FindBy(xpath = "//*[@id='Cashbalance_company_id']") public WebElement cashblncecmp;
	@FindBy(xpath = "//*[@id='Cashbalance_cashbalance_type']") public WebElement cashbalancetype;
	@FindBy(xpath = "//*[@id='date_from']") public WebElement cashbalancedate;
	@FindBy(xpath = "//*[@id='Cashbalance_bank_id']") public WebElement bankname;
	@FindBy(xpath = "//*[@id='Cashbalance_cashbalance_opening_balance']") public WebElement openingbalance;
	@FindBy(xpath="//*[@id='cashbalance-form']/div[2]/input[1]")public WebElement createbtn;
	
	public void clickcashbalance()
	{
	this.cashbalance.click();

	}
	public void clickaddcashbalance() throws InterruptedException
	{
		this.addcashbalance.click();
		Thread.sleep(2000);
	}
	public void selcashbalancecmpny(String cmpny) throws InterruptedException
	{
		DropdownHelper dpsel=new DropdownHelper(driver)	;
		dpsel.SelectUsingVisibleText(this.cashblncecmp, cmpny);
		Thread.sleep(2000);
	}
	public void selcashbalancetype(String cashbalatype)
	{
		DropdownHelper dpsel=new DropdownHelper(driver)	;
		dpsel.SelectUsingVisibleText(this.cashbalancetype, cashbalatype);
	}
	public void typecashbalancedate()
	{
		LocalDate todaydate=java.time.LocalDate.now();
		this.cashbalancedate.clear();
		this.cashbalancedate.sendKeys(""+todaydate);
	}
	public void selcashbankname(String bankname)
	{
		DropdownHelper dpsel=new DropdownHelper(driver)	;
		dpsel.SelectUsingVisibleText(this.bankname, bankname);
	}
	
	public void typeopeningbalance() throws InterruptedException
	{
		this.openingbalance.sendKeys("1"+RandomStringUtils.randomNumeric(1)+"00000");
		this.openingbalance.sendKeys(Keys.TAB);
		Thread.sleep(2000);
	}
	public void typeinhandopeningbalance() throws InterruptedException
	{
		this.openingbalance.sendKeys("2"+RandomStringUtils.randomNumeric(1)+"0000");
		this.openingbalance.sendKeys(Keys.TAB);
		Thread.sleep(2000);
	}
	public void clickcreatebtn() throws InterruptedException
	{
		//JavascriptHelper js=new JavascriptHelper(driver);
		//js.scrollToElemet(this.createbtn);
		Thread.sleep(2000);
		 JavascriptExecutor e =(JavascriptExecutor)driver;
	       e.executeScript("arguments[0].click();", this.createbtn);
		//this.createbtn.click();
	}
}
