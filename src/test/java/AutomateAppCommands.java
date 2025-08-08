import java.time.Duration;

import org.testng.annotations.Test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class AutomateAppCommands {
	
	
	@Test
	public void testAppCommand() throws InterruptedException {
		AppiumDriver driver = ProjectUtilities_Initialization.createAppiumDriver();
		
		//this will return current package of the app
		//"com.google.android.apps.nexuslauncher" <-- this should be the output
//		Thread.sleep(2000);
 		String currentpackage = ((AndroidDriver)driver).getCurrentPackage();
//		System.out.println("Name of my current package :" +currentpackage);
//		
//		
//		Thread.sleep(3000);
//		
		//kill the app
//		((AndroidDriver)driver).terminateApp(currentpackage);
//		System.out.println("Terminate the App :" +((AndroidDriver)driver).queryAppState(currentpackage));
//		
		
		//to run in background
//		((AndroidDriver)driver).runAppInBackground(Duration.ofSeconds(10));
//		System.out.println("current State is :" +((AndroidDriver)driver).queryAppState(currentpackage));
		
		//uninstall the app
		((AndroidDriver)driver).removeApp(currentpackage);
		System.out.println("State after uninstall done: "+((AndroidDriver)driver).queryAppState(currentpackage));
		Thread.sleep(7000);
		
		
		//install the app
		String apkPath = System.getProperty("user.dir") + "//src//test//resources//ApiDemos-debug.apk";
		((AndroidDriver)driver).installApp(apkPath);
		Thread.sleep(5000);
		
		
		//Activate the app
		((AndroidDriver)driver).activateApp(currentpackage);
		System.out.println("Activate the app after install : "+((AndroidDriver)driver).queryAppState(currentpackage));
		
		//current state of the app
		System.out.println("current state : " +((AndroidDriver)driver).queryAppState(currentpackage));
	}

}
