package org.example;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class BaseTest {
    protected static WebDriver driver;
    protected static WebDriverWait wait;
    protected static ExtentReports extent;
    protected static ExtentTest test;

    @BeforeSuite
    public void startReport() {
        ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ResultReport.html");
        spark.config().setReportName("Web Automation Results");
        spark.config().setDocumentTitle("Automation Test Results");
        spark.config().setTheme(Theme.DARK);
        spark.config().setEncoding("utf-8");
        extent = new ExtentReports();
        extent.attachReporter(spark);

        extent.setSystemInfo("Tester", "Rajiv Kumar");
        extent.setSystemInfo("Browser", "Chrome");
        extent.setSystemInfo("OS", "Windows");
    }

    @AfterSuite
    public void tearDown() {
        extent.flush(); // writes the report
        driver.quit();
    }

    @BeforeTest
    public static void setup() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }

    @AfterTest
    public static void teardown1() {
        if (driver != null) {
            driver.close();
        }
    }

    @AfterSuite
    public static void teardown() {
        if (driver != null) {
            driver.quit();
            extent.flush();
        }
    }

    @BeforeMethod
    public void beforeTestMethod(ITestResult result) {
        // Create test entry in ExtentReport with method name
        String methodName = result.getMethod().getMethodName();
        test = extent.createTest(methodName);
        test.info("===== STARTING Test Case: " + methodName + " =====");
    }

    @AfterMethod
    public void afterTestMethod(ITestResult result) {
        String methodName = result.getMethod().getMethodName();

        // Assign categories from groups
        String[] groups = result.getMethod().getGroups();
        for (String group : groups) {
            test.assignCategory(group);
        }

        // Log test end status
        switch (result.getStatus()) {
            case ITestResult.SUCCESS:
                test.pass("===== COMPLETED Test Case: " + methodName + " PASSED =====");
                break;
            case ITestResult.FAILURE:
                test.fail("===== COMPLETED Test Case: " + methodName + " FAILED =====");
                test.fail(result.getThrowable()); // log exception
                break;
            case ITestResult.SKIP:
                test.skip("===== SKIPPED Test Case: " + methodName + " =====");
                break;
        }
    }
}
