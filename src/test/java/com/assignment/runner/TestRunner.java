package com.assignment.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue     = "com.assignment",
        plugin   = {
            "pretty",
            "html:target/cucumber-report.html"
        }
)
public class TestRunner extends AbstractTestNGCucumberTests {
}
