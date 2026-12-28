package com.macsuite.MFP_POH.pages;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Funding_Opportunity_PageTest {
    @DataProvider
    public Object[][] confirmationStates() {
        return new Object[][] { { false }, { true } };
    }

    @Test(dataProvider = "confirmationStates")
    public void requiresWarningBeforeConfirmingDateClearance(boolean initiallyChecked) {
        try (Playwright playwright = Playwright.create();
                Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true))) {
            Page page = browser.newPage();
            page.setContent(checklistForm(initiallyChecked));

            fundingPage(page).updateDateFields_VErify_Clearence_Checklist_Warning_Alert("No");

            Assert.assertEquals(page.evaluate("window.saveStates"), java.util.List.of(false, true));
            Assert.assertEquals(page.evaluate("window.warningDisplayed"), true);
            Assert.assertEquals(page.evaluate("window.checkboxClickedInView"), true);
            Assert.assertEquals(page.locator("#noa-date").textContent(), "");
        }
    }

    @Test
    public void opensChecklistWhenReadOnlyPageHasAnotherVisibleInput() {
        try (Playwright playwright = Playwright.create();
                Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true))) {
            Page page = browser.newPage();
            page.setContent("""
                    <h2>Status Checklist</h2>
                    <span>Funding Memo Requested</span>
                    <input aria-label="Unrelated search">
                    """ + checklistForm(false));

            fundingPage(page).editChecklist();

            Assert.assertEquals(page.evaluate("window.editCount"), 1);
            Assert.assertTrue(page.locator("#confirmation").isVisible());
        }
    }

    @Test
    public void doesNotReopenAnAlreadyEditableChecklist() {
        try (Playwright playwright = Playwright.create();
                Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true))) {
            Page page = browser.newPage();
            page.setContent(checklistForm(false));
            Funding_Opportunity_Page fundingPage = fundingPage(page);

            fundingPage.editChecklist();
            fundingPage.editChecklist();

            Assert.assertEquals(page.evaluate("window.editCount"), 1);
        }
    }

    @Test
    public void resolvesFundingNumberAgainWhenNavigationIsRetried() {
        try (Playwright playwright = Playwright.create();
                Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true))) {
            Page page = browser.newPage();
            page.setDefaultTimeout(1000);
            page.setContent("""
                    <span>Checklists</span>
                    <input placeholder="Search this list...">
                    <table><tr>
                      <th data-label="Budget Review Name"><a>Checklist</a></th>
                      <th data-label="Funding Number"><a>TN-FO-26-0252</a></th>
                    </tr></table>
                    <a>Related Records</a>
                    <span>Funding Opportunities</span>
                    <span>Recently Viewed</span>
                    <span>All</span>
                    """);
            Funding_Opportunity_Page fundingPage = fundingPage(page);

            fundingPage.navigateToFundingOpportunityPage();
            fundingPage.navigateToFundingOpportunityPage();

            Assert.assertEquals(page.locator("input").first().inputValue(), "TN-FO-26-0252");
        }
    }

    private Funding_Opportunity_Page fundingPage(Page page) {
        return new Funding_Opportunity_Page(page) {
            @Override
            public void waitFor(int seconds) { }

            @Override
            public void scrollToBottom() { }

            @Override
            protected void screenshot(String label) { }
        };
    }

    private String checklistForm(boolean checked) {
        return """
                <button title="Edit, Funding Memo Requested" onclick="
                  window.editCount++; this.hidden = true; document.querySelector('#form').hidden = false;">Edit</button>
                <div id="form" hidden>
                  <h2>Status Checklist</h2>
                  <div><span>Funding Memo Requested</span><input></div>
                  <div><span>Funding Certification Issued</span><input><input></div>
                  <div style="height: 120px; overflow-y: auto">
                    <div style="height: 300px"></div>
                    <div data-name="Confirm_Clear_Dates__c">
                    <span id="confirmation-caption">Confirm Clear Dates</span>
                    <div>
                      <input id="confirmation" type="checkbox" name="Confirm_Clear_Dates__c"
                        aria-labelledby="confirmation-caption" onchange="
                          window.checkboxClickedInView = this.parentElement.parentElement.parentElement.scrollTop > 0" %s>
                      <label for="confirmation"><span style="display:inline-block;width:24px;height:24px"></span></label>
                    </div>
                    </div>
                  </div>
                  <p id="warning" hidden>Changing this date will clear dates from all subsequent checklist items. If you want to continue click checkbox to Confirm Clear Dates.</p>
                  <button onclick="saveChecklist()">Save</button>
                </div>
                <div><div><label>NOA Issued</label></div></div>
                <div><label>Date</label><lightning-formatted-text id="noa-date">Jan 5, 2027</lightning-formatted-text></div>
                <div class="slds-theme_success" hidden>Record updated successfully</div>
                <script>
                  window.editCount = 0;
                  window.saveStates = [];
                  window.warningDisplayed = false;
                  window.checkboxClickedInView = false;
                  function saveChecklist() {
                    const checked = document.querySelector('#confirmation').checked;
                    window.saveStates.push(checked);
                    if (!checked) {
                      setTimeout(() => {
                        document.querySelector('#warning').hidden = false;
                        window.warningDisplayed = true;
                      }, 100);
                      return;
                    }
                    document.querySelector('#noa-date').textContent = '';
                    document.querySelector('#form').hidden = true;
                    document.querySelector('.slds-theme_success').hidden = false;
                  }
                </script>
                """.formatted(checked ? "checked" : "");
    }
}
