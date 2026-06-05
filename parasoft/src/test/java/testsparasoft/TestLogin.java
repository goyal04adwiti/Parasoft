package testsparasoft;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import baseparasoft.TestBase;
import pagesparasoft.homepage;
import pagesparasoft.loginpage;
import utilsparasoft.ConfigReader;


public class TestLogin extends TestBase {

    loginpage loginPage;
    homepage homePage;
    ConfigReader config;

    @BeforeMethod
    public void setUp() {
        initialization();
        loginPage = new loginpage(driver);
        homePage = new homepage(driver);
        config = new ConfigReader();
    }

    @Test
    public void verifyLoginFunctionality() throws InterruptedException {

        Thread.sleep(2000);

        boolean loginText = loginPage.validateLoginOption();
        Assert.assertTrue(loginText);

        Thread.sleep(2000);

        loginPage.loginToApplication(
                config.getUsername(),
                config.getPassword()
        );

        Thread.sleep(3000);

        boolean logoutVisible = homePage.validateSuccessfulLogin();
        Assert.assertTrue(logoutVisible);

        Thread.sleep(2000);

        homePage.clickOpenNewAccount();

        Thread.sleep(5000);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}