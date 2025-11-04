package org.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://www.google.com/");

		String title = driver.getTitle();

		System.out.println("The Title" + title);

		Thread.sleep(3000);

		driver.quit();

	}

}
