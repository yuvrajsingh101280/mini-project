package listeners;

import base.BaseTest;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utilities.ExtentManager;
import utilities.ScreenshotUtils;

// TestListener handles:
// - Extent report logging
// - Screenshot capture on failure
// - Thread safety for parallel execution
public class TestListener implements ITestListener {

    private static ExtentReports extent = ExtentManager.getInstance();

    // Thread-safe ExtentTest (important for parallel execution)
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        System.out.println("[INFO] Test suite started: " + context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest extentTest =
                extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().pass("✅ Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        // Log failure with exception
        test.get().fail("❌ Test Failed");
        test.get().fail(result.getThrowable());

    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().skip("⏭️ Test Skipped: " + result.getThrowable());
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("[INFO] Test suite finished: " + context.getName());

        // Flush report
        extent.flush();
    }
}
