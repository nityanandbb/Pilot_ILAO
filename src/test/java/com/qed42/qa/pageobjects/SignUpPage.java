package com.qed42.qa.pageobjects;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qed42.qa.configurations.Configuration;
import com.qed42.qa.utilities.ElementActions;
import com.qed42.qa.utilities.LoggerUtil;

public class SignUpPage {

	private WebDriver driver;
	private ElementActions actions;

	public SignUpPage(WebDriver driver) {
		this.driver = driver;
		this.actions = new ElementActions(driver);
	}

	private final String signUpPagePath = "/user/register";

	// 🔒 Locators (kept private for encapsulation)
	private final By signUpMenuLink = By.cssSelector("div.region.region-header-above a.is-active");
	private final By getLegalHelpBtn = By
			.cssSelector("div.field.field--name-field-link.field--type-link.field--label-hidden.field__item a");
	// Locator for all <p> tags inside the banner container
	// private final By bannerParagraphs =
	// By.xpath("//div[@id='block-ilao-donationb']//div[contains(@style,
	// 'background-color')]//p");
	private final By bannerParagraphs = By.xpath("//div[@id='block-ilao-donationb']//p");
	// Anchors inside the banner block paragraph links....
	private final By bannerLinks = By
			.xpath("//div[@id='block-ilao-donationb']//div[contains(@style, 'background-color')]//a");

	// Locators page title and breadcrum items.
	private final By pageTitle = By.cssSelector("#block-pagetitle > h1");
	private final By breadcrumbItems = By.cssSelector("#block-breadcrumbs nav.breadcrumb ol li");

	
	// Signup page url load
	public void visitSignUpPage() {
		String fullUrl = Configuration.BASE_URL + signUpPagePath;
		driver.get(fullUrl);
		LoggerUtil.logInfo("📄 Visiting SignUp Page: " + fullUrl);
	}

	// Visit home

	public void visitHomePage() {
		String home = Configuration.BASE_URL;
		driver.get(home);
		LoggerUtil.logInfo("📄 Visiting SignUp Page: " + home);
	}

	// ✅ Action: Click the "Sign Up" menu link
	public void clickSignUpMenuLink() {
		actions.click(signUpMenuLink);
	}

	// ✅ Verify: Current URL ends with expected path
	public boolean isAtSignUpPage() {
		return driver.getCurrentUrl().endsWith(signUpPagePath);
	}

	// ✅ Get: Text of the "Sign Up" link
	public String getSignUpButtonText() {
		return actions.getText(signUpMenuLink);
	}

	// ✅ Verify: "Get Legal Help" button is visible
	public boolean isLegalHelpButtonVisible() {
		return actions.isVisible(getLegalHelpBtn);
	}

	// ✅ Get: Text of the "Get Legal Help" button
	public String getLegalHelpButtonText() {
		return actions.getText(getLegalHelpBtn);
	}

	public List<String> getBannerParagraphTexts() {
		List<WebElement> elements = actions.getElementList(bannerParagraphs);
		return elements.stream().map(WebElement::getText).collect(Collectors.toList());
	}

	// ✅ Get all banner link elements
	public List<WebElement> getAllBannerLinks() {
		return driver.findElements(bannerLinks);
	}

	// ✅ Get the page title text
	public String getPageTitle() {
	    return actions.getText(pageTitle);
	}

	// ✅ Get breadcrumb texts as list
	public List<String> getBreadcrumbItems() {
	    return actions.getElementList(breadcrumbItems)
	                  .stream()
	                  .map(WebElement::getText)
	                  .collect(Collectors.toList());
	}

	
}
