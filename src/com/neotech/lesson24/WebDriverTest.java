package com.neotech.lesson24;

public class WebDriverTest {

	public static void main(String[] args) {

		WebDriver driver1 = new ChromeDriver(); //upcasting
		driver1.openBrowser();
		
		ChromeDriver driver2 = (ChromeDriver)driver1; //downcasting
		driver2.openBrowser();
		driver2.openFast();
		
		WebDriver driver3 = new WebDriver();
		FirefoxDriver driver4 = (FirefoxDriver) driver3;//downcasting
		driver4.openBrowser();
	}

}
