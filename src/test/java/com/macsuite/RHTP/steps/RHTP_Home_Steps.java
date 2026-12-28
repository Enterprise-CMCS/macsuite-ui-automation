package com.macsuite.RHTP.steps;

import com.macsuite.RHTP.pages.RHTP_Home;
import com.macsuite.common.ModuleSteps;

import io.cucumber.java.en.Then;

public class RHTP_Home_Steps extends ModuleSteps<RHTP_Home> {

    @Override
    protected RHTP_Home createModulePage() {
        return new RHTP_Home(page());
    }

    @Then("I should see the RHTP home screen with all expected elements")
    public void i_should_see_the_rhtp_home_screen_with_all_expected_elements() {
        getModulePage().verifyHomePage_Tab();
    }

}
