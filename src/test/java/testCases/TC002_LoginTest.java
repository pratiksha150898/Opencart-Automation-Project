package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {

    @Test(groups = {"sanity","master"})
    public void verify_login(){

        logger.info("***Starting TestCase 002***");
        try {

            //Homepage
            HomePage hp = new HomePage(driver);
            hp.clickMyAcc();
            hp.clickLogin();

            //login
            LoginPage lp = new LoginPage(driver);
            lp.enterEmailadd(properties.getProperty("username"));
            lp.enterPassword(properties.getProperty("password"));
            lp.clickLoginBtn();

            //myaccount
            MyAccountPage map = new MyAccountPage(driver);
            boolean targetpage = map.isMyAccountPageExists();

            Assert.assertTrue(targetpage);
        } catch (Exception e) {
            Assert.fail();
        }
        logger.info("***Finished TestCase 002***");
    }
}
