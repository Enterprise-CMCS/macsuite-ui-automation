package com.macsuite.RHTP.pages;

import com.macsuite.common.pages.BasePage;
import com.microsoft.playwright.Page;

public class RHTP_Home extends BasePage {

    public static final String RequestAccessButton = "xpath=//a[text()='Request access']";
    public static final String submitButton = "xpath=//button[text()='Submit access request']";

    public RHTP_Home(Page page) {
        super(page);
    }

    public void verifyHomePage_Tab() {
        waitFor(5);
        readAndVerifyText(getTabMenu_Xpath("Home"), "Home");
        readAndVerifyText(getTabMenu_Xpath("Communities"), "Communities");
        readAndVerifyText(getTabMenu_Xpath("Resource Library"), "Resource Library");
        readAndVerifyText(getTabMenu_Xpath("Calendar"), "Calendar");
        readAndVerifyText(getTabMenu_Xpath("People Directory"), "People Directory");
        readAndVerifyText(getTabMenu_Xpath("Help Center"), "Help Center");
        readAndVerifyText(getButtonText_Xpath("More"), "More");
        
        screenshot("Home Screen Tab ");
    }

}
