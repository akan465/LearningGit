import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class ClickandLongClick {
	
	
	@Test
	public void ClickViews() throws InterruptedException {
		
		AppiumDriver driver = ProjectUtilities_Initialization.createAppiumDriver();
		
		//Click on views
		WebElement view1 = driver.findElement(AppiumBy.accessibilityId("Views"));
		view1.click();
		
		//click on Drag and Drop
		Thread.sleep(3000);
		driver.findElement(AppiumBy.accessibilityId("Drag and Drop")).click();
		Thread.sleep(2000);
		
		//longclick
		WebElement longClickElement = driver.findElement(AppiumBy.id("io.appium.android.apis:id/drag_dot_1"));

		((JavascriptExecutor) driver).executeScript("mobile: longClickGesture",
		ImmutableMap.of("elementId", ((RemoteWebElement) longClickElement).getId()));
		
		Thread.sleep(5000);	
	}

}
 