package baseparasoft;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import io.github.bonigarcia.wdm.WebDriverManager;
import utilsparasoft.ConfigReader;

public class TestBase {

    public WebDriver driver;

    ConfigReader config =
            new ConfigReader();

    public void initialization() {

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        // Reading URL from properties file
        driver.get(config.getUrl());
    }
}
