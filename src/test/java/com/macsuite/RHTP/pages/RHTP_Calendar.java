package com.macsuite.RHTP.pages;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.macsuite.common.pages.SfPage;
import com.microsoft.playwright.FileChooser;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;

public class RHTP_Calendar extends SfPage {

    // public static final String submitButton = "xpath=";
    // public static final String submitButton = "xpath=";
    // public static final String submitButton = "xpath=";
    // public static final String submitButton = "xpath=";
    // public static final String submitButton = "xpath=";
    // public static final String submitButton = "xpath=";
    // public static final String submitButton = "xpath=";

    public RHTP_Calendar(Page page) {
        super(page);
    }

    public void navigateToCalendarTab() {

        clickOn(getTabMenu_Xpath("Calendar"));
        waitFor(5);
        screenshotPage(page, "Calendar Tab Screen");
    }

    public void validateEventRepresentationDescription() {
        assertThat(page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions()
                .setName("About the Calendar Categories").setExact(true)))
                .isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(15000));

        String[] descriptions = {
                "Annual Summit: Events and activities related to the Annual Rural Health Transformation Summit.",
                "Learning Collaboratives: Interactive Communities of Practice peer groups for sharing knowledge, challenges, ideas, and promising practices.",
                "Learning Series (ORHT-hosted): Webinars hosted by the CMS Office of Rural Health Transformation.",
                "RHTP Key Dates and Deadlines: Important dates to remember including operational and programmatic deadlines."
        };
        for (String description : descriptions) {
            assertThat(page.getByText(description, new Page.GetByTextOptions().setExact(false))).isVisible();
        }
        logger.info("Verified all Calendar category descriptions.");
        screenshotPage(page, "Calendar Category Descriptions Verified");
    }


    

}// End of the class
