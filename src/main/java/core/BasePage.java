package core;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public class BasePage {

    // CÁCH 2
    // Hàm static để lấy ra instance của chính class này
    // 1 biến static/ hàm static có thể gọi ra trực tiếp từ phạm vi class
    public static BasePage getInstance(){
        return new BasePage();
    }

    //1. Access Modifier:
    // public: Tất cả các class trong cùng/ khác package đều sử dụng được các hàm này
    // Chỉ muốn cho class nào kế thừa mới dùng thôi => ko dùng public
    // protected: Chỉ class nào kế thừa mới dùng được => Sẽ dùng
    // private: Chỉ cho các hàm trong cùng class này sử dụng
    // default: Chỉ cho các class trong cùng package sử dụng => ko dùng default
    // Các class trong package pageObjects ko dùng đc

    //2. Kiểu dữ liệu của hàm: void / int / String / boolean / WebElement / List<WebElement> / ...
    //  Nó sẽ liên quan đến chức năng mình viết trong thân hàm.
    //  Dùng cái hàm nào cuả Selenium thì nó trả về cái gì -> define kiểu dữ liệu của hàm tương ứng

    //3. Tên hàm: Đặt tên có nghĩa theo chức năng đang cần viết.
    //  - Convention tuân theo chuẩn của từng ngôn ngữ lập trình (Java).
    //  - lowerCamelCase: Từ đầu tiên viết thường – chữ cái đầu tiên của các từ tiếp theo sẽ viết hoa.

    //4. Có tham số hay không (Tùy vào chức năng cần viết)
    //  Dùng cái hàm nào của Selenium

    //5. Kiểu dữ liệu trả về cho hàm
    //  - Nếu như có return dữ liệu thì sẽ khớp với kiểu dữ liệu ở số 2.
    //  - Nếu như có return thì nó là cái step cuối cùng.

    // ======================================== BROWSER ========================================

    public void openPageUrl(WebDriver driver, String pageUrl){
        driver.get(pageUrl);
    }

    public String getPageTitle(WebDriver driver){
        return driver.getTitle();
    }

    public String getPageUrl(WebDriver driver){
        return driver.getCurrentUrl();
    }

    public String getPageSource(WebDriver driver){
        return driver.getPageSource();
    }

    public void backToPage(WebDriver driver){
        driver.navigate().back();
    }

    public void forwardToPage(WebDriver driver){
        driver.navigate().forward();
    }

    public void refreshPage(WebDriver driver){
        driver.navigate().refresh();
    }

    // ======================================== ALERT / FRAME ========================================

    private Alert waitAlertPresence(WebDriver driver){
        return new WebDriverWait(driver, Duration.ofSeconds(LONG_TIMEOUT))
                .until(ExpectedConditions.alertIsPresent());
    }

    public void acceptToAlert(WebDriver driver){
        waitAlertPresence(driver).accept();
     }

    public void cancelToAlert(WebDriver driver){
        waitAlertPresence(driver).dismiss();
    }

    public void sendkeyToAlert(WebDriver driver, String keyToSend){
        waitAlertPresence(driver).sendKeys(keyToSend);
    }

    public void getTextAlert(WebDriver driver){
        waitAlertPresence(driver).getText();
    }


    public void switchToFrame(WebDriver driver, String locator){
        driver.switchTo().frame(getWebElement(driver, locator));
    }

    public void switchToDefaultContent(WebDriver driver){
        driver.switchTo().defaultContent();
    }

    // ======================================== WINDOWS ========================================

    public void sleepInSecond(int timeInSecond){
        try {
            Thread.sleep(timeInSecond*1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    //Chỉ áp dụng với 2 Window/Tab
    public void switchToWindowByID(WebDriver driver, String windowID) {
        // Lấy ra Window ID của 2 cửa sổ/ tab
        Set<String> allIDs = driver.getWindowHandles();
        // Duyệt qua từng ID
        for (String id : allIDs) {
            // Nếu ID nào # vs ID truyền vào
            if (!id.equals(windowID)) {
                // thì switch qua
                driver.switchTo().window(id);
                break;
            }
        }
    }

    //2 Window/ Tab trở lên
    public void switchToWindowByTitle(WebDriver driver, String title) {
        Set<String> allIDs = driver.getWindowHandles();
        for (String id : allIDs) {
            driver.switchTo().window(id);
            // Kiểm tra nếu Page Title hiện tại = vs Title mong đợi
            if (driver.getTitle().equals(title)) {
                break;
            }
        }
        sleepInSecond(2);
    }

    //2 Window/ Tab trở lên
    public void switchToWindowByContainTitle(WebDriver driver, String containTitle) {
        Set<String> allIDs = driver.getWindowHandles();
        for (String id : allIDs) {
            driver.switchTo().window(id);
            if (driver.getTitle().equals(containTitle)) {
                break;
            }
        }
        sleepInSecond(2);
    }

    public void closeAllWindow(WebDriver driver, String windowID) {
        Set<String> allIDs = driver.getWindowHandles();
        for (String id : allIDs) {
            if (!id.equals(windowID)) {
                driver.switchTo().window(id);   //Switch sang window cần đóng
                driver.close();     //đóng window hiện tại
            }
        }
        driver.switchTo().window(windowID);     //Quay lại parent window
    }

    // ======================================== ELEMENT ========================================

    private By getByXpath(String locator){
        return By.xpath(locator);
    }

    private WebElement getWebElement(WebDriver driver, String locator){
        return driver.findElement(getByXpath(locator));
    }

    private List<WebElement> getListElement(WebDriver driver, String locator){
        return driver.findElements(getByXpath(locator));
    }

    public void clickToElement(WebDriver driver, String locator){
        getWebElement(driver, locator).click();
    }

    public void sendkeyToElement(WebDriver driver, String locator, String keyToSend){
        getWebElement(driver, locator).sendKeys(keyToSend);
    }

    public String getElementText(WebDriver driver, String locator){
        return getWebElement(driver, locator).getText();
    }

    //*********

    public String getElementDOMAttribute(WebDriver driver, String locator, String attributeName){
        return getWebElement(driver, locator).getDomAttribute(attributeName);
    }

    public String getElementDOMProperty(WebDriver driver, String locator, String propertyName){
        return getWebElement(driver, locator).getDomProperty(propertyName);
    }

    public String getElementCss(WebDriver driver, String locator, String propertyName){
        return getWebElement(driver, locator).getCssValue(propertyName); //tab rules
    }

    public String getHexaByRGBA(String rgbaColor){
        return Color.fromString(rgbaColor).asHex().toUpperCase();
    }

    public int getListElementNumber(WebDriver driver, String locator){
        return getListElement(driver, locator).size();
    }

    //DROPDOWN

    public void selectItemInDropdown(WebDriver driver, String locator, String valueItem){
        new Select(getWebElement(driver, locator)).selectByVisibleText(valueItem);
    }

    public String getSelectedItemInDropdown(WebDriver driver, String locator){
        return new Select(getWebElement(driver, locator))
                .getFirstSelectedOption().getText();
    }

    public boolean isDropdownMultiple(WebDriver driver, String locator){
        return new Select(getWebElement(driver, locator)).isMultiple();
    }

    public void selectItemSelectableDropdown(WebDriver driver, String parentLocator, String childLocator, String itemValue){
        clickToElement(driver, parentLocator);
        sleepInSecond(2);
        // Chờ cho các item đc load ra hết
        WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(LONG_TIMEOUT));
        //Khi điều kiện thỏa mãn, until() trả về luôn danh sách List<WebElement>
        List<WebElement> childItems = explicitWait.until(ExpectedConditions
                .presenceOfAllElementsLocatedBy(getByXpath(childLocator)));
        for (WebElement item : childItems) {
            if (item.getText().equals(itemValue)){
                item.click();
                break;
            }
        }
    }

    private final int SHORT_TIMEOUT = 10;
    private final int LONG_TIMEOUT = 30;

    //RADIO & CHECKBOX

    public boolean isElementDisplayed(WebDriver driver, String locator){
        waitElementVisible(driver, locator);
        return getWebElement(driver, locator).isDisplayed();
    }

    public boolean isElementSelected(WebDriver driver, String locator){
        waitElementSelected(driver, locator);
        return getWebElement(driver, locator).isSelected();
    }

    public boolean isElementEnable(WebDriver driver, String locator){
        return getWebElement(driver, locator).isEnabled();
    }

    public void checkToCheckBox(WebDriver driver, String locator){
        if(!isElementSelected(driver, locator)){
            clickToElement(driver,locator);
        }
    }

    public void uncheckToCheckBox(WebDriver driver, String locator){
        if(isElementSelected(driver, locator)){
            clickToElement(driver,locator);
        }
    }

    // USER ACTIONS

    public void doubleClick(WebDriver driver, String locator){
        new Actions(driver).doubleClick(getWebElement(driver, locator)).perform();
    }

    public void rightClick(WebDriver driver, String locator){
        new Actions(driver).contextClick(getWebElement(driver, locator)).perform();
    }

    public void moveToElement(WebDriver driver, String locator){
        new  Actions(driver).moveToElement(getWebElement(driver, locator)).perform();
    }

    public void dragAndDrop(WebDriver driver, String fromLocator, String toLocator){
        new Actions(driver).dragAndDrop(getWebElement(driver, fromLocator), getWebElement(driver, toLocator)).perform();
    }

    //thao tác nhấn phím trên một Element bất kỳ
    public void sendKeyBroadToElement(WebDriver driver, String locator, Keys keys){
        new Actions(driver).sendKeys(getWebElement(driver, locator),keys).perform();
    }

    // ======================================== JAVASCRIPT EXECUTOR ========================================

    // Thực thi JavaScript trên trình duyệt
    public Object executeForBrowser(WebDriver driver, String javaScript) {
        return ((JavascriptExecutor) driver).executeScript(javaScript);
    }

    // Lấy domain
    public String getDomainName(WebDriver driver){
        return (String) ((JavascriptExecutor) driver).executeScript("return document.domain;");
    }

    // Scroll xuống cuối trang
    public void scrollToBottomPage(WebDriver driver) {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,document.body.scrollHeight)");
    }

    // Highlight element bằng cách thay đổi CSS border
    public void hightlightElement(WebDriver driver, String locator) {
        WebElement element = getWebElement(driver, locator);
        String originalStyle = getElementDOMAttribute(driver, locator, "style");
        ((JavascriptExecutor) driver).executeScript("arguments[0].setAttribute('style', arguments[1])", element, "border: 2px solid red; border-style: dashed;");
        sleepInSecond(2);
        ((JavascriptExecutor) driver).executeScript("arguments[0].setAttribute('style', arguments[1])", element, originalStyle);
    }

    // Click vào element
    public void clickToElementByJS(WebDriver driver, String locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", getWebElement(driver, locator));
        sleepInSecond(3);
    }

    // Lấy text của element
    public String getElementTextByJS(WebDriver driver, String locator) {
        return (String) ((JavascriptExecutor) driver).executeScript("return arguments[0].textContent;", getWebElement(driver, locator));
    }

    // Scroll để element nằm ở phía trên màn hình
    public void scrollToElementOnTop(WebDriver driver, String locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", getWebElement(driver, locator));
    }

    // Scroll để element nằm ở phía dưới màn hình
    public void scrollToElementOnDown(WebDriver driver, String locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(false);", getWebElement(driver, locator));
    }

    // Lấy giá trị của một attribute trong DOM
    public String getAttributeInDOM(WebDriver driver, String locator, String attributeName) {
        return (String) ((JavascriptExecutor) driver).executeScript("return arguments[0].getAttribute('" + attributeName + "');", getWebElement(driver, locator));
    }

    // Lấy HTML5 validation message của element
    public String getElementValidationMessage(WebDriver driver, String locator) {
        return (String) ((JavascriptExecutor) driver).executeScript("return arguments[0].validationMessage;", getWebElement(driver, locator));
    }

    // Kiểm tra image đã load thành công hay chưa
    public boolean isImageLoaded(WebDriver driver, String locator) {
        return (boolean) ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].complete && typeof arguments[0].naturalWidth != 'undefined' && arguments[0].naturalWidth > 0",
                getWebElement(driver, locator));
    }

    // ======================================== WAIT ========================================

    public WebElement waitElementVisible(WebDriver driver, String locator){
        return new WebDriverWait(driver, Duration.ofSeconds(LONG_TIMEOUT))
                .until(ExpectedConditions.visibilityOfElementLocated(getByXpath(locator)));
    }

    public List<WebElement> waitListElementVisible(WebDriver driver, String locator){
        return new WebDriverWait(driver, Duration.ofSeconds(LONG_TIMEOUT))
                .until(ExpectedConditions.visibilityOfAllElementsLocatedBy(getByXpath(locator)));
    }

    public boolean waitElementSelected(WebDriver driver, String locator){
        return new WebDriverWait(driver, Duration.ofSeconds(LONG_TIMEOUT))
                .until(ExpectedConditions.elementToBeSelected(getByXpath(locator)));
    }

    public WebElement waitElementClickable(WebDriver driver, String locator){
        return new WebDriverWait(driver, Duration.ofSeconds(LONG_TIMEOUT))
                .until(ExpectedConditions.elementToBeClickable(getByXpath(locator)));
    }

    public boolean waitElementInvisible(WebDriver driver, String locator){
        return new WebDriverWait(driver, Duration.ofSeconds(LONG_TIMEOUT))
                .until(ExpectedConditions.invisibilityOfElementLocated(getByXpath(locator)));
    }

    public boolean waitListElementInvisible(WebDriver driver, String locator){
        return new WebDriverWait(driver, Duration.ofSeconds(LONG_TIMEOUT))
                .until(ExpectedConditions.invisibilityOfAllElements(getListElement(driver, locator)));
    }

    public WebElement waitElementPresence(WebDriver driver, String locator){
        return new WebDriverWait(driver, Duration.ofSeconds(LONG_TIMEOUT))
                .until(ExpectedConditions.presenceOfElementLocated(getByXpath(locator)));
    }

    public List<WebElement> waitListElementPresence(WebDriver driver, String locator){
        return new WebDriverWait(driver, Duration.ofSeconds(LONG_TIMEOUT))
                .until(ExpectedConditions.presenceOfAllElementsLocatedBy(getByXpath(locator)));
    }
}
