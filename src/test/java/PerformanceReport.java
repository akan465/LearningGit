import java.util.List;

import org.testng.annotations.Test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class PerformanceReport {
	
	@Test
	public void testAppPerformancedata() throws InterruptedException {

		AppiumDriver driver = ProjectUtilities_Initialization.createAppiumDriver();
		List<String> allpackages = ((AndroidDriver) driver).getSupportedPerformanceDataTypes();

		System.out.println(allpackages);
		// [cpuinfo, memoryinfo, batteryinfo, networkinfo]

		String currentPackage = ((AndroidDriver) driver).getCurrentPackage();
		System.out.println("currentpackage " + currentPackage);

	    List<List<Object>> cpuinfor = ((AndroidDriver) driver).getPerformanceData(currentPackage, "cpuinfo", 10);

		System.out.println("cpuinfor " + cpuinfor);

		List<List<Object>> memoryinfo = ((AndroidDriver) driver).getPerformanceData(currentPackage, "memoryinfo",
				10);

		System.out.println("cpuinfor " + memoryinfo);

		List<List<Object>> batteryinfo = ((AndroidDriver) driver).getPerformanceData(currentPackage, "batteryinfo",
				10);

		System.out.println("cpuinfor " + batteryinfo);

		List<List<Object>> networkinfo = ((AndroidDriver) driver).getPerformanceData(currentPackage, "networkinfo",
				10);

		System.out.println("cpuinfor " + networkinfo);

	}

}


