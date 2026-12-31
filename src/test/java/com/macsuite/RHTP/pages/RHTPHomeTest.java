package com.macsuite.RHTP.pages;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.macsuite.core.PlaywrightManager;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Route;

public class RHTPHomeTest {
    @Test
    public void retainsConnectedPageForNextScenario() {
        String previousHeadless = System.getProperty("HEADLESS");
        String previousSlowMode = System.getProperty("SLOW_MODE");
        try {
            System.setProperty("HEADLESS", "true");
            System.setProperty("SLOW_MODE", "0");
            PlaywrightManager.init("rhtp-popup-test");
            Page originalPage = PlaywrightManager.page();
            originalPage.context().route("**/rhtp-connect", route -> route.fulfill(new Route.FulfillOptions()
                    .setContentType("text/html")
                    .setBody("<button data-value='My communities'>My communities</button>"
                            + "<button title='All active communities'>All active communities</button>"
                            + "<a href='#communities'>Communities</a>"
                            + "<a class='tile-action' href='#community-feed'>Community</a>")));
            originalPage.setContent("<a href='https://example.test/rhtp-connect' target='_blank'>"
                    + "Access RHTP Connect</a>");

            new TestHomePage(originalPage).navigateTo_CA_Home();

            Page connectedPage = PlaywrightManager.page();
            Assert.assertNotSame(connectedPage, originalPage);
            TestHomePage nextScenario = new TestHomePage(PlaywrightManager.page());
            nextScenario.navigateTo_CommunitiesTab();
            Assert.assertTrue(connectedPage.url().endsWith("#communities"));
            nextScenario.navigateTo_MyCommunities("Communities");
            Assert.assertTrue(connectedPage.url().endsWith("#community-feed"));
        } finally {
            PlaywrightManager.close();
            restoreProperty("HEADLESS", previousHeadless);
            restoreProperty("SLOW_MODE", previousSlowMode);
        }
    }

    private static void restoreProperty(String name, String previousValue) {
        if (previousValue == null) {
            System.clearProperty(name);
        } else {
            System.setProperty(name, previousValue);
        }
    }

    private static class TestHomePage extends RHTP_Home {
        TestHomePage(Page page) {
            super(page);
        }

        @Override
        public void waitFor(int seconds) {
        }

        @Override
        protected void screenshot(String label) {
        }

        @Override
        protected void screenshotPage(Page pageInstance, String label) {
        }
    }
}
