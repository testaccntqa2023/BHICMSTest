package com.bhicmspkg.Config;

import java.util.Properties;


public class Config {
	Properties pr=new Properties();
	
	public Config(Properties pr)
	{
		this.pr=pr;
	}
	public String Getbrowser()
	{
		return pr.getProperty("browser");
	}
	public String Geturl()
	{
		
		return pr.getProperty("URL");
	}
	public String Getusername()
	{
		return pr.getProperty("username");
	}
	public String Getpassword()
	{
		return pr.getProperty("password");
	}
	//for normal user
	public String GetNormalusername()
	{
		return pr.getProperty("Normalusername");
	}
	public String GetNormaluserpassword()
	{
		return pr.getProperty("Normaluserpassword");
	}
	
	
	
	public String Getcompanyusername()
	{
		return pr.getProperty("activeusername");
	}
	public String Getactionproject()
	{
		return pr.getProperty("ActionProjectName");
	}
	public String Getpettycashuser()
	{
		return pr.getProperty("Pettycashuser");
	}
	public String GetAssignedusername()
	{
		return pr.getProperty("Assignedusername");
	}
	public String Getpurchaseitmmstrfile()
	{
		return pr.getProperty("purchitmmstrfile");
	}
	public String Getfilename()
	{
		return pr.getProperty("purchitmmstrfile");
	}
	public String Getcompanyname()
	{
		return pr.getProperty("Companyname");
	}
	public String Getsubcontractorname()
	{
		return pr.getProperty("subcontractorname");
	}
	public String Getvendorname()
	{
		return pr.getProperty("Vendorname");
	}
	public int getImplicitWait() {
		return Integer.parseInt(pr.getProperty("implicitwait"));
	}

	public int getExplicitWait() {
		return Integer.parseInt(pr.getProperty("Explicitwait"));
	}
	public int getPageLoadTimeOut() {
		return Integer.parseInt(pr.getProperty("PageLoadTimeOut"));
	}
	public String getwarehousename()
	{
		return pr.getProperty("Wharehousename");
	}
	public String getpjtfrmexmonth()
	{
		return pr.getProperty("pjtrptfromexpmonth");
	}
	public String getpjtrptfrmexyear()
	{
		return pr.getProperty("pjtrptfromexpyear");
	}
	public String getpjtrptfrmexday()
	{
		return pr.getProperty("pjtrptfromexpDay");
	}
	public String getpjttoexmonth()
	{
		return pr.getProperty("pjtrpttoexpmonth");
	}
	public String getpjtrpttoexyear()
	{
		return pr.getProperty("pjtrpttoexpyear");
	}
	public String getpjtrpttoexday()
	{
		return pr.getProperty("pjtrpttoexpDay");
	}
	public String GetFullybilledstatus()
	{
		return pr.getProperty("Fullybilledstatus");
	}
	public String GetPendingtobilledstatus()
	{
		return pr.getProperty("PendingToBeBilled");
	}
	public String Getpartilallybilledbillstatus()
	{
		return pr.getProperty("Partiallybilledstatus");
	}
	public String Getponotissuedbillstatus()
	{
		return pr.getProperty("PonotissuedBillingstatus");
	}
	public String Getpobillstatus()
	{
		return pr.getProperty("Billingstatus");
	}
	public String GetVendorpaymentdate()
	{
		return pr.getProperty("Vendorpaymentdate");
	}
	public String Getpaymentdate()
	{
		return pr.getProperty("paymentdate");
	}
	
	public String Getdayfrom()
	{
		return pr.getProperty("Dayfrom");
		
	}
	public String Getdayto()
	{
		return pr.getProperty("Dayto");
	}
	public String GetMonth()
	{
		return pr.getProperty("Month");
	}
	public String GetYear()
	{
		return pr.getProperty("Year");
	}
	public String Getmrtaskname()
	{
		return pr.getProperty("MRTaskname");
	}
}
