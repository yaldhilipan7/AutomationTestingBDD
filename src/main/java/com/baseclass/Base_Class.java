package com.baseclass;

import java.awt.Checkbox;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Base_Class {

	public static WebDriver driver;

	public static void browserLaunch() {
		System.setProperty("webdriver.chrome.driver;",
				"C:\\Users\\Admin\\eclipse-workspace\\AutomationTestingBDD\\Driver\\chromedriver.exe");
		driver = new ChromeDriver();
	}

	public static void openURL(String url) {
		driver.get(url);
	}

	public static void maximize() {
		driver.manage().window().maximize();

	}

	public static void sendkey(WebElement e ,String text) {
		e.sendKeys(text);
	

	}
	public static void CheckBox(WebElement e) {
		e.click();
		

	}

	public static void inputValues(WebElement e, String value) {
		e.sendKeys(value);
	}

	public static void clickOnElement(WebElement e) {
		e.click();
	}

	public static void quit() {
		driver.quit();
	}

	public static void navigateTo(String url) {
		driver.navigate().to(url);

	}

	public static void navigateBack() {
		driver.navigate().back();
	}

	public static void navigateForward() {
		driver.navigate().forward();
	}

	public static void refresh() {
		driver.navigate().refresh();
	}

	public static void get(String url) {
		driver.get(url);

	}

	public static void getText(WebElement e, String text) {
		e.getText();

	}

	public static void isDisplayed(WebElement e) {
		e.isDisplayed();
	}

	public static void SelectText(WebElement e, String products) {
		Select Select = new Select(e);
		Select.selectByVisibleText(products);
	}

	public static void SelectIndex(WebElement e, int i) {
		Select Select = new Select(e);
		Select.selectByIndex(i);
		
	}

	public static void scroll(WebElement e) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView();", e);
	}

	public static void moveToElement(WebElement e) {
		Actions action = new Actions(driver);
		action.moveToElement(e).perform();
	}

	public static void wait(WebElement e) throws InterruptedException {
		Thread.sleep(3000);

	}

}
