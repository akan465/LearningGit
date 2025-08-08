import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class Assign_3and4 {
	AndroidDriver driver;
	
	@Test
	public void Uninstallapp() throws InterruptedException, MalformedURLException {
		UiAutomator2Options uiO = new UiAutomator2Options();
		
		String apkPath = System.getProperty("user.dir") + "//src//test//resources//ApiDemos-debug.apk";
		uiO.setCapability("platformName", "Android");
		uiO.setCapability("appium:automationName", "uiautomator2");
		uiO.setCapability("appium:deviceName", "pixel_6_pro" );
		uiO.setCapability("appium:app", apkPath);
		
		AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"),uiO);
 		String currentpackage = ((AndroidDriver)driver).getCurrentPackage();
		((AndroidDriver)driver).removeApp(currentpackage);
		System.out.println("App uninstalled");
	}
	
	@Test
	public void installappl() throws MalformedURLException {
		UiAutomator2Options uiO = new UiAutomator2Options();
		String apkPath = System.getProperty("user.dir") + "//src//test//resources//ApiDemos-debug.apk";
		uiO.setCapability("platformName", "Android");
		uiO.setCapability("appium:automationName", "uiautomator2");
		uiO.setCapability("appium:deviceName", "pixel_6_pro" );
		uiO.setCapability("appium:app", apkPath);
		
		AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"),uiO);
 		String currentpackage = ((AndroidDriver)driver).getCurrentPackage();
		((AndroidDriver)driver).installApp(apkPath);
		System.out.println("App installed");

	}
}
