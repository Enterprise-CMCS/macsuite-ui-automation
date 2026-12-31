package com.macsuite.RHTP.pages;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class RHTPResourceLibraryTest {
    @Test
    public void uploadsThroughChooserAndConfirmsCompletionOnConnectedPage() {
        try (Playwright playwright = Playwright.create();
                Browser browser = playwright.chromium().launch(
                        new BrowserType.LaunchOptions().setHeadless(true))) {
            Page page = browser.newPage();
            page.setContent("""
                    <a role="button" title="Upload Files" onclick="document.querySelector('input').click()">
                      <div title="Upload Files">Upload Files</div>
                    </a>
                    <input type="file" hidden onchange="document.querySelector('[role=dialog]').hidden=false">
                    <div role="dialog" aria-label="Upload Files" hidden>
                      <p>Upload of Approval Letter.pdf complete</p>
                      <button onclick="this.parentElement.hidden=true;
                        document.querySelector('[role=grid]').innerHTML='<span>Approval Letter</span>'">
                        Done
                      </button>
                    </div>
                    <div role="grid"></div>
                    """);

            new RHTP_Resource_Library(page).uploadResource_Library_File();

            Assert.assertEquals(page.locator("input").evaluate("el => el.files[0].name"), "Approval Letter.pdf");
            Assert.assertFalse(page.getByRole(com.microsoft.playwright.options.AriaRole.DIALOG).isVisible());
            Assert.assertEquals(page.locator("[role=grid]").innerText(), "Approval Letter");
            Assert.assertEquals(browser.contexts().get(0).pages().size(), 1);
        }
    }

    @Test
    public void deletesUsingXPathSelectorsInsteadOfButtonNames() {
        try (Playwright playwright = Playwright.create();
                Browser browser = playwright.chromium().launch(
                        new BrowserType.LaunchOptions().setHeadless(true))) {
            Page page = browser.newPage();
            page.setContent("""
                    <table><tbody><tr>
                      <td>Approval Letter</td><td>Owner</td><td>Date</td>
                      <td><a onclick="document.querySelector('a[title=Delete]').hidden=false">Actions</a></td>
                    </tr></tbody></table>
                    <a title="Delete" hidden
                      onclick="document.querySelector('button[title=Delete]').hidden=false">Delete</a>
                    <button title="Delete" hidden onclick="document.querySelector('tbody tr').remove();
                      document.querySelector('[role=alert]').hidden=false">Delete</button>
                    <div role="alert" hidden>Content Document deleted.</div>
                    """);

            new RHTP_Resource_Library(page).delete_Uploaded_File();

            Assert.assertEquals(page.locator("tbody tr").count(), 0);
            Assert.assertTrue(page.locator("[role=alert]").isVisible());
        }
    }
}
