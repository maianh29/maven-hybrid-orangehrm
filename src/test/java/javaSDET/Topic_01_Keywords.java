package javaSDET;

//Class kế thừa Class: extends
//Class kế thừa Interface: implements

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Topic_01_Keywords implements Topic_02 {
    //Chỉ có hàm non-abstract
    //Khởi tạo, kế thừa bình thường

    //========== Data Type ==========

    //kiểu dữ liệu nguyên thủy (Primitive Type)
    char c='a';
    byte bNumber = 10;
    short sNumber = 100;
    int iNumber = 1000;
    long lNumber = 10000;
    float fNumber = 15.7f;
    double dNumber = 45.88d;
    boolean bStatus = true;

    //Kiểu dữ liệu tham chiếu (Reference Type)
    String fullName = "Automation Test";
    String firstName = null;

    //========== Access Modifier ==========

    //Variable
    private String studentName = "";
    String studentAddress = "";
    protected int studentAge = 30;
    public double studentPoint = 9.5;

    //Method
    private void TC_01(){
        WebDriver driver = new FirefoxDriver();
        Topic_01_Keywords topic = new Topic_01_Keywords();
        //Topic_06_Abstract_Class topic06 = new Topic_06_Abstract_Class();
    }

    void TC_02(){}

    protected void TC_03(){}

    public void TC_04(){}

    @Override
    public void clearStudent() {
        //Tự implement lại ở đây
    }

    //Class/ Interface/ Enum/ Annotation/ Record
    //public

}
