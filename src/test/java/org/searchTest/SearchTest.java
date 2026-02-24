package org.searchTest;

import org.baseTest.BaseTest;
import org.junit.Test;

public class SearchTest extends BaseTest {

    @Test
    public void TC003_searchProductByName() {
        pageProvider.getLoginPage().openLoginPage();

        pageProvider.getSearchPage()
                .enterSearchQuery(org.data.TestData.SEARCH_QUERY)
                .clickOnSearchButton()
                .checkAllTitlesContainText(org.data.TestData.SEARCH_QUERY);
    }
}