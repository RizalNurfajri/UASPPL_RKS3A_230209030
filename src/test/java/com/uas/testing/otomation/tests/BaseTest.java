package com.uas.testing.otomation.tests;

import com.aventstack.extentreports.ExtentReports;
import com.uas.testing.otomation.utils.Config;
import com.uas.testing.otomation.utils.ScreenshotUtil;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.uas.testing.otomation.utils.ExtentManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.lang.reflect.Method;
import java.time.Duration;

public class BaseTest {
    public static WebDriver driver;
    protected static ExtentReports extent;
    protected static ExtentTest test;

    @BeforeSuite
    public void setUpReport() {
        extent = ExtentManager.getInstance();
    }

    @BeforeMethod
    public void setUp(Method method) {
        test = extent.createTest(method.getName());
        test.log(Status.INFO, "Test started: " + method.getName());

        driver = new ChromeDriver();
        test.log(Status.INFO, "Browser launched: Chrome");

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Config.IMPLICIT_WAIT_SECONDS));

        driver.get(Config.BASE_URL);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {

            // 1. Ambil Screenshot
            String path = ScreenshotUtil.captureScreenshot(driver, result.getName());

            // [KUNCI PERUBAHAN DI SINI]
            // Gunakan 'addScreenCaptureFromPath' agar gambar muncul DI ATAS tabel log
            test.addScreenCaptureFromPath(path);

            // 2. Baru setelah itu catat Error Log-nya di bawah
            test.log(Status.FAIL, "Test Failed: " + result.getThrowable());

        } else if (result.getStatus() == ITestResult.SKIP) {
            test.log(Status.SKIP, "Test Skipped.");
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.log(Status.PASS, "Test Passed");
        }

        if (driver != null) {
            driver.quit();
            test.log(Status.INFO, "Browser closed");
        }
    }

    @AfterSuite
    public void tearDownReport() {
        if (extent != null) {
            extent.flush();
        }
    }
}