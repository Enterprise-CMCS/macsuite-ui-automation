package com.macsuite.common;

import com.macsuite.common.pages.SfPage;
import com.macsuite.common.pages.SfNavigator;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LookupUtilsTest {
    @DataProvider
    public Object[][] contactMatchCounts() {
        return new Object[][] { { 1, true }, { 4, true }, { 4, false } };
    }

    @Test(dataProvider = "contactMatchCounts")
    public void fillsTaskNameUsingSearchableContactLookup(int matchCount, boolean hideInputAfterSelection) {
        try (Playwright playwright = Playwright.create();
                Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true))) {
            Page page = browser.newPage();
            page.setContent("""
                    <div class="forceSearchInputLookupDesktop">
                      <label for="contact">Name</label>
                      <input id="contact" role="combobox" aria-autocomplete="list"
                             placeholder="Search Contacts..." title="Search Contacts">
                      <ul role="listbox">
                        <li role="option" hidden>Shital Deshmukh</li>
                        <li role="option"
                            onclick="document.body.dataset.actionClicked='true'">New Contact</li>
                      </ul>
                    </div>
                    <script>
                      const input = document.querySelector('input');
                      let timer;
                      input.addEventListener('input', () => {
                        clearTimeout(timer);
                        document.querySelectorAll('li[data-match]').forEach(option => option.remove());
                        if (input.value !== 'Shital Deshmukh') return;
                        timer = setTimeout(() => {
                          for (let index = 0; index < %d; index++) {
                            const option = document.createElement('li');
                            option.setAttribute('role', 'option');
                            option.dataset.match = index;
                            option.innerHTML = '<span>Shital Deshmukh</span><span>External to CMS</span>';
                            option.onclick = () => {
                              document.body.dataset.selected = 'Shital Deshmukh';
                              document.body.dataset.selectedIndex = index;
                              input.hidden = %s;
                              input.value = '';
                              document.querySelector('ul').hidden = true;
                              const selected = document.createElement('span');
                              selected.textContent = 'Shital Deshmukh';
                              input.parentElement.appendChild(selected);
                            };
                            document.querySelector('ul').appendChild(option);
                          }

                        }, 700);
                      });
                    </script>
                    """.formatted(matchCount, hideInputAfterSelection));

            new SfPage(page) { }.fillField("Name", "Shital Deshmukh");

            Assert.assertEquals(page.locator("body").getAttribute("data-selected"), "Shital Deshmukh");
            Assert.assertEquals(page.locator("body").getAttribute("data-selected-index"), "0");
            Assert.assertNull(page.locator("body").getAttribute("data-action-clicked"));
        }
    }

    @Test
    public void waitsForTaskNameBeforeClickingVisibleSave() {
        try (Playwright playwright = Playwright.create();
                Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true))) {
            Page page = browser.newPage();
            page.setContent("""
                    <div class="forceSearchInputLookupDesktop">
                      <label for="contact">Name</label>
                      <input id="contact" role="combobox" aria-autocomplete="list"
                             placeholder="Search Contacts...">
                      <ul role="listbox" hidden>
                        <li role="option" onclick="
                          this.parentElement.hidden=true;
                          setTimeout(() => {
                            const selected=document.createElement('span');
                            selected.textContent='Shital Deshmukh';
                            document.querySelector('.forceSearchInputLookupDesktop').appendChild(selected);
                          }, 300);">Shital Deshmukh</li>
                      </ul>
                    </div>
                    <button onclick="document.body.dataset.savedName =
                      document.querySelector('.forceSearchInputLookupDesktop span')?.textContent || 'missing'">Save</button>
                    <button hidden>Save</button>
                    <script>
                      document.querySelector('input').addEventListener('input', event => {
                        document.querySelector('ul').hidden=event.target.value !== 'Shital Deshmukh';
                      });
                    </script>
                    """);

            new SfPage(page) { }.fillField("Name", "Shital Deshmukh");
            new SfNavigator(page).clickSaveButton();

            Assert.assertEquals(page.locator("body").getAttribute("data-saved-name"), "Shital Deshmukh");
        }
    }

    @Test
    public void rejectsLookupClickThatDoesNotApplyContact() {
        try (Playwright playwright = Playwright.create();
                Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true))) {
            Page page = browser.newPage();
            page.setContent("""
                    <div class="forceSearchInputLookupDesktop">
                      <input placeholder="Search Contacts...">
                      <ul role="listbox">
                        <li role="option" onclick="this.parentElement.hidden=true">Shital Deshmukh</li>
                      </ul>
                    </div>
                    """);

            Assert.expectThrows(com.microsoft.playwright.TimeoutError.class,
                    () -> new SfHelper(page).selectSearchableLookup(
                            page.locator("body"), "Search Contacts...", "Shital Deshmukh"));
        }
    }

    @DataProvider
    public Object[][] lookupRemovalNames() {
        return new Object[][] {
                { "Remove Shital Deshmukh" },
                { "To remove the selected record, press Backspace or Del." }
        };
    }

    @Test(dataProvider = "lookupRemovalNames")
    public void replacesExistingContactWithoutRemovingOtherLookupValues(String removalName) {
        try (Playwright playwright = Playwright.create();
                Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true))) {
            Page page = browser.newPage();
            page.setContent("""
                    <div role="dialog" aria-label="Edit Call">
                      <div class="forceSearchInputLookupDesktop">
                        <span>Assigned User</span>
                        <a role="button" href="#" onclick="document.body.dataset.wrongRemoval='true'">%s</a>
                      </div>
                      <div class="forceSearchInputLookupDesktop">
                        <span id="selected">Shital Deshmukh</span>
                        <a role="button" href="#" onclick="
                          document.querySelector('#selected').remove();
                          document.querySelector('input').hidden=false;
                          this.remove(); return false;">%s</a>
                        <input placeholder="Search Contacts..." hidden>
                        <ul role="listbox" hidden>
                          <li role="option" onclick="
                            const selected=document.createElement('span');
                            selected.textContent=this.textContent;
                            document.querySelector('input').parentElement.appendChild(selected);
                            this.parentElement.hidden=true;">Binu Chemmayath</li>
                        </ul>
                      </div>
                    </div>
                    <script>
                      document.querySelector('input').addEventListener('input', event => {
                        document.querySelector('ul').hidden=event.target.value !== 'Binu Chemmayath';
                      });
                    </script>
                    """.formatted(removalName, removalName));

            new SfHelper(page).selectSearchableLookup(
                    page.getByRole(com.microsoft.playwright.options.AriaRole.DIALOG),
                    "Search Contacts...", "Binu Chemmayath");

            Assert.assertEquals(page.getByText("Shital Deshmukh",
                    new Page.GetByTextOptions().setExact(true)).count(), 0);
            Assert.assertTrue(page.getByText("Binu Chemmayath",
                    new Page.GetByTextOptions().setExact(true)).and(page.locator(":visible")).isVisible());
            Assert.assertNull(page.locator("body").getAttribute("data-wrong-removal"));
        }
    }

    @Test
    public void keepsRegularNameComboboxAsDropdown() {
        try (Playwright playwright = Playwright.create();
                Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true))) {
            Page page = browser.newPage();
            page.setContent("""
                    <button role="combobox" aria-label="Name"
                            onclick="document.querySelector('[role=listbox]').hidden=false">Choose a name</button>
                    <div role="listbox" hidden>
                      <div role="option"
                           onclick="document.body.dataset.selected=this.textContent">Shital Deshmukh</div>
                    </div>
                    """);

            new SfPage(page) { }.fillField("Name", "Shital Deshmukh");

            Assert.assertEquals(page.locator("body").getAttribute("data-selected"), "Shital Deshmukh");
        }
    }

    @Test
    public void waitsForMatchingContactInsteadOfChoosingAnAction() {
        try (Playwright playwright = Playwright.create();
                Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true))) {
            Page page = browser.newPage();
            page.setContent("""
                    <lightning-grouped-combobox>
                      <input role="combobox" aria-label="Vendor Point of Contact"
                             aria-controls="contacts" data-value="">
                      <div role="listbox" id="contacts">
                        <div role="option" data-value="actionAdvancedSearch"
                             onclick="document.body.dataset.actionClicked='true'">SearchShow more results for "Shital Deshmukh"</div>
                        <div role="option" data-value="actionCreateNew"
                             onclick="document.body.dataset.actionClicked='true'">AddNew Contact</div>
                      </div>
                    </lightning-grouped-combobox>
                    <script>
                      const input = document.querySelector('input');
                      let timer;
                      input.addEventListener('input', () => {
                        input.dataset.value = input.value;
                        clearTimeout(timer);
                        timer = setTimeout(() => {
                          const option = document.createElement('div');
                          option.setAttribute('role', 'option');
                          option.textContent = 'Shital Deshmukh - Pankaj_Test';
                          option.onclick = () => document.body.dataset.selected = option.textContent;
                          document.querySelector('#contacts').appendChild(option);
                        }, 700);
                      });
                    </script>
                    """);

            new LookupUtils(page).fillLookupField("Vendor Point of Contact", "Shital Deshmukh", null);

            Assert.assertEquals(page.locator("body").getAttribute("data-selected"),
                    "Shital Deshmukh - Pankaj_Test");
            Assert.assertNull(page.locator("body").getAttribute("data-action-clicked"));
        }
    }

    @Test
    public void failsWhenOnlyActionOptionsAppear() {
        try (Playwright playwright = Playwright.create();
                Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true))) {
            Page page = browser.newPage();
            page.setContent("""
                    <input role="combobox" aria-label="Vendor Point of Contact"
                           aria-controls="contacts" data-value="">
                    <div role="listbox" id="contacts">
                      <div role="option" data-value="actionAdvancedSearch"
                           onclick="document.body.dataset.actionClicked='true'">SearchShow more results for "Shital Deshmukh"</div>
                      <div role="option" data-value="actionCreateNew"
                           onclick="document.body.dataset.actionClicked='true'">AddNew Contact</div>
                    </div>
                    """);

            RuntimeException error = Assert.expectThrows(RuntimeException.class,
                    () -> new LookupUtils(page).fillLookupField("Vendor Point of Contact", "Shital Deshmukh", null));
            Assert.assertTrue(error.getMessage().contains("Failed to fill lookup"));
            Assert.assertNull(page.locator("body").getAttribute("data-action-clicked"));
        }
    }
}
