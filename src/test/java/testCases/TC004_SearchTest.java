package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.SearchPage;
import testBase.BaseClass;

public class TC004_SearchTest extends BaseClass {

        @Test
        public void verifyProductSearch() {

            SearchPage sp = new SearchPage(driver);

            sp.enterProductName("iPhone");
            sp.clickSearch();

            Assert.assertTrue(sp.isProductDisplayed(),
                    "Product is not displayed after search");
        }
}
