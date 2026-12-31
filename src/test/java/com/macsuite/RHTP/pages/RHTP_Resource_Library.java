package com.macsuite.RHTP.pages;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.macsuite.common.pages.SfPage;
import com.microsoft.playwright.FileChooser;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;

public class RHTP_Resource_Library extends SfPage {

    public static final String arrowDown = "xpath=//tbody/tr/td[4]//a";
    public static final String deleteButton = "xpath=//a[@title='Delete']";
    public static final String addnl_deleteButton = "xpath=//button[@title='Delete']";
    public static final String success_message = "xpath=//*[contains(text(), 'Content Document')]";
    // public static final String submitButton = "xpath=";
    // public static final String submitButton = "xpath=";
    // public static final String submitButton = "xpath=";
    // public static final String submitButton = "xpath=";
    // public static final String submitButton = "xpath=";
    // public static final String submitButton = "xpath=";
    // public static final String submitButton = "xpath=";

    public RHTP_Resource_Library(Page page) {
        super(page);
    }

    public void uploadResource_Library_File() {
        String fileName = "Approval Letter.pdf";
        String uploadButton = "Upload Files";
        String doneButton = "Done";
        Path file = Paths.get("src", "test", "resources", "data", fileName).toAbsolutePath().normalize();
        if (!Files.isRegularFile(file)) {
            throw new IllegalArgumentException("Resource Library upload file does not exist: " + file);
        }

        FileChooser chooser = page.waitForFileChooser(() -> helper.clickButton(uploadButton));
        chooser.setFiles(file);

        Locator dialog = page.getByRole(AriaRole.DIALOG,
                new Page.GetByRoleOptions().setName(uploadButton).setExact(true));
        dialog.getByText("Upload of " + file.getFileName() + " complete",
                new Locator.GetByTextOptions().setExact(true))
                .waitFor(new Locator.WaitForOptions().setTimeout(60000));
        helper.clickButton(dialog, doneButton);
        dialog.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));

        String title = file.getFileName().toString().replaceFirst("\\.[^.]+$", "");
        page.getByRole(AriaRole.GRID).getByText(title, new Locator.GetByTextOptions().setExact(true))
                .first().waitFor(new Locator.WaitForOptions().setTimeout(30000));
        logger.info("Resource Library file uploaded and listed: {}", fileName);
        screenshotPage(page, "Resource Library File Uploaded");
    }

    public void delete_Uploaded_File(){
        waitFor(5);
        screenshotPage(page, "Before Deleting Resource Library File");
    
        clickOn(arrowDown);
        clickOn(deleteButton);
        screenshotPage(page, "After Clicking Delete Button");
        clickOn(addnl_deleteButton);
        page.waitForSelector(success_message, new Page.WaitForSelectorOptions().setState(WaitForSelectorState.VISIBLE));    
        logger.info("Resource Library file deleted successfully.");
        screenshotPage(page, "Resource Library File Deleted");
    }



}
