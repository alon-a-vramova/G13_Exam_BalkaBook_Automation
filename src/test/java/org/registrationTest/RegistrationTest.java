package org.registrationTest;

import org.baseTest.BaseTest;
import org.data.TestData;
import org.junit.Test;

public class RegistrationTest extends BaseTest {

    @Test
    public void TC001_validRegistration() {
        String dynamicEmail = TestData.getNewRegistrationEmail();

        pageProvider.getLoginPage().openLoginPage();
        pageProvider.getHomePage().clickOnLoginButtonInHeader();

        pageProvider.getLoginPage()
                .clickOnRegistrationLink()
                .enterNameIntoRegistrationField(TestData.REGISTRATION_NAME)
                .enterSurNameIntoRegistrationField(TestData.REGISTRATION_SURNAME)
                .enterEmailIntoRegistrationField(dynamicEmail)
                .enterPasswordIntoRegistrationField(TestData.REGISTRATION_PASSWORD)
                .enterPassword2IntoRegistrationField(TestData.REGISTRATION_PASSWORD)
                .enterPhoneIntoRegistrationField(TestData.REGISTRATION_PHONE)
                .clickOnButtonRegister();

        pageProvider.getHomePage()
                .checkIsTitleVisible()
                .checkIsButtonSignOutVisible();
    }

    @Test
    public void TC002_successSignOut() {
        String dynamicEmail = TestData.getNewRegistrationEmail();

        pageProvider.getLoginPage().openLoginPage();
        pageProvider.getHomePage().clickOnLoginButtonInHeader();

        pageProvider.getLoginPage()
                .clickOnRegistrationLink()
                .enterNameIntoRegistrationField(TestData.REGISTRATION_NAME)
                .enterSurNameIntoRegistrationField(TestData.REGISTRATION_SURNAME)
                .enterEmailIntoRegistrationField(dynamicEmail)
                .enterPasswordIntoRegistrationField(TestData.REGISTRATION_PASSWORD)
                .enterPassword2IntoRegistrationField(TestData.REGISTRATION_PASSWORD)
                .enterPhoneIntoRegistrationField(TestData.REGISTRATION_PHONE)
                .clickOnButtonRegister();

        pageProvider.getHomePage()
                .checkIsButtonSignOutVisible()
                .clickOnButtonSignOut()
                .checkIsButtonLoginVisible();
    }
}
