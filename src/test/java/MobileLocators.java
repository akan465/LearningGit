import java.lang.foreign.AddressLayout;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MultiTouchAction;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidTouchAction;
import io.appium.java_client.touch.offset.ElementOption;

public class MobileLocators {
	
	@Test
	public void testAppiumLocator() throws InterruptedException {
		//ProjectUtilities_Initialization this will class name of utilies clas

		AppiumDriver driver = ProjectUtilities_Initialization.createAppiumDriver(); // ProjectUtilities_Initialization this will class name of utilies clas
		WebElement eleCont= driver.findElement(AppiumBy.accessibilityId("Content"));
		String ele1name = eleCont.getText();
		eleCont.click();
		Thread.sleep(3000);
		
		driver.navigate().back();
	}
	
	@Test
	public void ClickAccessibility() throws InterruptedException {
		AppiumDriver driver = ProjectUtilities_Initialization.createAppiumDriver();
		WebElement eleAcc = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Accessibility\")"));
		String ele2 = eleAcc.getText();
		eleAcc.click();
		Thread.sleep(2000);
		driver.navigate().back();
				
	}
	
	@Test
	public void ClickGraph() throws InterruptedException {
		AppiumDriver driver = ProjectUtilities_Initialization.createAppiumDriver();
		WebElement grap = driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\"Graphics\"]"));
		//String ele3 = grap.getText();
		grap.getText();
		grap.click();
		Thread.sleep(2000);
		driver.navigate().back();
		
		
		WebElement eleapp= driver.findElements(AppiumBy.className("android.widget.TextView")).get(4);
		String ele4 = eleapp.getText();
		eleapp.click();
		System.out.println("Tapped on: "  +ele4);
		
	}
	
	@Test
	public void multiElementTap() throws InterruptedException {
		AppiumDriver driver = ProjectUtilities_Initialization.createAppiumDriver();
		List<WebElement> elem1 = driver.findElements(AppiumBy.className("android.widget.TextView"));
	
	for (int i = 1; i<elem1.size();i++) {
		WebElement multi = elem1.get(i);
			System.out.println((i)  + ":" +multi.getText());
			multi.click();
			driver.navigate().back();
			i++;
			}
					
			
		}
		
	}


