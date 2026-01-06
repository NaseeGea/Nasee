package org.option;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DeskTopPopUp {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		String username ="admin";
		String password = "admin";
		String url="https://"+ username + ":" + password + "@" +"the-internet.herokuapp.com/basic_auth";
		driver.get(url);
	
	}

}
