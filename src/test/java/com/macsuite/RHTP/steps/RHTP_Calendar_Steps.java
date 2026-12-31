package com.macsuite.RHTP.steps;

import com.macsuite.common.ModuleSteps;

import io.cucumber.java.en.Then;

public class RHTP_Calendar_Steps extends ModuleSteps<com.macsuite.RHTP.pages.RHTP_Calendar> {

    @Override
    protected com.macsuite.RHTP.pages.RHTP_Calendar createModulePage() {
        return new com.macsuite.RHTP.pages.RHTP_Calendar(page());
    }

    @Then("I can navigate to Calendar Tab")
    public void i_can_navigate_to_calendar_tab() {
        getModulePage().navigateToCalendarTab();
       }

    @Then("I can validate event representation description")
    public void i_can_validate_event_representation_description() {
        getModulePage().validateEventRepresentationDescription();
    }
    
}
