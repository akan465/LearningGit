import org.openqa.selenium.WebElement;

import com.google.common.collect.ImmutableMap;
import org.openqa.selenium.remote.RemoteWebElement;


import io.appium.java_client.AppiumDriver;

public class BaseUtilAppium {
	
	public static void scrollDownUserCount(AppiumDriver driver, WebElement area, int count ) {
		for(int i=0; i<count; i++) {
			
			driver.executeScript("mobile: scrollGesture", ImmutableMap.of("elementId", ((RemoteWebElement)area).getId(),
					"direction","down","percent", 1.0));
			System.out.println(" iterations " +i);
			
		}
		
	}
	
	public static void scrollUp(AppiumDriver driver,WebElement area, int count) {
		driver.executeScript("mobile: scrollGesture", ImmutableMap.of("elementId", ((RemoteWebElement)area).getId(),
				"direction","up","percent", 1.0));
	}
	
	public static void Swiping(AppiumDriver driver, WebElement area, int count) {
		driver.executeScript("mobile: swipeGesture", ImmutableMap.of("elementId", ((RemoteWebElement)area).getId(),
				"direction" , "left", "percent", 1.0));
		
	}
	
	public static void Swipingright(AppiumDriver driver, WebElement area, int count) {
		driver.executeScript("mobile: swipeGesture", ImmutableMap.of("elementId", ((RemoteWebElement)area).getId(),
				"direction" , "right", "percent", 1.0));
		
	
	
	}
}
