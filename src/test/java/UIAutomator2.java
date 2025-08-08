import java.net.MalformedURLException;
import java.net.URL;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class UIAutomator2 {
	
	public void UiAutomatio() {
		
	UiAutomator2Options uiO = new UiAutomator2Options();
	
	String apkPath = System.getProperty("user.dir") + "//src//test//resources//ApiDemos-debug.apk";
	uiO.setCapability("appium:app", apkPath);
	//uiO.setCapability("appium:udid", "dbe984ed");

	
	try {
		URL url = new URL("http://192.168.1.7:4723/");
		AppiumDriver appiumDriver = new AppiumDriver(url,uiO);
	} catch (MalformedURLException e) {
		e.printStackTrace();
	}
	
	}
}
