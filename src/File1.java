import java.io.File;
import java.io.IOException;
import java.util.List;

import org.base.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class File1 extends Base {
	public static void main(String[] args) throws InterruptedException, IOException {
//		Thread.sleep(5000);
//		launchchromeBrwoser(getDriver());
//		maximize();
//	launchUrl("https://the-internet.herokuapp.com/upload");
//	WebElement fileUploadInput = getDriver().findElement(By.id("file-upload"));
	File f=new File("C:\\Users\\nalee\\workspace\\Alert\\file\\New Text Document.xml");
	boolean newFile = f.createNewFile();
//	
//	String absolutePath = fileToUpload.getAbsolutePath();
//	
//	fileUploadInput.sendKeys(absolutePath);
//
// WebElement subbtn = getDriver().finSdElement(By.xpath("//input[@class='button']"));
// click(subbtn);
	}

}
