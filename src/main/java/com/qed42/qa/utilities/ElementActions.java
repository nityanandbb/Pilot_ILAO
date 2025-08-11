package com.qed42.qa.utilities;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class ElementActions {

	private WebDriver driver;
	private WebDriverWait wait;

	public ElementActions(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // configurable
	}

	public void waitForVisibility(By locator, int seconds) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	 // ✅ Wait until element is clickable and return it
    public WebElement waitForElementToBeClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // ✅ Scroll into view and click
    public void ScrollIntoViewAndClick(By locator) {
        WebElement element = waitForElementToBeClickable(locator);
        ((org.openqa.selenium.JavascriptExecutor) driver)
            .executeScript("arguments[0].scrollIntoView(true);", element);
        element.click();
    }

	// ✅ Get single element (visible)
	public WebElement getElement(By locator) {
		try {
			WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
			LoggerUtil.logPass("Element found: " + locator);
			return element;
		} catch (Exception e) {
			LoggerUtil.logFail("Element not visible: " + locator, e);
			throw e;
		}
	}

	// ✅ Get list of elements
	public List<WebElement> getElementList(By locator) {
		try {
			List<WebElement> elements = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
			LoggerUtil.logPass("List of elements found: " + locator);
			return elements;
		} catch (Exception e) {
			LoggerUtil.logFail("Element list not found: " + locator, e);
			throw e;
		}
	}

	// ✅ Type into input
	public void type(By locator, String value) {
		try {
			WebElement element = getElement(locator);
			element.clear();
			element.sendKeys(value);
			LoggerUtil.logPass("Typed value in: " + locator + " → \"" + value + "\"");
		} catch (Exception e) {
			LoggerUtil.logFail("Failed to type in: " + locator, e);
			throw e;
		}
	}

	// ✅ Click
	public void click(By locator) {
		try {
			WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
			element.click();
			LoggerUtil.logPass("Clicked on: " + locator);
		} catch (Exception e) {
			LoggerUtil.logFail("Failed to click on: " + locator, e);
			throw e;
		}
	}

	// ✅ Get Text
	public String getText(By locator) {
		try {
			String text = getElement(locator).getText();
			LoggerUtil.logPass("Text fetched from: " + locator + " → \"" + text + "\"");
			return text;
		} catch (Exception e) {
			LoggerUtil.logFail("Failed to get text from: " + locator, e);
			throw e;
		}
	}

	public void scrollIntoView(By locator) {
		try {
			WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
			((JavascriptExecutor) driver)
					.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
			LoggerUtil.logInfo("✅ Scrolled into view: " + locator);
		} catch (Exception e) {
			LoggerUtil.logFail("❌ Failed to scroll into view: " + locator, e);
			throw e;
		}
	}

	// ✅ Check visibility
	public boolean isVisible(By locator) {
		try {
			boolean visible = getElement(locator).isDisplayed();
			LoggerUtil.logPass("Element is visible: " + locator);
			return visible;
		} catch (Exception e) {
			LoggerUtil.logFail("Element not visible: " + locator, e);
			return false;
		}
	}

	// ✅ Check if clickable
	public boolean isClickable(By locator) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(locator));
			LoggerUtil.logPass("Element is clickable: " + locator);
			return true;
		} catch (Exception e) {
			LoggerUtil.logFail("Element not clickable: " + locator, e);
			return false;
		}
	}

	// ✅ Exists (present in DOM)
	public boolean exists(By locator) {
		try {
			driver.findElement(locator);
			LoggerUtil.logPass("Element exists in DOM: " + locator);
			return true;
		} catch (NoSuchElementException e) {
			LoggerUtil.logFail("Element does not exist: " + locator, e);
			return false;
		}
	}

	// ✅ Correctly placed inside the class
	public String getAttribute(By locator, String attributeName) {
		try {
			WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
			String value = element.getAttribute(attributeName);
			LoggerUtil.logPass("Attribute '" + attributeName + "' of element " + locator + " is: " + value);
			return value;
		} catch (Exception e) {
			LoggerUtil.logFail("Failed to get attribute '" + attributeName + "' from element: " + locator, e);
			throw e;
		}
	}

}
