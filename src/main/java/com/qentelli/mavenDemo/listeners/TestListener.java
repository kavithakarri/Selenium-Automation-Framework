package com.qentelli.mavenDemo.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import com.qentelli.mavenDemo.base.BaseTest;
import com.qentelli.mavenDemo.reports.ExtentManager;
import com.qentelli.mavenDemo.utils.ScreenshotUtils;

public class TestListener
        extends BaseTest
        implements ITestListener {

    ExtentReports extent =
            ExtentManager.getInstance();

    ExtentTest test;

    @Override
    public void onTestStart(
            ITestResult result) {

        test = extent.createTest(
                result.getName());
    }

    @Override
    public void onTestSuccess(
            ITestResult result) {

        test.pass("TEST PASSED");

        String screenshotPath =
                ScreenshotUtils.captureScreenshot(
                        driver,
                        result.getName()
                        + "_PASSED");

        try {

            test.addScreenCaptureFromPath(
                    screenshotPath);

        }

        catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onTestFailure(
            ITestResult result) {

        test.fail("TEST FAILED");

        String screenshotPath =
                ScreenshotUtils.captureScreenshot(
                        driver,
                        result.getName()
                        + "_FAILED");

        try {

            test.addScreenCaptureFromPath(
                    screenshotPath);

        }

        catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onStart(
            ITestContext context) {

        System.out.println(
                "Execution Started");
    }

    @Override
    public void onFinish(
            ITestContext context) {

        extent.flush();

        System.out.println(
                "Execution Finished");
    }
}