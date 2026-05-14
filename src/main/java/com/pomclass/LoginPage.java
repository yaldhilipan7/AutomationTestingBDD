package com.pomclass;

import java.security.Identity;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	/// LOGIN PAGE

	@FindBy(xpath = "//a[@class='ico-login']")
	WebElement login;

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getLogin() {
		return login;
	}

	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getLoginBTN() {
		return loginBTN;
	}

	@FindBy(id = "Email")
	WebElement username;

	@FindBy(id = "Password")
	WebElement password;

	public WebElement getCheckbox() {
		return checkbox;
	}

	public void setCheckbox(WebElement checkbox) {
		this.checkbox = checkbox;
	}

	@FindBy(xpath = "//input[@id='RememberMe']")
	WebElement checkbox;

	@FindBy(xpath = "//input[@class='button-1 login-button']")
	WebElement loginBTN;

	//// CATEGORIES SECTION

	@FindBy(xpath = "(//div[@class=\"listbox\"])[1]")
	WebElement categories;

	public WebElement getCategories() {
		return categories;
	}

	public WebElement getProductName() {
		return productName;
	}

	@FindBy(xpath = "(//div[@class=\"listbox\"])[1]")
	WebElement productName;

	/// APPAREL AND SHOES

	@FindBy(xpath = "(//a[contains(text(),'Apparel & Shoes')])[3]")
	WebElement apparelShoes;

	// SORT

	public WebElement getApparelShoes() {
		return apparelShoes;
	}

	public void setApparelShoes(WebElement apparelShoes) {
		this.apparelShoes = apparelShoes;
	}

	public WebElement getSortby() {
		return sortby;
	}

	public void setSortby(WebElement sortby) {
		this.sortby = sortby;
	}

	public WebElement getDisplay() {
		return display;
	}

	public void setDisplay(WebElement display) {
		this.display = display;
	}

	public WebElement getViewas() {
		return viewas;
	}

	public void setViewas(WebElement viewas) {
		this.viewas = viewas;
	}

	public WebElement getProduct() {
		return product;
	}

	public void setProduct(WebElement product) {
		this.product = product;
	}

	public WebElement getAddtocart() {
		return addtocart;
	}

	public void setAddtocart(WebElement addtocart) {
		this.addtocart = addtocart;
	}

	@FindBy(id = "products-orderby")
	WebElement sortby;

	// DISPLAY

	@FindBy(id = "products-pagesize")
	WebElement display;

	// VIEW AS

	@FindBy(id = "products-viewmode")
	WebElement viewas;

	// PRODUCT SELECTION

	@FindBy(xpath = "//img[@alt=\"Picture of Casual Golf Belt\"]")
	WebElement product;

	@FindBy(id = "add-to-cart-button-40")
	WebElement addtocart;

	// (//li[@class="inactive"])[5]

}
