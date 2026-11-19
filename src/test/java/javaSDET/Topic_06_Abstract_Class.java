package javaSDET;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public abstract class Topic_06_Abstract_Class {
    //Sẽ có cả hàm non-abstract và abstract
    //ko cho phép khởi tạo
    //Chỉ cho kế thừa

    // OOP: Abstraction

    //Lấy dữ liệu ra (khác void)
    public String getFullName(){
        WebDriver driver = new FirefoxDriver();
        return null;
    }

    //Action(void)
    public void setFullName(){

    }


}
