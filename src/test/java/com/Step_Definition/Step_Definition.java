package com.Step_Definition;

import com.baseclass.Base_Class;
import com.fasterxml.jackson.databind.deser.Deserializers.Base;
import com.pomclass.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Step_Definition extends Base_Class {

	LoginPage l = new LoginPage(driver);

	@Given("User has navigated to login page")
	public void user_has_navigated_to_login_page() {
		openURL("https://demowebshop.tricentis.com/");
	}

	@When("User clicks the login button")
	public void user_clicks_the_login_button() {
		clickOnElement(l.getLogin());

	}

	@When("User enters {string} in username field")
	public void user_enters_in_username_field(String string) {
		sendkey(l.getUsername(), string);

	}

	@When("User  enters {string} in password field")
	public void user_enters_in_password_field(String string) {
		sendkey(l.getPassword(), string);

	}

	@When("User clicks the checkbox")
	public void user_clicks_the_checkbox() {
		CheckBox(l.getCheckbox());
	}

	@Then("User clicks on login button")
	public void user_clicks_on_login_button() {
		clickOnElement(l.getLoginBTN());

	}
	// PRODUCT LISTING PAGE

	@Given("User navigates to category section")
	public void user_navigates_to_category_section() {
		moveToElement(l.getCategories());
	}

	@Given("User should wait for the products to display")
	public void user_should_wait_for_the_products_to_display() {

	}

	@Then("User should capture all the products in category section")
	public void user_should_capture_all_the_products_in_category_section() {
		getText(l.getProductName(), null);
	}

	// SORT APPAREL AND SHOES

	@Given("User navigates to apparel & shoes section")
	public void user_navigates_to_apparel_shoes_section() {
		moveToElement(l.getApparelShoes());
	}

	@When("User clicks the apparel & shoes menu")
	public void user_clicks_the_apparel_shoes_menu() {
		clickOnElement(l.getApparelShoes());
	}

	@When("User selects {string} sort by in dropdown")
	public void user_selects_sort_by_in_dropdown(String string) {
		SelectText(l.getSortby(), "Price: Low to High");
	}

	@Then("Product should be sorted in ascending alphabetical order")
	public void product_should_be_sorted_in_ascending_alphabetical_order() {

	}

	// DISPLAY APPAREL AND SHOES

	@Given("User is on the apparel & shoes section")
	public void user_is_on_the_apparel_shoes_section() {

	}

	@When("User selects {string} from display dropdown")
	public void user_selects_from_display_dropdown(String string) {
		SelectText(l.getDisplay(), "4");
	}

	@Then("Only {int} products should be displayed")
	public void only_products_should_be_displayed(Integer int1) {

	}

	// VIEW AS GRID IN APPAREL AND SHOES

	@When("User selects  view as in dropdown")
	public void user_selects_view_as_in_dropdown() {
		SelectIndex(l.getViewas(), 1);

	}

	@Then("Product should be displayed in list")
	public void product_should_be_displayed_in_list() {

	}

	// ADD TO CART

	@When("User clicks {string}")
	public void user_clicks(String string) {
		clickOnElement(l.getProduct());
	}

	@When("User clicks on {string}")
	public void user_clicks_on(String string) {
		clickOnElement(l.getAddtocart());
	}

	@Then("Product should be added to the shopping cart successfully is displayed")
	public void product_should_be_added_to_the_shopping_cart_successfully_is_displayed() {

	}

}
