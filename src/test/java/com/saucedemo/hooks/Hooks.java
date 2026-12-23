package com.saucedemo.hooks;

import com.saucedemo.utils.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/**
 * Cucumber Hooks run automatically before and after every Scenario.
 *   @Before -> opens a fresh browser window
 *   @After  -> saves a screenshot if the test failed, then closes the browser
 */
public class Hooks {

    @Before
    public void setUp() {
        DriverManager.startDriver();
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver())
                    .getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Failure screenshot");
        }
        DriverManager.quitDriver();
    }
}
