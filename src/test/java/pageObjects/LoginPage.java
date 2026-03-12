package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.Test;

public class LoginPage extends BasePage{

    public LoginPage(WebDriver driver){

        super(driver);
    }
    @FindBy(xpath = "//input[@id='input-email']")
    WebElement txtEmailAdd;

    @FindBy(xpath = "//input[@id='input-password']")
    WebElement txtPassword;
    @FindBy(xpath = "//input[@value='Login']")
    WebElement loginBtn;

    public void enterEmailadd(String uName){
        txtEmailAdd.sendKeys(uName);
    }
    public void enterPassword(String pass){
        txtPassword.sendKeys(pass);
    }
    public void clickLoginBtn(){
        loginBtn.click();
    }
}
