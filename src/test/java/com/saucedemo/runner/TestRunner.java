package com.saucedemo.runner;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;

/**
 * Entry point that tells JUnit 5 + Maven how to find and run Cucumber tests.
 *
 * - @SelectPackages("features") -> package under src/test/resources where .feature files live
 * - GLUE_PROPERTY_NAME -> packages containing Step Definitions and Hooks
 */
@Suite
@IncludeEngines("cucumber")
@SelectPackages("features")
@ConfigurationParameter(
        key = GLUE_PROPERTY_NAME,
        value = "com.saucedemo.stepdefs,com.saucedemo.hooks"
)
public class TestRunner {
    // Intentionally empty — JUnit Platform runs Cucumber using the annotations above.
}
