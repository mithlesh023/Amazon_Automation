package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.SearchPage;

public class AmazonTest extends BaseTest {

    @Test
    public void searchTest(){

        SearchPage search = new SearchPage(driver);
        search.searchProduct("iPhone");

        Assert.assertTrue(driver.getTitle().contains("iPhone"));
    }
    @Test
    public void LaptopsearchTest(){
        SearchPage search = new SearchPage(driver);
        search.searchProduct("Laptop");

        Assert.assertTrue(driver.getTitle().contains("Laptop"));
    }
}
