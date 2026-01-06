package org.webtable;

import java.util.List;

import org.base.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class WebTableWithHeading extends Base{
	public static void main(String[] args) {
	launchchromeBrwoser(getDriver());
	maximize();
	launchUrl("https://www.w3schools.com/html/html_tables.asp");
	WebElement table = getDriver().findElement(By.id("customers"));
	List<WebElement> heading = table.findElements(By.tagName("th"));
	for(WebElement x:heading ) {
		System.out.println(x.getText());
}
	List<WebElement> allrow = table.findElements(By.tagName("tr"));
	for(WebElement eachrow:allrow) {
		List<WebElement> cell = eachrow.findElements(By.tagName("td"));
		for(WebElement x:cell) {
			String text=x.getText();
			System.out.println(text);
		}
	}
	
}}