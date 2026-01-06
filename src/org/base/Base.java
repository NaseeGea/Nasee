package org.base;



		import java.util.Date;
		import java.util.List;

		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.openqa.selenium.firefox.FirefoxDriver;
		import org.openqa.selenium.ie.InternetExplorerDriver;

		
		public class Base {
				private static ThreadLocal<WebDriver> tdriver = new ThreadLocal<WebDriver>();

				public static WebDriver getDriver() {
					return tdriver.get();
				}

				public  static void launchchromeBrwoser(WebDriver driver) {
					driver=new ChromeDriver();
					tdriver.set(driver);
					
				}
				public static void maximize() {
					getDriver().manage().window().maximize();
				}
				public static void launchffBrwoser(WebDriver driver) {
					driver=new FirefoxDriver();
					
					tdriver.set(driver);
				}

				public static void IEBrwoser(WebDriver driver) {
					driver=new InternetExplorerDriver();
					
					tdriver.set(driver);
				}
				public static void 
				customizedXpathMethodWithAttribute(List<WebElement> allElementsTBwithText, String name, String value) {
					for(WebElement x : allElementsTBwithText ) { 
						
						String attribute = x.getAttribute("name");
						
						if(attribute.equals(name)) {
							x.sendKeys(value);
						}
					
					}
				}
				public static void 
				customizedXpathMethodWithText(List<WebElement> allElementsTBwithText, String name, String value) {
					for(WebElement x : allElementsTBwithText ) { 
						
						String text = x.getText();
						if(text.equals(name)) {
							x.sendKeys(value);
						}
					
					}
				}
		public static void  printAllText(List<WebElement> allElements) {
			for(WebElement x:allElements) {
				String text=x.getText();
				System.out.println(text);
			}
		}
		
		public static void selectDynamicDropdown(List<WebElement>alldropdown,String ddoption) {
			for(WebElement x:alldropdown) {
				String text =x.getText();
				if(text.equals(ddoption)) {
					System.out.println(text);
					x.click();
				}
			}
			

		}
				
			    //url
				public static void launchUrl(String url) {
					getDriver().get(url);
				}

				// sendKeys
				public static void sendKeys(WebElement ele, String val) {
					ele.sendKeys(val);
				}

				// Click
				public static void click(WebElement ele) {
					ele.click();
				}
				public static void date() {
					Date d = new Date();
					System.out.println(d);
				}
			}


