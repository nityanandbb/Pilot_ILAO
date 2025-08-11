package com.qed42.qa.utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class LinkVerifierUtil {

    WebDriver driver;

    public LinkVerifierUtil(WebDriver driver) {
        this.driver = driver;
    }

    // ✅ Get all link texts
    public List<String> getAllLinkTexts(List<WebElement> links) {
        List<String> texts = new ArrayList<>();
        for (WebElement link : links) {
            texts.add(link.getText().trim());
        }
        return texts;
    }

    // ✅ Verify all links open and are clickable
    public void verifyLinksOpenInNewTab(List<WebElement> links) {
        String originalWindow = driver.getWindowHandle();

        for (WebElement link : links) {
            String href = link.getAttribute("href");
         //   LoggerUtil.step("Verifying link: " + href);
            LoggerUtil.logStep("Verifying link: " + href);


            try {
                link.click();
                Thread.sleep(1000); // Wait for tab switch

                Set<String> windows = driver.getWindowHandles();
                for (String handle : windows) {
                    if (!handle.equals(originalWindow)) {
                        driver.switchTo().window(handle);
                        LoggerUtil.logPass("Link opened in new tab: " + driver.getCurrentUrl());
                        driver.close(); // Close the new tab
                    }
                }

                driver.switchTo().window(originalWindow); // Switch back

            } catch (Exception e) {
                LoggerUtil.logFail("Failed to open link: " + href, e);
            }
        }
    }
}
