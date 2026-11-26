package core;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class BaseTest {
    private WebDriver driver;

    protected WebDriver getBrowserDriver(String appURL, String browserName){
        
        switch (browserName){
            case "Firefox":
                driver = new FirefoxDriver();
                break;
            case "Chrome":
                driver = new ChromeDriver();
                break;
            case "Edge":
//                EdgeOptions edgeOptions = new EdgeOptions();
//                edgeOptions.addArguments("--edge-skip-compat-layer-relaunch");
//                driver = new EdgeDriver(edgeOptions);
                driver = new EdgeDriver();
                break;
            default:
                throw new RuntimeException("Browser name is not valid");
        }

        driver.get(appURL);
        driver.manage().window().setPosition(new Point(0,0));
        //tgian chờ ngầm định áp dụng cho tất cả các lệnh tìm kiếm Element
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().window().maximize();

        return driver;
    }
}
