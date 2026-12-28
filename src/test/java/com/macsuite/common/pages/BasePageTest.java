package com.macsuite.common.pages;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class BasePageTest {
    @DataProvider
    public Object[][] inputSelectors() {
        return new Object[][] {
                { "input" },
                { "xpath=(//input)[last()]" },
                { "(//input)[last()]" }
        };
    }

    @Test(dataProvider = "inputSelectors")
    public void highlightsResolvedInputAndRestoresOriginalStyle(String selector) {
        try (Playwright playwright = Playwright.create();
                Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true))) {
            Page page = browser.newPage();
            page.setContent("""
                    <input style="outline: 1px solid blue; transition: color 1s;"
                      oninput="this.dataset.interactionOutline = this.style.outline">
                    """);
            Object originalStyle = page.locator("input").evaluate(
                    "el => ({ outline: el.style.outline, transition: el.style.transition })");

            new BasePage(page) { }.type(selector, "Funding Memo Requested Test");

            Assert.assertEquals(page.locator("input").inputValue(), "Funding Memo Requested Test");
            Assert.assertEquals(page.locator("input").getAttribute("data-interaction-outline"), "red solid 3px");
            Assert.assertEquals(page.locator("input").evaluate(
                    "el => ({ outline: el.style.outline, transition: el.style.transition })"), originalStyle);
        }
    }

    @Test
    public void clicksCheckboxLabelWithHighlightAndRestoresStyle() {
        try (Playwright playwright = Playwright.create();
                Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true))) {
            Page page = browser.newPage();
            page.setContent("""
                    <style>
                      input { position: absolute; width: 24px; height: 24px; margin: 0; }
                      label { position: relative; display: inline-block; background: white; height: 24px; }
                      label span { display: inline-block; width: 24px; height: 24px; }
                    </style>
                    <div>
                      <input type="checkbox" id="confirmation" name="Confirm_Clear_Dates__c">
                      <label for="confirmation"><span
                        onclick="this.dataset.interactionOutline = this.style.outline"></span>Confirm Clear Dates</label>
                    </div>
                    """);
            String selector = "xpath=(//input[@name='Confirm_Clear_Dates__c']/../label/span[1])[last()]";

            new BasePage(page) { }.clickOn(selector);

            Assert.assertTrue(page.locator("input").isChecked());
            Assert.assertEquals(page.locator("label span").getAttribute("data-interaction-outline"), "red solid 3px");
            Assert.assertEquals(page.locator("label span").evaluate("el => el.style.outline"), "");
        }
    }
}
