package com.bhicmspkg.Helper;

import java.util.Iterator;
import java.util.Set;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;

public class Windowhelper {
	private WebDriver driver;
	private Logger Log = LoggerHelper.getLogger(Windowhelper.class);

	public Windowhelper(WebDriver driver) {
		this.driver = driver;
		Log.debug("DropDownHelper : " + this.driver.hashCode());
	}
  public void SwitchtosecondWindow()
  {
	  Set<String> windowHandles = driver.getWindowHandles();

      // Use an iterator to switch to the desired window
      Iterator<String> iterator = windowHandles.iterator();
      String firstWindowHandle = iterator.next(); // Get the handle of the first window
      String secondWindowHandle = iterator.next();
	  driver.switchTo().window(secondWindowHandle);
	  
	  /*
	  
	  Set<String> windowHandles = driver.getWindowHandles();
      
      // Iterate through handles and switch to the desired window
      for(String handle : windowHandles){
          driver.switchTo().window(handle);
	  */
  }
  public void SwitchtofirstWindow()
  {
	  Set<String> windowHandles = driver.getWindowHandles();

      // Use an iterator to switch to the desired window
      Iterator<String> iterator = windowHandles.iterator();
      String firstWindowHandle = iterator.next(); // Get the handle of the first window
      String secondWindowHandle = iterator.next();
	  driver.switchTo().window(firstWindowHandle);
  
  }
  public void switchToFirstWindow() {
	    Set<String> windowHandles = driver.getWindowHandles();

	    if (!windowHandles.isEmpty()) {
	        Iterator<String> iterator = windowHandles.iterator();
	        String firstWindowHandle = iterator.next();
	        String secondWindowHandle = iterator.next();
	        driver.switchTo().window(secondWindowHandle);
	    } else {
	        System.out.println("No browser windows are open.");
	    }
	}

  public void Switchtocurrentactivewindow()
  {
	  String windowHandles = driver.getWindowHandle();
	  driver.switchTo().window(windowHandles);
  }
}

