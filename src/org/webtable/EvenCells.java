package org.webtable;

import java.util.List;

import org.base.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class EvenCells extends Base{
	public static void main(String[] args) {
		launchchromeBrwoser(getDriver());
		maximize();
		launchUrl("https://www.w3schools.com/html/html_tables.asp");
		WebElement table = getDriver().findElement(By.id("customers"));
		List<WebElement> allrows = table.findElements(By.tagName("tr"));
		for(int i = 1; i<allrows.size();i++) {
				List<WebElement> cell = allrows.get(i).findElements(By.tagName("td"));
				for(int j=1;j<cell.size();j++) {
					if(j%2==1) {
						String text=cell.get(j).getText();
						System.out.println(text);
					}
				}
				
				
				
		}}
}
