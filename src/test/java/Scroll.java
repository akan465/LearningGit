import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class Scroll {
	
	@Test
	public void ScrollingGesture() throws InterruptedException {
		AppiumDriver driver = ProjectUtilities_Initialization.createAppiumDriver();
		
		WebElement ele1 = driver.findElement(AppiumBy.accessibilityId("Views")); //click on views
		ele1.click();
		
		//locator of area
		WebElement area = driver.findElement(AppiumBy.xpath("//android.widget.ListView[@resource-id=\"android:id/list\"]"));
		
		Thread.sleep(3000);
		BaseUtilAppium.scrollDownUserCount(driver, area, 3);
	}
	@Test
	public void scrollingUp() throws InterruptedException {
        AppiumDriver driver = ProjectUtilities_Initialization.createAppiumDriver();
		
		WebElement ele1 = driver.findElement(AppiumBy.accessibilityId("Views")); //click on views
		ele1.click();
		
		//locator of area
		WebElement area = driver.findElement(AppiumBy.xpath("//android.widget.ListView[@resource-id=\"android:id/list\"]"));
		
		BaseUtilAppium.scrollDownUserCount(driver, area, 3);
		Thread.sleep(2000);
		BaseUtilAppium.scrollUp(driver, area, 2);
		
		
		
		
	}

}
