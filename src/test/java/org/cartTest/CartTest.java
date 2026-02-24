package org.cartTest;

import org.baseTest.BaseTest;
import org.data.TestData;
import org.junit.Test;

public class CartTest extends BaseTest {

    @Test
    public void TC004_addProductToCartSpecificBook() {
        pageProvider.getLoginPage().openLoginPage();

        pageProvider.getSearchPage()
                .enterSearchQuery(TestData.SEARCH_QUERY)
                .clickOnSearchButton()
                .clickOnAddToCartSpecificBook(TestData.SPECIFIC_BOOK_NAME);

        pageProvider.getHomePage()
                .checkCartCounter("1");
    }

    @Test
    public void TC005_removeProductFromCart() {
        pageProvider.getLoginPage().openLoginPage();

        pageProvider.getSearchPage()
                .enterSearchQuery(TestData.SEARCH_QUERY)
                .clickOnSearchButton()
                .clickOnAddToCartSpecificBook(TestData.SPECIFIC_BOOK_NAME);

        pageProvider.getHomePage()
                .checkCartCounter("1")
                .clickOnRemoveItemButton()
                .confirmDeletion()
                .checkIsCartEmpty();
    }
}