import java.net.MalformedURLException;
import java.net.URL;
import org.testng.annotations.Test;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.appmanagement.ApplicationState;
public class Assign_2LaunchandCurrentState {
	AndroidDriver driver;
	
	@Test
	public void launchapp() {
		UiAutomator2Options uioptions = new UiAutomator2Options();
		uioptions.setDeviceName("pixel_9_pro_xl");
		uioptions.setPlatformName("Android");
		uioptions.setAutomationName("uiautomator2");
		uioptions.setAppPackage("io.appium.android.apis");
		uioptions.setAppActivity(".ApiDemos");
		
		String apkPath = System.getProperty("user.dir") + "//src//test//resources//ApiDemos-debug.apk";
		uioptions.setCapability("appium:app", apkPath);
		
		try {
			URL url = new URL("http://127.0.0.1:4723/");
			AppiumDriver appiumDriver = new AppiumDriver(url,uioptions);
		} catch (MalformedURLException e) {
			e.printStackTrace();
		}
}
	@Test
	public void getState() throws MalformedURLException {
		UiAutomator2Options uioptions = new UiAutomator2Options();
		driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"),uioptions);
		String appPackage = "io.appium.android.apis";
		ApplicationState stateapp = driver.queryAppState(appPackage); //for application current state
		System.out.println("Application current state is: "+stateapp); 
		
		driver.runAppInBackground(java.time.Duration.ofSeconds(5)); //run in background
		
		ApplicationState stateafter = driver.queryAppState(appPackage);
		System.out.println("Application state after running in background: "+stateafter);
	}	
}
