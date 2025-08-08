import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class Swipe {
	
	@Test
	public static void swipeleftright() throws InterruptedException {
        AppiumDriver driver = ProjectUtilities_Initialization.createAppiumDriver();
//android.widget.TextView[@content-desc="Gallery"]
        
        WebElement ele1 = driver.findElement(AppiumBy.accessibilityId("Views")); //click on views
		ele1.click();
		
		Thread.sleep(2000);
		WebElement areagallery = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Gallery\")"));
		areagallery.click();
		
		Thread.sleep(2000);
		WebElement areaphotos = driver.findElement(AppiumBy.xpath("//android.widget.TextView[@content-desc=\"1. Photos\"]"));
		areaphotos.click();
		
		Thread.sleep(4000);
		WebElement area = driver.findElement(AppiumBy.id("io.appium.android.apis:id/gallery"));
		
		BaseUtilAppium.Swiping(driver, area, 3);
		BaseUtilAppium.Swipingright(driver, area, 2);
		
		
	}

}
