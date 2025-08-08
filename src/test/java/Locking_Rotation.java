import org.openqa.selenium.ScreenOrientation;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class Locking_Rotation {
	
	@Test
	public void lockUnlock() throws InterruptedException {
		AppiumDriver driver =  ProjectUtilities_Initialization.createAppiumDriver();
		
		((AndroidDriver)driver).lockDevice();
		System.out.println("device locked");
		Thread.sleep(3000);
		
		((AndroidDriver)driver).unlockDevice();
		System.out.println("device unlocked");
		
	}
	@Test
	public void Rotation() throws InterruptedException {
		AppiumDriver driver =  ProjectUtilities_Initialization.createAppiumDriver();
		
		((AndroidDriver)driver).rotate(ScreenOrientation.LANDSCAPE);
		Thread.sleep(2000);
		
		((AndroidDriver)driver).rotate(ScreenOrientation.PORTRAIT);
		Thread.sleep(2000);
		
	}
}
