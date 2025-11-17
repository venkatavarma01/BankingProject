package com.example.framework.runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.example.framework.steps"},
        plugin = {"pretty", "html:target/cucumber-html-report"}
)
public class RunCucumberTest extends AbstractTestNGCucumberTests { }
