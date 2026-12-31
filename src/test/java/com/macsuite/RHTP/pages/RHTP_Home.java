package com.macsuite.RHTP.pages;

import java.util.List;

import com.macsuite.common.pages.BasePage;
import com.macsuite.core.PlaywrightManager;
import com.microsoft.playwright.ElementHandle;
import com.microsoft.playwright.Page;

public class RHTP_Home extends BasePage {

    public static final String RequestAccessButton = "xpath=//a[text()='Request access']";
    public static final String submitButton = "xpath=//button[text()='Submit access request']";
    public static final String CommunityTileActions = "xpath=//*[@class='tile-action']";
    public static final String MyCommunities = "xpath=//button[@data-value='My communities']";
    public static final String AllActiveCommunities = "xpath=//*[@title='All active communities']";
    public static final String updateTextArea = "xpath=//div[contains(@class, 'ql-editor')]";
    public static final String updateSharedMessage = "xpath=//*[text()='Your update was shared.']";
    public static final String commentTextArea = "xpath=//*[@placeholder='Write a comment...']";
    public static final String commentTextArea2 = "xpath=//*[@data-placeholder='Write a comment...']";
    public static final String Comment_Button = "xpath=//button[text()='Comment']";
    // public static final String submitButton = "xpath=";
    // public static final String submitButton = "xpath=";
    // public static final String submitButton = "xpath=";
    // public static final String submitButton = "xpath=";
    // public static final String submitButton = "xpath=";
    // public static final String submitButton = "xpath=";
    // public static final String submitButton = "xpath=";
    // public static final String submitButton = "xpath=";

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

    public void navigateTo_CA_Home() {
        waitFor(5);
        screenshot("RHTP Connected Home Screen");
        page = page.waitForPopup(() -> clickOn(getTabMenu_Xpath("Access RHTP Connect")));
        page.locator(MyCommunities).first().waitFor();
        PlaywrightManager.setActivePage(page);
        // page.bringToFront();
        screenshotPage(page, "RHTP Connected Home Screen - New Page");

    }

    public void navigateTo_MyCommunities(String Tab) {
        waitFor(5);
        clickOn(MyCommunities);
        clickOn(AllActiveCommunities);
        waitFor(5);
        screenshotPage(page, "All Active Communities Screen under " + Tab);

        List<ElementHandle> tileActions = page.querySelectorAll(CommunityTileActions);
        // select random one and click it
        if (!tileActions.isEmpty()) {
            int randomIndex = (int) (Math.random() * tileActions.size());
            tileActions.get(randomIndex).click();
        }
        waitFor(5);
        screenshotPage(page, "Selected Community Tile Action under " + Tab);

    }

    public void navigateTo_CommunitiesTab() {
        clickOn(getTabMenu_Xpath("Communities"));
        waitFor(5);
        screenshotPage(page, "Communities Tab Screen");
    }

    public void navigateTo_ResourceLibraryTab() {
        clickOn(getTabMenu_Xpath("Resource Library"));
        waitFor(5);
        screenshotPage(page, "Resource Library Tab Screen");
    }

    public void updateChatter(String Tab) {
        clickButton("Share an update...");
        waitFor(1);
        type(updateTextArea, "what is an update. under " + Tab);
        clickButton("Share");
        waitFor(1);
        readAndVerifyText(updateSharedMessage, "Your update was shared.");
        screenshotPage(page, "Update Shared under " + Tab);
        
    }

    public void verifyCMSInternalAndCommunityResourceSections() {
        readAndVerifyText(getText_Xpath("CMS Internal"), "CMS Internal");
        readAndVerifyText(getText_Xpath("Community Resource"), "Community Resource");
        screenshot("CMS Internal and Community Resource Sections");
    }

    public void verifyUpdateSharedMessage(String linkName) {
        clickLink(linkName);
        waitFor(5);
        screenshotPage(page, "Home Screen After Navigating Back under " + linkName);
        readAndVerifyText(getText_Xpath("What is an update. under " + linkName), "This is an update. under " + linkName);
    }

     public void verifyUpdateSharedMessage() {
        clickLink("Home");
        waitFor(5);
        screenshotPage(page, "Home Screen After Navigating from communities");
        readAndVerifyText(getText_Xpath("What is an update. under " + "Communities"), "This is an update. under " + "Communities");
    }

    public void addCommentInChatter(String Tab) {
        clickOn(commentTextArea);
        waitFor(1);
        type(commentTextArea2, "This is an update. under " + Tab);
        waitFor(1);
        clickOn(Comment_Button);
    }

    public void verifyCommentSharedMessage(String linkName) {
        waitFor(2);
        screenshotPage(page, "Comment Shared under " + linkName);
        readAndVerifyText(getText_Xpath("This is an update. under " + linkName), "This is an update. under " + linkName);
    }

}
