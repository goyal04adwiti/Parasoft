package pagesparasoft;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class loginpage {

    WebDriver driver;

    // Constructor
    public loginpage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By username = By.name("username");

    By password = By.name("password");

    By loginButton = By.xpath("//input[@value='Log In']");

    By customerLoginText =
            By.xpath("//h2[text()='Customer Login']");

    // Methods

    public boolean validateLoginOption() {

        return driver.findElement(customerLoginText)
                .isDisplayed();
    }

    public void loginToApplication(String user, String pass) {

        driver.findElement(username).sendKeys(user);

        driver.findElement(password).sendKeys(pass);

        driver.findElement(loginButton).click();
    }
}
