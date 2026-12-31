package com.macsuite.RHTP.steps;

import com.macsuite.RHTP.pages.RHTP_Home;
import com.macsuite.common.ModuleSteps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RHTP_Home_Steps extends ModuleSteps<RHTP_Home> {

    @Override
    protected RHTP_Home createModulePage() {
        return new RHTP_Home(page());
    }

    @Then("I should see the RHTP home screen with all expected elements")
    public void i_should_see_the_rhtp_home_screen_with_all_expected_elements() {
        getModulePage().verifyHomePage_Tab();
    }

    @Then("I can navigate to RHTP connected home screen")
    public void i_can_navigate_to_rhtp_connected_home_screen() {
        getModulePage().navigateTo_CA_Home();
    }

    @Then("I can navigate to My Communities under home page")
    public void i_can_navigate_to_my_communities_page() {
        getModulePage().navigateTo_MyCommunities("Home");
    }

    @Then("I can navigate to My Communities under Communities page")
    public void i_can_navigate_to_my_communities_under_communities_page() {
        getModulePage().navigateTo_MyCommunities("Communities");
    }

    @Then("I can update Chatter and verify the update was shared")
    public void i_can_update_chatter_and_verify_the_update_was_shared() {
        getModulePage().updateChatter("Home");
        getModulePage().verifyUpdateSharedMessage("Home");
    }

    @Then("I should see the CMS Internal and Community Resource sections")
    public void i_should_see_the_cms_internal_and_community_resource_sections() {
        getModulePage().verifyCMSInternalAndCommunityResourceSections();
    }

    @When("I navigate to Communities Tab")
    public void i_navigate_to_communities_tab() {
        getModulePage().navigateTo_CommunitiesTab();
    }

    @Then("I can update Chatter in Communities Tab and verify the update was shared")
    public void i_can_update_chatter_in_communities_tab_and_verify_the_update_was_shared() {
        getModulePage().updateChatter("Communities");
        getModulePage().verifyUpdateSharedMessage();
    }

    @Then("I can add a comment in Chatter and verify the comment was shared")
    public void i_can_add_a_comment_in_chatter_and_verify_the_comment_was_shared() {
        getModulePage().addCommentInChatter("Home");
        getModulePage().verifyCommentSharedMessage("Home");
    }

    @Then("I can add a comment in Chatter in Communities Tab and verify the comment was shared")
    public void i_can_add_a_comment_in_chatter_in_communities_tab_and_verify_the_comment_was_shared() {
        getModulePage().addCommentInChatter("Communities");
        getModulePage().verifyCommentSharedMessage("Communities");
    }

    @When("I navigate to Resource Library Tab")
    public void i_navigate_to_resource_library_tab() {
        getModulePage().navigateTo_ResourceLibraryTab();
    }


}
