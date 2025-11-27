package trialtest;

import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.bhicmspkg.TestBase.TestBase;

import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;


public class Screenshotest extends TestBase {
  @Test
  public void Amazonscreenshot() throws IOException {
	 // WebDriver driver=new ChromeDriver();
	  driver.get("https://www.amazon.in/");
	  Screenshot fullw=new AShot().shootingStrategy(ShootingStrategies.viewportPasting(2000)).takeScreenshot(driver);
		ImageIO.write(fullw.getImage(), "png", new File("C:\\Users\\divya\\OneDrive\\Desktop\\Works\\CMS_WORKSPACE\\BHCMSTest\\amazonfullhomepage.png"));

		
	  File screenshot=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	 FileUtils.copyFile(screenshot, new File("C:\\Users\\divya\\OneDrive\\Desktop\\Works\\CMS_WORKSPACE\\BHCMSTest\\amazonhomepage.png"));
  }
}
