import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class Assign_6Screenshot {

	@Test
	public void takeScreenshot() throws MalformedURLException {
		UiAutomator2Options uiO = new UiAutomator2Options();
		String apkPath = System.getProperty("user.dir") + "//src//test//resources//ApiDemos-debug.apk";
		uiO.setCapability("platformName", "Android");
		uiO.setCapability("appium:automationName", "uiautomator2");
		uiO.setCapability("appium:deviceName", "pixel_6_pro" );
		uiO.setCapability("appium:app", apkPath);
		
		AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"),uiO);
		File srcFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String filename = "AssignmentScreenshot6.JPEG";
		File destFile = new File("D:\\Akanksha-MyWorkspace3\\Appium_Automation\\test-output");
		
//		String filename = "Akanmylistener.JPEG";
//		File scrsht = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//		try {
//			FileHandler.copy(scrsht, new File(filename));
//		} catch (IOException e) {
//			e.printStackTrace();
//		}
//		File file1 = new File(filename);
//		
//		System.out.println("Test case fail: " + result.getName());
//		System.out.println(result.getThrowable());
//		
	}
}
