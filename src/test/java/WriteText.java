import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.AndroidDriver;


public class WriteText {
	
	@Test
	public void textField() throws InterruptedException {
      AppiumDriver driver = ProjectUtilities_Initialization.createAppiumDriver();
		
		WebElement ele1 = driver.findElement(AppiumBy.accessibilityId("Views")); //click on views
		ele1.click();
		
		//locator of area
		WebElement area = driver.findElement(AppiumBy.xpath("//android.widget.ListView[@resource-id=\"android:id/list\"]"));
		
		Thread.sleep(3000);
		BaseUtilAppium.scrollDownUserCount(driver, area, 3);
		
		driver.findElement(AppiumBy.accessibilityId("TextFields")).click();
		
		((AndroidDriver)driver).pressKey(new KeyEvent(AndroidKey.SHIFT_LEFT));
		((AndroidDriver)driver).pressKey(new KeyEvent(AndroidKey.Q));
		((AndroidDriver)driver).pressKey(new KeyEvent(AndroidKey.A));
		((AndroidDriver)driver).pressKey(new KeyEvent(AndroidKey.SPACE));
		((AndroidDriver)driver).pressKey(new KeyEvent(AndroidKey.T));
		((AndroidDriver)driver).pressKey(new KeyEvent(AndroidKey.E));
		((AndroidDriver)driver).pressKey(new KeyEvent(AndroidKey.S));
		((AndroidDriver)driver).pressKey(new KeyEvent(AndroidKey.T));
		

	}

}
