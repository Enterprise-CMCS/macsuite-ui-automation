package com.macsuite.RHTP.pages;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class RHTPCalendarTest {
    @Test
    public void validatesSplitCategoryTextAndRejectsIncorrectDescription() {
        try (Playwright playwright = Playwright.create();
                Browser browser = playwright.chromium().launch(
                        new BrowserType.LaunchOptions().setHeadless(true))) {
            Page page = browser.newPage();
            page.setContent("""
                    <h3>About the Calendar Categories</h3>
                    <p>&#9632;&nbsp; <strong>Annual Summit</strong>:
                      Events and activities related to the Annual Rural Health Transformation Summit.</p>
                    <p>&#9632;&nbsp; <strong>Learning Collaboratives</strong>:
                      Interactive Communities of Practice peer groups for sharing knowledge, challenges,
                      ideas, and promising practices.</p>
                    <p>&#9632;&nbsp; <strong>Learning Series (ORHT-hosted)</strong>:
                      Webinars hosted by the CMS Office of Rural Health Transformation.</p>
                    <p>&#9632;&nbsp; <strong>RHTP Key Dates and Deadlines</strong>:
                      Important dates to remember including operational and programmatic deadlines.</p>
                    """);
            RHTP_Calendar calendar = new RHTP_Calendar(page);

            calendar.validateEventRepresentationDescription();

            page.locator("p").last().evaluate("el => el.textContent = 'RHTP Key Dates and Deadlines: Wrong description.'");
            AssertionError error = Assert.expectThrows(AssertionError.class,
                    calendar::validateEventRepresentationDescription);
            Assert.assertTrue(error.getMessage().contains("Important dates to remember"));
        }
    }


}// End of the calendar test cl
