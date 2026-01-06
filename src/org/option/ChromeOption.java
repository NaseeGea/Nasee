package org.option;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;

public class ChromeOption {
public static void main(String[] args) {

	ChromeOptions options= new ChromeOptions();
	//options.merge(capabilities);
	options.addArguments("--start-maximized");//open browser in maximized mode
	options.addArguments("--disable-popup-blocking");//Disable popup blocking
	//options.addArguments("--headless=new");
	//options.addArguments("--incognito");//open browser in incognito mode
	options.addArguments("--window-size=590,520");//set a specific window size
	//options.addArguments("--ignore-certificate-error");
	
	
	WebDriver driver= new ChromeDriver(options);
	    driver.get("https://www.redbus.in/");
//    driver.get("https://untrusted-root.badssl.com/");
//	String title = driver.getTitle();
//	System.out.println(title);
//	System.out.println("Browser running in headless mode");
	String currentUrl = driver.getCurrentUrl();
	System.out.println(currentUrl);
}}
