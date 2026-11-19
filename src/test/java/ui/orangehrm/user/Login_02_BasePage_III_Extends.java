package ui.orangehrm.user;

//import thư viện

import core.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

//import class/ interface từ package khác

public class Login_02_BasePage_III_Extends extends BasePage{
    private WebDriver driver;
    private String appUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

    @BeforeClass
    public void beforeClass(){
        driver = new FirefoxDriver();

        //tgian chờ ngầm định áp dụng cho tất cả các lệnh tìm kiếm Element
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().window().maximize();
    }

    @Test
    public void Login_01_Empty(){
        openPageUrl(driver, appUrl);

        sendkeyToElement(driver,"//input[@name='username']","");
        sendkeyToElement(driver,"//input[@name='password']","");
        clickToElement(driver,"//button[contains(@class,'orangehrm-login-button')]");

        Assert.assertEquals(getElementText(driver, "//input[@name='username']/parent::div/following-sibling::span"),"Required");
        Assert.assertEquals(getElementText(driver, "//input[@name='password']/parent::div/following-sibling::span"),"Required");
    }

    @Test
    public void Login_02_Invalid_Username(){
        openPageUrl(driver, appUrl);

        sendkeyToElement(driver,"//input[@name='username']","anh@gmail.com");
        sendkeyToElement(driver,"//input[@name='password']","admin123");
        clickToElement(driver,"//button[contains(@class,'orangehrm-login-button')]");

        Assert.assertEquals(getElementText(driver, "//p[contains(@class,'oxd-alert-content-text')]"),"Invalid credentials");
    }

    @Test
    public void Login_03_Invalid_Password(){
        openPageUrl(driver, appUrl);

        sendkeyToElement(driver,"//input[@name='username']","Admin");
        sendkeyToElement(driver,"//input[@name='password']","admin123!@#$%");
        clickToElement(driver,"//button[contains(@class,'orangehrm-login-button')]");

        Assert.assertEquals(getElementText(driver, "//p[contains(@class,'oxd-alert-content-text')]"),"Invalid credentials");
    }

    @Test
    public void Login_04_Valid_Username_Password(){
        openPageUrl(driver, appUrl);

        sendkeyToElement(driver,"//input[@name='username']","Admin");
        sendkeyToElement(driver,"//input[@name='password']","admin123");
        clickToElement(driver,"//button[contains(@class,'orangehrm-login-button')]");

        Assert.assertTrue(isAllLoadingIconInvisible());

        Assert.assertEquals(getElementText(driver, "//div[@class='oxd-topbar-header-title']//h6"),"Dashboard");
    }

    private boolean isAllLoadingIconInvisible() {
        return waitListElementInvisible(driver,"//div[contains(@class,'div.oxd-loading-spinner')]");
    }

    @AfterClass
    public void afterClass(){
        driver.quit();
    }
}
