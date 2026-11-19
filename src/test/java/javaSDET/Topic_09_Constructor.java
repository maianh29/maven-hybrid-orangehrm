package javaSDET;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Topic_09_Constructor {

    String name;

    //Constructor
    public Topic_09_Constructor(String name) {
        this.name = name;
    }

    //Khi chạy đa luồng và gọi đến hàm này
    //Phải chạy theo thứ tự
    public synchronized WebDriver getDriver(){
        WebDriver driver = null;
        if(driver instanceof FirefoxDriver){
            //Action
            driver = new FirefoxDriver();
        }
        return driver;
    }
}
