package listeners;

import base.BaseTest;
import org.testng.*;
import utilities.ScreenshotUtils;

public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {

        System.out.println("\n=================================");
        System.out.println("SUITE STARTED : " + context.getName());
        System.out.println("=================================\n");
    }

    @Override
    public void onTestStart(ITestResult result) {

        System.out.println(
                "[STARTED] "
                        + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        System.out.println(
                "[PASSED] "
                        + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {

        System.out.println(
                "[FAILED] "
                        + result.getMethod().getMethodName());

        if (result.getThrowable() != null) {

            System.out.println(
                    "Reason : "
                            + result.getThrowable().getMessage());
        }

        try {

            String path =
                    ScreenshotUtils.captureScreenshot(
                            BaseTest.getDriver(),
                            result.getMethod().getMethodName());

            System.out.println(
                    "Screenshot : " + path);

        } catch (Exception e) {

            System.out.println(
                    "Screenshot capture failed");
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        System.out.println(
                "[SKIPPED] "
                        + result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {

        System.out.println("\n=================================");
        System.out.println("SUITE FINISHED");
        System.out.println("Passed  : "
                + context.getPassedTests().size());
        System.out.println("Failed  : "
                + context.getFailedTests().size());
        System.out.println("Skipped : "
                + context.getSkippedTests().size());
        System.out.println("=================================\n");
    }
}