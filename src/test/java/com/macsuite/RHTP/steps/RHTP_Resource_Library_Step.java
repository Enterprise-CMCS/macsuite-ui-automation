package com.macsuite.RHTP.steps;

import com.macsuite.RHTP.pages.RHTP_Resource_Library;
import com.macsuite.common.ModuleSteps;

import io.cucumber.core.resource.Resource;
import io.cucumber.java.en.Then;

public class RHTP_Resource_Library_Step extends ModuleSteps<RHTP_Resource_Library> {

    @Override
    protected RHTP_Resource_Library createModulePage() {
        return new RHTP_Resource_Library(page());
    }

    @Then("I can upload a file in Resource Library")
    public void i_can_upload_a_file_in_resource_library() {
        getModulePage().uploadResource_Library_File();
    }

    @Then("I can delete the uploaded file in Resource Library")
    public void i_can_delete_the_uploaded_file_in_resource_library() {
        getModulePage().delete_Uploaded_File();
    }

}
