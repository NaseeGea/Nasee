package org.webtable;

import java.util.List;

import org.base.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class WebTable extends Base{
	public static void main(String[] args) {
		launchchromeBrwoser(getDriver());
		maximize();
		launchUrl("https://www.w3schools.com/html/html_tables.asp");
		WebElement table = getDriver().findElement(By.id("customers"));
		List<WebElement> rows = table.findElements(By.tagName("tr"));
		for(WebElement x:rows ) {
		List<WebElement> cell = x.findElements(By.tagName("td"));
		for(WebElement eachCell :cell) {
			String text=eachCell.getText();
			System.out.println(text);
}
}
}
}