package testCases;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass {

    @Test(dataProvider = "LoginData",dataProviderClass = DataProviders.class,groups = "datadriven")
    public void verifyLoginDDT(String email,String pass,String exp) {

        logger.info("***Starting TC003***");
        try {
            HomePage hp = new HomePage(driver);
            hp.clickMyAcc();
            hp.clickLogin();

            //login
            LoginPage lp = new LoginPage(driver);
            lp.enterEmailadd(email);
            lp.enterPassword(pass);
            lp.clickLoginBtn();

            //myaccount
            MyAccountPage map = new MyAccountPage(driver);
            boolean targetpage = map.isMyAccountPageExists();

            if (exp.equalsIgnoreCase("valid")) {
                if (targetpage == true) {
                    map.clickLogout();
                    Assert.assertTrue(true);
                } else {
                    Assert.assertTrue(false);
                }
            }
            if (exp.equalsIgnoreCase("Invalid")) {
                if (targetpage == true) {
                    map.clickLogout();
                    Assert.assertTrue(false);
                } else {
                    Assert.assertTrue(true);
                }
            }
        } catch (Exception e) {
            Assert.fail();
        }
        logger.info("***Finished TC003***");
    }
}
