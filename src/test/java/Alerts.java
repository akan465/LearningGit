import org.openqa.selenium.Alert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class Alerts {
	
	@Test
	public void handleAlert() throws InterruptedException {
		Alert alt;
		AppiumDriver driver = ProjectUtilities_Initialization.createAppiumDriver();
		
		driver.findElement(AppiumBy.xpath("//android.widget.TextView[@content-desc=\"App\"]")).click();
		Thread.sleep(3000);
		driver.findElement(AppiumBy.accessibilityId("Alert Dialogs")).click();
		 
		Thread.sleep(5000);
		driver.findElement(AppiumBy.id("io.appium.android.apis:id/two_buttons2ultra")).click();
		alt = driver.switchTo().alert();
		alt.accept();
		//alt.dismiss();
		
	}
	
	

}
