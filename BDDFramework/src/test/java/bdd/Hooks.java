package bdd;

import com.BaseClass;
import com.ExtentManager;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import io.cucumber.java.*;

public class Hooks {
    public static ExtentReports extent;
    public static ExtentTest test;

    @BeforeAll
    public static void setupReport() {
        extent = ExtentManager.getInstance();
    }

    @Before
    public void setupScenario(Scenario scenario) {
        BaseClass.setupBrowser();
        test = extent.createTest(scenario.getName());
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            test.log(Status.FAIL, "Scenario Failed: " + scenario.getName());
            String screenshotPath = BaseClass.takeScreenshot(scenario.getName().replaceAll(" ", "_"));
            test.addScreenCaptureFromPath(screenshotPath);
        } else {
            test.log(Status.PASS, "Scenario Passed: " + scenario.getName());
        }
        BaseClass.tearDown();
    }

    @AfterAll
    public static void flushReport() {
        extent.flush();
    }
}
