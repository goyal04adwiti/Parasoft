package pagesparasoft;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class homepage {

    WebDriver driver;

    // Constructor
    public homepage(WebDriver driver) {

        this.driver = driver;
    }

    // Locators

    By logoutButton = By.linkText("Log Out");

    By openNewAccount =
            By.linkText("Open New Account");

    // Methods

    public boolean validateSuccessfulLogin() {

        return driver.findElement(logoutButton)
                .isDisplayed();
    }

    public void clickOpenNewAccount() {

        driver.findElement(openNewAccount).click();
    }
}
