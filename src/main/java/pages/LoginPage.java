package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	private WebDriver driver;
	private By EmailTextField = By.xpath("//input[@type=\'email\']");
	private By PasswordField = By.xpath("//input[@name=\'Password\']");
	private By LoginButton = By.xpath("//button[@type='submit']");

	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	public void enterUserName(String username) {
		driver.findElement(EmailTextField).clear();
		driver.findElement(EmailTextField).sendKeys(username);
	}

	public void enterPassword(String password) {
		driver.findElement(PasswordField).clear();

		driver.findElement(PasswordField).sendKeys(password);

	}

	public void clickLogin() {
		driver.findElement(LoginButton).click();
	}

}
