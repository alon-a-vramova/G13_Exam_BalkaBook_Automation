package org.pages;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends ParentPage {

    @FindBy(xpath = ".//div[@class=\"client sign-in\"]")
    private WebElement buttonLoginInHeader;

    @FindBy(xpath = ".//a[@href=\"https://balka-book.com/?base=client&action=logout&lang=ua\"]")
    private WebElement buttonSignOut;

    @FindBy(xpath = ".//h1[@class=\"main-title\"]")
    private WebElement linkTitle;

    @FindBy(xpath = "//div[@id=\"basket-layer\"]//div[@class=\"total-amount\"]/div[1]")
    private WebElement cartHeaderTotal;

    @FindBy(xpath = "//div[@class=\"active\"]/a/following-sibling::i")
    private WebElement buttonRemoveItem;

    @FindBy(xpath = "//span[contains(@class, 'confirm-layer')]//button[text()='Так']")
    private WebElement buttonConfirmDelete;

    @FindBy(xpath = "//div[@class='empty']/span")
    private WebElement messageEmptyCart;

    public HomePage(WebDriver webDriver) {
        super(webDriver);
    }

    @Override
    protected String getRelativeUrl() {
        return "/";
    }

    public HomePage clickOnLoginButtonInHeader() {
        clickOnElement(buttonLoginInHeader);
        return this;
    }

    public boolean isButtonSignOutVisible() {
        return isElementDisplayed(buttonSignOut);
    }

    public HomePage checkIsButtonSignOutVisible() {
        Assert.assertTrue("Button SignOut is not visible", isButtonSignOutVisible());
        return this;
    }

    public HomePage checkIsTitleVisible() {
        Assert.assertTrue("Link 'Title' is not visible", isElementDisplayed(linkTitle));
        return this;
    }

    public HomePage checkCartCounter(String expectedCount) {
        logger.info("Checking cart counter. Expected to contain: " + expectedCount);

        try {
            webDriverWait10.until(ExpectedConditions.visibilityOf(cartHeaderTotal));
            String actualText = cartHeaderTotal.getText().trim();
            logger.info("Actual cart text is: " + actualText);

            Assert.assertTrue("Cart count mismatch! Expected value '" + expectedCount + "' not found in '" + actualText + "'",
                    actualText.contains(expectedCount));

        } catch (Exception e) {
            logger.error("Cart panel header was not found or timed out");
            Assert.fail("Cart panel error: " + e.getMessage());
        }
        return this;
    }

    public HomePage clickOnButtonSignOut() {
        clickOnElement(buttonSignOut);
        logger.info("Sign Out button was clicked");
        return this;
    }

    public HomePage checkIsButtonLoginVisible() {
        Assert.assertTrue("Login button is not visible after sign out", isElementDisplayed(buttonLoginInHeader));
        logger.info("Login button is visible - User is signed out");
        return this;
    }

    public HomePage clickOnRemoveItemButton() {
        clickOnElement(buttonRemoveItem);
        logger.info("Remove icon (x) was clicked");
        return this;
    }

    public HomePage confirmDeletion() {
        webDriverWait10.until(ExpectedConditions.elementToBeClickable(buttonConfirmDelete));
        clickOnElement(buttonConfirmDelete);
        logger.info("Confirmation 'Так' button was clicked");
        return this;
    }

    public HomePage checkIsCartEmpty() {
        webDriverWait10.until(ExpectedConditions.visibilityOf(messageEmptyCart));
        Assert.assertTrue("Cart is not empty after deletion!", messageEmptyCart.isDisplayed());
        logger.info("Cart is empty - Deletion successful");
        return this;
    }
}