
package com.qed42.qa.tests;

import com.qed42.qa.driver.DriverManager;
import com.qed42.qa.pageobjects.SignUpPage;
import com.qed42.qa.utilities.LoggerUtil;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SignUpPageTest extends BaseTest {
	

	@Test(priority = 1)
	public void testSignUpNavigationUrl() {
		SignUpPage signUpPage = new SignUpPage(DriverManager.getDriver());
		signUpPage.visitSignUpPage();
		signUpPage.clickSignUpMenuLink();

		Assert.assertTrue(signUpPage.isAtSignUpPage(), "Signup page failed to load.");
	}

	@Test(priority = 2, dependsOnMethods = { "testSignUpNavigationUrl" })
	public void testSignUpButtonText() {
		SignUpPage signUpPage = new SignUpPage(DriverManager.getDriver());
		signUpPage.visitHomePage();
		signUpPage.clickSignUpMenuLink();
		Assert.assertEquals(signUpPage.getSignUpButtonText().trim(), "Sign Up");
	}

	@Test(priority = 3, description = "Verify the visibility and text of 'Get Legal Help' button")
	public void testLegalHelpButtonVisibleAndText() {
		SignUpPage signUpPage = new SignUpPage(DriverManager.getDriver());

		signUpPage.visitSignUpPage();

		signUpPage.clickSignUpMenuLink();

		Assert.assertTrue(signUpPage.isLegalHelpButtonVisible(), "'Get Legal Help' button should be visible");

		String actualText = signUpPage.getLegalHelpButtonText();
		Assert.assertEquals(actualText.trim(), "Get Legal Help", "Unexpected text on 'Get Legal Help' button");
	}


	// need to improve to verify paragraphs with multiple lines.

	private void assertParagraphsPresent(List<String> expected, List<String> actual) {
		for (String expectedLine : expected) {
			boolean found = actual.stream().anyMatch(p -> p.contains(expectedLine));
			Assert.assertTrue(found, "Missing expected paragraph: " + expectedLine);
			LoggerUtil.logPass("✅ Verified: " + expectedLine);
		}
	}
	

	@Test(description = "Verify all banner paragraphs on the signup page")
	public void testBannerParagraphTexts() {
		SignUpPage page = new SignUpPage(DriverManager.getDriver());
		page.visitSignUpPage();

		List<String> expectedLines = List.of("Getting legal help is a first step to escaping domestic violence.",
				"ILAO can provide domestic violence survivors with information and resources to help get housing, health, financial aid, and legal services.",
				"* Reply Stop to cancel or Help for help. Message and data rates may apply. Message frequency varies.");

		LoggerUtil.logStep("Verifying each paragraph in the banner");
		List<String> actualParagraphs = page.getBannerParagraphTexts();
		assertParagraphsPresent(expectedLines, actualParagraphs);
	}
	
	@Test(description = "Verify SignUp page title and breadcrumb")
	public void testPageTitleAndBreadcrumb() {
	    SignUpPage page = new SignUpPage(DriverManager.getDriver());
	    page.visitSignUpPage();

	    // ✅ Check page title
	    String expectedTitle = "Create new Pro bono member account";
	    Assert.assertEquals(page.getPageTitle(), expectedTitle, "Page title mismatch");
	    LoggerUtil.logPass("Verified page title: " + expectedTitle);

	    // ✅ Check breadcrumb items
	    List<String> expectedBreadcrumbs = List.of(
	        "Home",
	        "Create new account",
	        "Create new Pro bono member account"
	    );

	    List<String> actualBreadcrumbs = page.getBreadcrumbItems();
	    Assert.assertEquals(actualBreadcrumbs, expectedBreadcrumbs, "Breadcrumb items mismatch");
	    LoggerUtil.logPass("Verified breadcrumb trail: " + actualBreadcrumbs);
	}


}

