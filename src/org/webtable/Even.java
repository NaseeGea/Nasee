package org.webtable;

import java.util.Iterator;
import java.util.List;

import org.base.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Even extends Base{
	public static void main(String[] args) {
		launchchromeBrwoser(getDriver());
		maximize();
		launchUrl("https://www.w3schools.com/html/html_tables.asp");
		WebElement table = getDriver().findElement(By.id("customers"));
		List<WebElement> allrows = table.findElements(By.tagName("tr"));
		int row=1;
		for(int i = 1; i<allrows.size();i++) {
			if(i%2==0) {
				List<WebElement> cell = allrows.get(i).findElements(By.tagName("td"));
			
				for(WebElement eachCell : cell) {
					String text= eachCell.getText();
System.out.println(text);
				}
					
			}
			
		}
		
		
		}
		
	}

