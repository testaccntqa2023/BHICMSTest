package com.bhicmspkg.Utility;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

public class Fileupload {

	
	public void Fileuploadtest(String filelocation)
	{
		try {

			Robot robo=new Robot();
			StringSelection ss=new StringSelection(filelocation);
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
			robo.keyPress(KeyEvent.VK_CONTROL);
			robo.keyPress(KeyEvent.VK_V);
			robo.keyRelease(KeyEvent.VK_V);

			robo.keyPress(KeyEvent.VK_ENTER);
			robo.keyRelease(KeyEvent.VK_ENTER);
		}
		catch(Exception ex)
		{
			System.out.println("File not uploaded "+ex);
		}
	
	
	}
	
}
