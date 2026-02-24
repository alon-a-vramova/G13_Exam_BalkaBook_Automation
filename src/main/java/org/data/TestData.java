package org.data;

import org.utils.Utils_Custom;

public class TestData {

    public final static String REGISTRATION_NAME = "AutoName";
    public final static String REGISTRATION_SURNAME = "AutoLastName";
    public final static String REGISTRATION_PHONE = "380991234567";
    public final static String REGISTRATION_PASSWORD = "TestPass123";

    public static String getNewRegistrationEmail() {
        return "testuser_" + Utils_Custom.getDateAndTimeFormattedOnlyNumbers() + "@gmail.com";
    }

    public final static String SEARCH_QUERY = "Java";

    public final static String SPECIFIC_BOOK_NAME = "Head First. Java. Легкий для сприйняття довідник.";
}
