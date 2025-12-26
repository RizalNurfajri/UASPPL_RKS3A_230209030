package com.uas.testing.otomation.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

// Saya pertahankan nama class "ExtentManager" agar BaseTest Anda tidak Error
public class ExtentManager {

    private static ExtentReports extent;
    // Variabel test ini ada di kode dosen, kita biarkan saja meski belum dipakai di sini
    private static ExtentTest test;

    public static ExtentReports createInstance(String fileName) {
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(fileName);

        // --- KONFIGURASI DARI DOSEN (STANDARD THEME) ---
        sparkReporter.config().setTheme(Theme.DARK);
        sparkReporter.config().setDocumentTitle("Selenium UI Testing Report");
        sparkReporter.config().setReportName("Demoblaze Test Results");
        sparkReporter.config().setTimeStampFormat("dd-MM-yyyy HH:mm:ss");
        // -----------------------------------------------

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        // Info Sistem sesuai kode dosen
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        extent.setSystemInfo("Java Version", System.getProperty("java.version"));
        extent.setSystemInfo("Selenium Version", "4.15.0");
        extent.setSystemInfo("Tested By", "Rizal Nurfajri");

        return extent;
    }

    public static ExtentReports getInstance() {
        if (extent == null) {
            // Lokasi output file
            createInstance("test-output/ExtentReport.html");
        }
        return extent;
    }
}