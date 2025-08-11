package com.qed42.qa.pageobjects;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qed42.qa.utilities.ElementActions;

public class SignUpFormSection {

	private WebDriver driver;
	private ElementActions actions;

	public SignUpFormSection(WebDriver driver) {
		this.driver = driver;
		this.actions = new ElementActions(driver);
	}

	// ---------- Locators ----------
	private final By formStartLabel = By.cssSelector("#block-membertype > p");
	private final By formHeading = By.cssSelector("#block-membertype-menu");

	private final By dropdownWrapper = By.cssSelector("div.nice-select.menu-member-type");
	private final By dropdownCurrent = By.cssSelector("div.nice-select.menu-member-type span.current");
	private final By dropdownOptions = By.cssSelector("div.nice-select.menu-member-type ul.list a.option");
	private final By dropdownInfoText = By.cssSelector("#block-membertype > div.description");

	private final By usernameLabel = By.cssSelector("#edit-account label[for='edit-name']");
	private final By usernameInput = By.id("edit-name");
	private final By usernameInfoText = By.id("edit-name--description");

	private final By emailLabel = By.cssSelector("#edit-account label[for='edit-mail']");
	private final By emailInput = By.id("edit-mail");
	private final By emailInfoText = By.id("edit-mail--description");

	private final By mobileLabel = By.cssSelector("label[for='edit-field-mobile-phone-0-value']");
	private final By mobileInput = By.id("edit-field-mobile-phone-0-value");
	private final By mobileInfoText = By.xpath("//div[@class='description' and contains(text(), 'Enter none')]");

	private final By firstNameLabel = By.cssSelector("label[for='edit-field-first-name-0-value']");
	private final By firstNameInput = By.id("edit-field-first-name-0-value");

	private final By lastNameLabel = By.cssSelector("label[for='edit-field-last-name-0-value']");
	private final By lastNameInput = By.id("edit-field-last-name-0-value");

	private final By zipLabel = By.cssSelector("label[for='edit-field-zipcode-0-value']");
	private final By zipInput = By.id("edit-field-zipcode-0-value");
	private final By zipInfoText = By.id("edit-field-zipcode-0-value--description");

	private final By websiteImprovementLabel = By
			.cssSelector("#edit-field-website-improvement--wrapper > legend > span"); // ("span.fieldset-legend");
	private final By websiteImprovementOptions = By.cssSelector("#edit-field-website-improvement label.option");

	private final By acceptTermsCheckbox = By.cssSelector("label.option.js-form-required.form-required");
	private final By acceptTermsLabel = By.cssSelector("label[for='edit-field-accept-terms-value']");
	private final By acceptTermsInfo = By.id("edit-field-accept-terms-value--description");

	private final By submitButton = By.id("edit-submit");
	private final By errorMessages = By.cssSelector("ul.messages__list li.messages__item");

	// form submission mobile number opt in for text and mail >> Web improvments.

	private final By websiteImprovementYesOption = By.cssSelector("label[for='edit-field-website-improvement-1']");
	private final By websiteImprovementNoOption = By.cssSelector("label[for='edit-field-website-improvement-0']");

	private final By OptInToReceiveTextMessages = By.cssSelector("#edit-field-opt-in-sms--wrapper > legend > span"); // Opt-in
																														// to
																														// receive
																														// text
																														// messages
	private final By optInYesRadio = By.cssSelector("label[for='edit-field-opt-in-sms-1']");
	private final By optInNoRadio = By.cssSelector("label[for='edit-field-opt-in-sms-0']");
	private final By optInNoLabel = By.cssSelector("label[for='edit-field-opt-in-sms-0']");
	private final By optInYesLabel = By.cssSelector("label[for='edit-field-opt-in-sms-1']");

	// success message for form submission.

	private final By successMessage = By.cssSelector("div.messages.messages--status");

	// ---------- Methods ----------
	public boolean isFormStartVisible() {
		return actions.isVisible(formStartLabel);
	}

	public String getFormStartParagraphText() {
		return actions.getText(formStartLabel);
	}

	public String getFormHeadingText() {
		return actions.getText(formHeading);
	}

	public String getDropdownDefaultText() {
		return actions.getText(dropdownCurrent);
	}

	public List<String> getDropdownOptions() {
		return actions.getElementList(dropdownOptions).stream().map(WebElement::getText).collect(Collectors.toList());
	}

