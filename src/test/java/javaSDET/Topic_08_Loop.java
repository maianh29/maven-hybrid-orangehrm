package javaSDET;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

public class Topic_08_Loop {
    //non-static
    String address="12 add";

    //Phạm vi static là chia sẻ cho toàn bộ system sử dụng
    static String name = "Automation FC";

    //Hằng số
    static final String AGE ="52";

    @Test
    public void TC_01(){
        Topic_08_Loop tp = new Topic_08_Loop();
        tp.address="15";

        //Thuộc phạm vi class
        Topic_08_Loop.name="Test";

        //ko đc phép gán lại
        //Topic_08_Loop.AGE ="52";

        String osName = "Windows 11";
        String separator = null;
        WebDriver driver;

        //Condition Statement
        //if-else
        if(osName.contains("Windows")){
            separator = "\\";
        }else {
            separator = "/";
        }

        //switch-case
        String browserName = "Chrome";
        switch (browserName){
            case "Chrome":
                driver = new ChromeDriver();
                break;
            case "Firefox":
                driver = new FirefoxDriver();
                break;
            case "Edge":
                driver = new EdgeDriver();
                break;
            default:
                throw  new RuntimeException("Browser name is not supported");
        }

        //Loop Statement
        int studentNumber = 10;

        //Classic for
        //for
        for(int i=0;i<studentNumber;i++){
            System.out.println(i);
        }

        for(int i=0;i<studentNumber;i++){
            if(i==5) {
                System.out.println(i);
            }
        }

        List<String> stdName = new ArrayList<String>();
        // For-Each
        for(String std:stdName){
            System.out.println(std);
        }

        //while
        int x=0;
        while (x<studentNumber){
            System.out.println(studentNumber);
            x++;
        }

        //do-while
        int z=10;
        do{
            System.out.println(z);
            z++;
        }while (z<studentNumber);

        //Nếu như element ko đc tìm thấy thì cũng ko bị lỗi
        try{
            //Happy case
            driver.findElement(By.cssSelector("")).isDisplayed();
        }catch (NoSuchElementException exception){
            //Edge Case
            System.out.println(exception.getMessage());
        }finally {
            //Close Connection: DB/ File/..
        }
    }
}
