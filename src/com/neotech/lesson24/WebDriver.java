package com.neotech.lesson24;

public class WebDriver {

	public void openBrowser() {
		System.out.println("open browser");
	}
}

class ChromeDriver extends WebDriver{
	@Override
	public void openBrowser() {
		System.out.println("open chrome browser");
}
	public void openFast() {
		System.out.println("Chrome opens fast!");
	}
}

class FirefoxDriver extends WebDriver{
	@Override
	public void openBrowser() {
		System.out.println("open firefox browser");
}
}

class EdgeDriver extends WebDriver{
	@Override
	public void openBrowser() {
		System.out.println("open edge browser");
}
}