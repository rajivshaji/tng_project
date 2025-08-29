package org.example;

import org.testng.SkipException;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class GetTitle2 extends BaseTest {
    // static WebDriver driver;

    @Test(groups = { "Full App Test", "Sanity Test" })
    public static void TestCase4() throws InterruptedException {
        SoftAssert softAssert = new SoftAssert();
        // Test case logic goes here
        driver.get("https://www.liveimpact.org");
        // Thread.sleep(4000);
        softAssert.assertTrue(driver.getTitle().contains("LiveImpact"), "LiveImpact not contained in TITLE");
        softAssert.assertAll();
    }

    @Test(groups = { "Smoke Test", "Sanity Test" })
    public static void TestCase5() throws InterruptedException {
        SoftAssert softAssert = new SoftAssert();
        // Test case logic goes here
        driver.get("https://www.crio.do/");
        Thread.sleep(4000);
        System.out.println(driver.getTitle());
        softAssert.assertTrue(driver.getTitle().contains("Crio.Do"), "Crio.Do not contained in TITLE");
        softAssert.assertAll();
    }

    @Test(groups = { "Smoke Test", "Full App Test", "Sanity Test" })
    public static void TestCase6() throws InterruptedException {
        SoftAssert softAssert = new SoftAssert();
        // Test case logic goes here
        driver.get("https://dhan.co/");
        Thread.sleep(4000);
        System.out.println(driver.getTitle());
        softAssert.assertTrue(driver.getTitle().contains("Dhan"), "Dhan not contained in TITLE");
        softAssert.assertAll();
    }

    @Test(groups = { "Smoke Test", "Full App Test", "Sanity Test" })
    public static void TestCase7() throws InterruptedException {
        // Test case logic goes here
        throw new SkipException("Skipping TestCase7");
    }
}
