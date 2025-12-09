package day5;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.junit.Test;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;

public class learnscreenshots {
	@Test

	public void Screenshot() throws IOException {
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.myntra.com/");
		File source = driver.getScreenshotAs(OutputType.FILE);
		File destination=new File("./screenshot/myntrapage.png");
		FileUtils.copyFile(source,destination);
	}

}
