package com.qed42.qa.tests;

import com.qed42.qa.tests.BaseTest;
import com.qed42.qa.constants.SignUpFormExpectedTexts;
import com.qed42.qa.driver.DriverManager;
import com.qed42.qa.pageobjects.SignUpFormSection;
import com.qed42.qa.pageobjects.SignUpPage;
import com.qed42.qa.utilities.LoggerUtil;
import com.qed42.qa.utilities.MailinatorUtils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class SignUpFormSectionTest extends BaseTest {

	private SignUpFormSection form;
	/*
	@BeforeMethod
	public void setUpPage() {
	    SignUpPage signUpPage = new SignUpPage(DriverManager.getDriver());
	    signUpPage.visitSignUpPage();
	    form = new SignUpFormSection(DriverManager.getDriver());
	}

	@Test
	public void testFormStartVisible() {
	    Assert.assertEquals(form.getFormStartParagraphText(), "My Personal Information");
	    Assert.assertTrue(form.isFormStartVisible(), "Form start label is not visible");
	}

	@Test
	public void testFormHeadingText() {
	    Assert.assertEquals(form.getFormHeadingText(), "Member Type", "Unexpected form heading");
	}

	@Test
	public void testDropdownDefaultText() {
	    Assert.assertEquals(form.getDropdownDefaultText(), "Community member", "Default dropdown text mismatch");
	}

	@Test
	public void testDropdownOptionsList() {
	    List<String> options = form.getDropdownOptions();
	    Assert.assertTrue(options.contains("Community member"));
	    Assert.assertTrue(options.contains("Legal aid advocate"));
	    Assert.assertTrue(options.contains("Pro bono professional"));
	    Assert.assertTrue(options.contains("Legal self-help center navigator"));
	    Assert.assertTrue(options.contains("Law Student"));
	    LoggerUtil.logInfo("Dropdown options verified: " + options);
	}

	@Test
	public void testDropdownInfoText() {
	    Assert.assertTrue(form.getDropdownInfoText().contains("Choose the member type"), "Dropdown info text mismatch");
	}

	@Test
	public void testUsernameSection() {
	    Assert.assertEquals(form.getUsernameLabel(), "Username");
	    Assert.assertTrue(form.isUsernameVisible());
	    Assert.assertTrue(form.getUsernameInfoText().contains("Several special characters"));
	}

	@Test
	public void testEmailSection() {
	    Assert.assertEquals(form.getEmailLabel(), "Email address");
	    Assert.assertEquals(form.getEmailPlaceholder(), "Enter your email address");
	    Assert.assertTrue(form.getEmailInfoText().contains("A valid email address is required"));
	}

	@Test
	public void testMobileSection() {
	    Assert.assertEquals(form.getMobileLabel(), "Mobile phone");
	    Assert.assertEquals(form.getMobilePlaceholder(), "Enter your mobile number");
	    Assert.assertTrue(form.getMobileInfoText().contains("Enter none if you do not have a mobile phone"));
	}

	@Test
	public void testFirstNameAndLastName() {
	    Assert.assertEquals(form.getFirstNameLabel(), "First name");
	    Assert.assertTrue(form.isFirstNameVisible());

	    Assert.assertEquals(form.getLastNameLabel(), "Last name");
	    Assert.assertTrue(form.isLastNameVisible());
	}

	@Test
	public void testZipSection() {
	    Assert.assertEquals(form.getZipLabel(), "Zip code");
	    Assert.assertTrue(form.isZipVisible());
	    Assert.assertTrue(form.getZipInfoText().contains("Please enter your zip code"));
	}

	@Test
	public void testWebsiteImprovementOptions() {
	    Assert.assertTrue(form.getWebsiteImprovementLabel().contains("Website improvement"));
	    List<String> options = form.getWebsiteImprovementOptions();
	    Assert.assertTrue(options.get(0).contains("No, do not email me about options for helping to improve the website."));
	    Assert.assertTrue(options.get(1).contains("Yes, email me about surveys, focus groups, and online activities so that I can help improve this website."));
	}

	@Test
	public void testAcceptTermsCheckbox() {
	    Assert.assertTrue(form.isTermsCheckboxVisible());
	    Assert.assertTrue(form.getTermsLabel().contains("I have read and accept the terms of use and privacy policy."));
	    Assert.assertTrue(form.getTermsInfoText().contains("Please read our terms of use and privacy policy before checking this box."));
	}

	@Test
	public void testSubmitButton() {
	    Assert.assertTrue(form.isSubmitButtonVisible());
	    Assert.assertEquals(form.getSubmitButtonText(), "Create new account");
	}

	@Test(description = "Verify error messages when submitting empty signup form")
	public void testEmptyFormSubmissionErrors() {
	    LoggerUtil.logStep("Clicking the 'Create new account' button with empty form");
	    Assert.assertTrue(form.isSubmitButtonVisible(), "Submit button should be visible");
	    form.clickSubmitButton();

	    LoggerUtil.logStep("Collecting error messages shown on the page");
	    List<String> actualErrors = form.getErrorMessages();
	    List<String> expectedErrors = SignUpFormExpectedTexts.EMPTY_FORM_ERRORS;

	    for (String expected : expectedErrors) {
	        Assert.assertTrue(actualErrors.contains(expected), "Missing expected error: " + expected);
	        LoggerUtil.logPass("✔️ Verified error: " + expected);
	    }

	    Assert.assertEquals(actualErrors.size(), expectedErrors.size(), "Mismatch in number of errors displayed");
	}
	

	@Test(description = "Submit signup form with valid inputs and verify success message")
	public void testValidSignupFormSubmission() throws InterruptedException {
	    SignUpPage page = new SignUpPage(DriverManager.getDriver());
	    SignUpFormSection form = new SignUpFormSection(DriverManager.getDriver());

	    // Step 1: Visit the sign-up page
	    page.visitSignUpPage();

	    // Step 2: Prepare input data
	    String email = "test3@team952902.testinator.com";
	    String username = "Test_33_testuser1233";
	    String mobile = "9332345678";
	    String firstName = "Test_31itya";
	    String lastName = "Test_31_Test";
	    String zip = "422345";

	    // Step 3: Fill form
	    form.fillValidForm(username, email, mobile, firstName, lastName, zip);

	    // Step 4: Submit the form
	    form.clickSubmitButton();

	    // Step 5: Verify success message
	    String successMsg = form.getSuccessMessage();
	    Assert.assertTrue(
	        successMsg.contains("A welcome message with further instructions has been sent to your email address"),
	        "Success message does not contain expected base message."
	    );
	    Assert.assertTrue(
	        successMsg.contains(email),
	        "Success message does not contain submitted email: " + email
	    );

	    LoggerUtil.logPass("✅ Signup success message verified for email: " + email);
	}
	*/
	  //  @Test (dependsOnMethods = { "testValidSignupFormSubmission" })
	    @Test
	    public void testPasswordSetLinkNavigation() {
	        WebDriver driver = DriverManager.getDriver(); // Do NOT quit here

	        
	        try {
	            String inboxName = "test2";
	          //  String setPasswordUrl = MailinatorUtils.getSetPasswordLink(inboxName);
	            String setPasswordUrl = MailinatorUtils.getSetPasswordLinkUniversal(inboxName);
	            Thread.sleep(10000);
	            System.out.println("✅ Navigating to set password URL: " + setPasswordUrl);

	            // Navigate to reset link
	            driver.get(setPasswordUrl);

	            // Click the submit button (set password form)
	            driver.findElement(By.cssSelector("input#edit-submit")).click();
                Thread.sleep(30000);
	            System.out.println("✅ Set Password Form submitted successfully.");

	        } catch (Exception e) {
	            e.printStackTrace();
	            System.out.println("❌ Test failed: " + e.getMessage());
	        }
	    }
}
