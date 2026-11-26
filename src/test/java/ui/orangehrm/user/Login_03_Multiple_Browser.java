package ui.orangehrm.user;

//import thư viện

import core.BasePage;
import core.BaseTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.time.Duration;

//import class/ interface từ package khác

public class Login_03_Multiple_Browser extends BaseTest {
    private WebDriver driver;
    private BasePage basePage;
    private String appUrl;

    //TestNG đọc 2 tham số từ file XML và truyền vào beforeClass
    @Parameters({"appUrl", "browser"})
    @BeforeClass
    public void beforeClass(String appURL, String browserName){
        //lưu tham số URL vào biến (field) của class
        appUrl = appURL; //nếu trùng tên dùng this

        //Kế thừa BaseTest để dùng được getBrowserDriver()
        //khởi tạo trình duyệt tương ứng.
        driver = getBrowserDriver(appURL, browserName);

        basePage = BasePage.getInstance(); //đối tượng chứa các hàm thao tác chung.
    }

    @Test
    public void Login_01_Empty(){
        basePage.openPageUrl(driver, appUrl);

        basePage.sendkeyToElement(driver,"//input[@name='username']","");
        basePage.sendkeyToElement(driver,"//input[@name='password']","");
        basePage.clickToElement(driver,"//button[contains(@class,'orangehrm-login-button')]");

        Assert.assertEquals(basePage.getElementText(driver, "//input[@name='username']/parent::div/following-sibling::span"),"Required");
        Assert.assertEquals(basePage.getElementText(driver, "//input[@name='password']/parent::div/following-sibling::span"),"Required");
    }

    //@Test
    public void Login_02_Invalid_Username(){
        basePage.openPageUrl(driver, appUrl);

        basePage.sendkeyToElement(driver,"//input[@name='username']","anh@gmail.com");
        basePage.sendkeyToElement(driver,"//input[@name='password']","admin123");
        basePage.clickToElement(driver,"//button[contains(@class,'orangehrm-login-button')]");

        Assert.assertEquals(basePage.getElementText(driver, "//p[contains(@class,'oxd-alert-content-text')]"),"Invalid credentials");
    }

    //@Test
    public void Login_03_Invalid_Password(){
        basePage.openPageUrl(driver, appUrl);

        basePage.sendkeyToElement(driver,"//input[@name='username']","Admin");
        basePage.sendkeyToElement(driver,"//input[@name='password']","admin123!@#$%");
        basePage.clickToElement(driver,"//button[contains(@class,'orangehrm-login-button')]");

        Assert.assertEquals(basePage.getElementText(driver, "//p[contains(@class,'oxd-alert-content-text')]"),"Invalid credentials");
    }

    //@Test
    public void Login_04_Valid_Username_Password(){
        basePage.openPageUrl(driver, appUrl);

        basePage.sendkeyToElement(driver,"//input[@name='username']","Admin");
        basePage.sendkeyToElement(driver,"//input[@name='password']","admin123");
        basePage.clickToElement(driver,"//button[contains(@class,'orangehrm-login-button')]");

        Assert.assertTrue(isAllLoadingIconInvisible());

        Assert.assertEquals(basePage.getElementText(driver, "//div[@class='oxd-topbar-header-title']//h6"),"Dashboard");
    }

    private boolean isAllLoadingIconInvisible() {
        return basePage.waitListElementInvisible(driver,"//div[contains(@class,'div.oxd-loading-spinner')]");
    }

    @AfterClass
    public void afterClass(){
        driver.quit();
    }
}
