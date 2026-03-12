package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseClass;

public class TC001_RegistrationTest extends BaseClass {

    @Test(groups = {"regression","master"})
    public void verify_registration(){

        logger.info("Starting TC001_RegistrationTest");

        try {

            HomePage hp = new HomePage(driver);
            hp.clickMyAcc();
            logger.info("Clicked on myAccount..");
            hp.clickRegister();
            logger.info("Clicked on register..");

            RegistrationPage regpage = new RegistrationPage(driver);
            logger.info("Providing customer details..");
            regpage.enterFirstName(randomString().toUpperCase());
            regpage.enterLastName(randomString().toUpperCase());
            regpage.enterEmail(randomString()+"@gmail.com");
            regpage.enterTelephone(randomNumber());

            String password=randomAlphaNo();
            regpage.enterPass(password);
            regpage.enterConfirmPass(password);

            regpage.clickOp();

            regpage.clickPolicy();
            regpage.clickContinue();

            logger.info("Validating expected msg..");
            String conMsg = regpage.getConfirmationMsg();
            Assert.assertEquals(conMsg, "Your Account Has Been Created!");
        } catch (Exception e) {
            logger.error("Test Failed..");
            logger.debug("debug logs...");
            Assert.fail();
        }
    }

}