	public String getDropdownInfoText() {
		return actions.getText(dropdownInfoText);
	}

	public boolean isUsernameVisible() {
		return actions.isVisible(usernameInput);
	}

	public String getUsernameLabel() {
		return actions.getText(usernameLabel);
	}

	public String getUsernameInfoText() {
		return actions.getText(usernameInfoText);
	}

	public String getEmailLabel() {
		return actions.getText(emailLabel);
	}

	public String getEmailPlaceholder() {
		return actions.getAttribute(emailInput, "placeholder");
	}

	public String getEmailInfoText() {
		return actions.getText(emailInfoText);
	}

	public String getMobileLabel() {
		return actions.getText(mobileLabel);
	}

	public String getMobilePlaceholder() {
		return actions.getAttribute(mobileInput, "placeholder");
	}

	public String getMobileInfoText() {
		return actions.getText(mobileInfoText);
	}

	public boolean isFirstNameVisible() {
		return actions.isVisible(firstNameInput);
	}

	public String getFirstNameLabel() {
		return actions.getText(firstNameLabel);
	}

	public boolean isLastNameVisible() {
		return actions.isVisible(lastNameInput);
	}

	public String getLastNameLabel() {
		return actions.getText(lastNameLabel);
	}

	public boolean isZipVisible() {
		return actions.isVisible(zipInput);
	}

	public String getZipLabel() {
		return actions.getText(zipLabel);
	}

	public String getZipInfoText() {
		return actions.getText(zipInfoText);
	}

	public String getWebsiteImprovementLabel() {
		return actions.getText(websiteImprovementLabel);
	}

	public List<String> getWebsiteImprovementOptions() {
		return actions.getElementList(websiteImprovementOptions).stream().map(WebElement::getText)
				.collect(Collectors.toList());
	}

	public boolean isTermsCheckboxVisible() {
		return actions.isVisible(acceptTermsCheckbox);
	}

	public String getTermsLabel() {
		return actions.getText(acceptTermsLabel);
	}

	public String getTermsInfoText() {
		return actions.getText(acceptTermsInfo);
	}

	public boolean isSubmitButtonVisible() {
		return actions.isVisible(submitButton);
	}

	public String getSubmitButtonText() {
		return actions.getAttribute(submitButton, "value");
	}

	public void clickSubmitButton() {
		actions.click(submitButton);
	}

	public List<String> getErrorMessages() {
		return actions.getElementList(errorMessages).stream().map(WebElement::getText).collect(Collectors.toList());
	}

	public boolean optInTxtMsgReceiveLabelIsVisible() {
		return actions.isVisible(OptInToReceiveTextMessages);
	}

	public void selectOptInYes1() {
		actions.click(optInYesRadio);
	}

	public void selectOptInNo1() {
		actions.waitForVisibility(optInNoRadio, 15); // Wait until visible
		actions.scrollIntoView(optInNoRadio); // Scroll to view if needed
		actions.click(optInNoRadio); // Click the label
	}

	public void selectOptInNo() {
		actions.scrollIntoView(optInNoLabel);
		actions.click(optInNoLabel);
	}

	public void selectOptInYes() {
		actions.scrollIntoView(optInYesLabel);
		actions.click(optInYesLabel);
	}

	public boolean isOptInNoSelected() {
		return driver.findElement(optInNoRadio).isSelected();
	}

	public void fillValidForm(String username, String email, String mobile, String firstName, String lastName,
			String zip) {
		actions.type(usernameInput, username);
		actions.type(emailInput, email);
		actions.type(mobileInput, mobile);
		actions.type(firstNameInput, firstName);
		actions.type(lastNameInput, lastName);
		actions.type(zipInput, zip);

		// ✅ Select "Yes" for Opt-in to SMS if mobile is provided
		if (mobile != null && !mobile.isBlank()) {
			actions.waitForVisibility(optInYesRadio, 10); // Wait up to 5 seconds

			selectOptInNo(); // Now click safely
			isOptInNoSelected();
		}
		System.out.println(" clickin on website improvements ");
		actions.scrollIntoView(websiteImprovementNoOption);
		actions.click(websiteImprovementNoOption);
		actions.scrollIntoView(acceptTermsCheckbox);
	    actions.ScrollIntoViewAndClick(acceptTermsCheckbox); 
		//actions.click(acceptTermsCheckbox);
	}

	// improve with mail id check
	public String getSuccessMessage() {
		return actions.getText(successMessage);
	}

}
