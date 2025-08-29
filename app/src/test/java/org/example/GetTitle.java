package org.example;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class GetTitle extends BaseTest {
    // static WebDriver driver;

    @Test(groups = { "Full App Test", "Sanity Test" })
    public static void TestCase1() throws InterruptedException {
        SoftAssert softAssert = new SoftAssert();
        // Test case logic goes here
        driver.get("https://www.facebook.com");
        // Thread.sleep(4000);
        softAssert.assertTrue(driver.getTitle().contains("Facebook"), "Facebook not contained in TITLE");
        softAssert.assertAll();
    }

    @Test(groups = { "Smoke Test", "Sanity Test" })
    public static void TestCase2() throws InterruptedException {
        SoftAssert softAssert = new SoftAssert();
        // Test case logic goes here
        driver.get("https://www.google.com");
        Thread.sleep(4000);
        System.out.println(driver.getTitle());
        softAssert.assertTrue(driver.getTitle().contains("Goo4gle"), "Google not contained in TITLE");
        softAssert.assertAll();
    }

    @Test(groups = { "Smoke Test", "Full App Test", "Sanity Test" })
    public static void TestCase3() throws InterruptedException {
        SoftAssert softAssert = new SoftAssert();
        // Test case logic goes here
        driver.get("https://www.instagram.com");
        Thread.sleep(4000);
        System.out.println(driver.getTitle());
        softAssert.assertTrue(driver.getTitle().contains("Instagram"), "Instagram not contained in TITLE");
        softAssert.assertAll();
    }
}
