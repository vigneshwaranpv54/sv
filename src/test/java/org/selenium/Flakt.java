package org.selenium;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flakt {
	
	public static void main(String[]args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		
		WebElement search =driver.findElement(By.className("Pke_EE"));
		 search.sendKeys("iphone 15"+Keys.ENTER);
		 
		 
		 String oldwindow =driver.getWindowHandle();
		 
		 WebElement phclick=driver.findElement (By.className("KzDlHZ"));
		 phclick.click();
		 
		Set<String>handles= driver.getWindowHandles();
		for (String newwindow : handles) {
		WebElement headphone	=driver.findElement(By.className("DByuf4"));
		headphone.click();
		
		
		Set<String>handles2=driver.getWindowHandles();
		for (String newscreen : handles2) {
			if(!handles2.equals(oldwindow)) {
				
			driver.close();
			
			
		}
			
		}
		
		driver.switchTo().window(oldwindow);
		 
		 
		 
		}}} 
		 
	
