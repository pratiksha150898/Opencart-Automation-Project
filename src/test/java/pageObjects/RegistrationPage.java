package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.security.cert.X509Certificate;

public class RegistrationPage extends BasePage{

    public RegistrationPage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "//input[@id='input-firstname']")
    WebElement firstName;
    @FindBy(xpath = "//input[@id='input-lastname']")
    WebElement lastName;
    @FindBy(xpath = "//input[@id='input-email']")
    WebElement email;
    @FindBy(xpath = "//input[@id='input-telephone']")
    WebElement telephone;
    @FindBy(xpath = "//input[@id='input-password']")
    WebElement pass;
    @FindBy(xpath = "//input[@id='input-confirm']")
    WebElement confirmPass;
    @FindBy(xpath = "//input[@value='0']")
    WebElement subscribeOp;
    @FindBy(xpath = "//input[@name='agree']")
    WebElement policychkbox;
    @FindBy(xpath = "//input[@value='Continue']")
    WebElement continueBtn;
    @FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
    WebElement successMsg;

    public void enterFirstName(String fname){
        firstName.sendKeys(fname);
    }
    public void enterLastName(String lname){
        lastName.sendKeys(lname);
    }
    public void enterEmail(String mailId){
        email.sendKeys(mailId);
    }
    public void enterTelephone(String phoneNo){
        telephone.sendKeys(phoneNo);
    }
    public void enterPass(String pwd){
        pass.sendKeys(pwd);
    }
    public void enterConfirmPass(String confirmPwd){
        confirmPass.sendKeys(confirmPwd);
    }
    public void clickOp(){
        subscribeOp.click();
    }
    public void clickPolicy(){
        policychkbox.click();
    }
    public void clickContinue(){
        continueBtn.click();
    }
    public String getConfirmationMsg(){
        try{
            return (successMsg.getText());
        }catch (Exception e){
            return (e.getMessage());
        }
    }
}
