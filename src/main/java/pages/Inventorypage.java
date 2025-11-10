package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import base.BaseClass;
import io.cucumber.java.en.Then;

public class Inventorypage extends BaseClass {
	
/*public WelcomePage(ChromeDriver driver) {
	this.driver=driver;
}*/
	

	@Then("It should be logged in")
	public Inventorypage clikCrmsfa() {
WebElement cart =	getDriver().findElement(By.id("shopping_cart_container"));

if(cart.isDisplayed()) {
	System.out.println("Login Successful - Cart is displayed");
}
        return this;
	}

}
