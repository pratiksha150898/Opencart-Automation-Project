package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPage extends BasePage{

    WebDriver driver;

    // Constructor
    public SearchPage(WebDriver driver) {
        super(driver);
    }

    // Search Text Box
    @FindBy(name = "search")
    WebElement txtSearch;

    // Search Button
    @FindBy(xpath = "//button[contains(@class,'btn-default')]")
    WebElement btnSearch;

    // Search Result Product
    @FindBy(linkText = "iPhone")
    WebElement productResult;

    // No Product Message
    @FindBy(xpath = "//p[contains(text(),'There is no product')]")
    WebElement noProductMsg;

    // Enter product name
    public void enterProductName(String productName) {
        txtSearch.clear();
        txtSearch.sendKeys(productName);
    }

    // Click search button
    public void clickSearch() {
        btnSearch.click();
    }

    // Check product displayed
    public boolean isProductDisplayed() {
        return productResult.isDisplayed();
    }

    // Check no product message
    public boolean isNoProductMessageDisplayed() {
        return noProductMsg.isDisplayed();
    }
}
