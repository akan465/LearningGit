import java.net.MalformedURLException;
import java.net.URL;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class ProjectUtilities_Initialization {
	
	
public static AppiumDriver appiumDriver;
	
	
	
	public static AppiumDriver createAppiumDriver() throws InterruptedException {
		
		UiAutomator2Options auto = new UiAutomator2Options();

		//Thread.sleep(10000);
		String apkPath = System.getProperty("user.dir") + "//src//test//resources//ApiDemos-debug.apk";
		auto.setCapability("appium:app", apkPath);
		//auto.setCapability("appium:udid", "dbe984ed");

		try {
			URL url = new URL("http://127.0.0.1:4723/"); //this will come from appium server
			//URL url = new URL("http://192.168.1.11:4723/");
			appiumDriver = new AppiumDriver(url, auto);
			//appiumDriver =  new AndroidDriver(url, auto);
			System.out.println("SessionId" +appiumDriver.getSessionId());
		} catch (MalformedURLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return appiumDriver;
	}
}


