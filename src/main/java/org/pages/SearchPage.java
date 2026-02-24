package org.pages;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class SearchPage extends ParentPage {


    @FindBy(xpath = ".//input[@type=\"search\" and @placeholder=\"Що ви шукаєте?\"]")
    private WebElement inputSearch;

    @FindBy(xpath = ".//label[@class=\"search\"]//i")
    private WebElement buttonSearch;

    @FindBy(xpath = ".//ul[@class=\"stores-list-tile\"]")
    private List<WebElement> listOfProductNames;

    public SearchPage(WebDriver webDriver) {
        super(webDriver);
    }

    @Override
    protected String getRelativeUrl() {
        return "/search";
    }

    public SearchPage enterSearchQuery(String query) {
        clearAndEnterTextIntoElement(inputSearch, query);
        return this;
    }

    public SearchPage clickOnSearchButton() {
        clickOnElement(buttonSearch);
        return this;
    }

    public SearchPage checkAllTitlesContainText(String expectedText) {
        Assert.assertFalse("Список товарів порожній!", listOfProductNames.isEmpty());
        for (WebElement nameElement : listOfProductNames) {
            String actualTitle = nameElement.getText().toLowerCase();
            logger.info("Checking title: " + actualTitle);
            Assert.assertTrue("Title " + actualTitle + " does not contain " + expectedText,
                    actualTitle.contains(expectedText.toLowerCase()));
        }
        return this;
    }

    public SearchPage clickOnAddToCartSpecificBook(String bookName) {
        String xpath = String.format(".//a[contains(text(), '%s')]/ancestor::li//span[contains(@class, 'buy')]", bookName);

        try {
            WebElement buttonAddToCart = webDriver.findElement(org.openqa.selenium.By.xpath(xpath));
            clickOnElement(buttonAddToCart);
            logger.info("Clicked on Add To Cart for book: " + bookName);
        } catch (org.openqa.selenium.NoSuchElementException e) {
            logger.error("Could not find button for book: " + bookName);
            org.junit.Assert.fail("Button not found for book: " + bookName);
        }
        return this;
    }
}