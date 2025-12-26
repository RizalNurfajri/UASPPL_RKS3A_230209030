package com.uas.testing.otomation.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    // Kita bikin 'static' biar bisa dipanggil langsung dari mana saja
    public static String captureScreenshot(WebDriver driver, String testName) {

        // 1. Buat nama file unik (Pakai Tanggal & Jam biar gak ketimpa)
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String fileName = testName + "_FAILED_" + timestamp + ".png";

        // 2. Tentukan mau simpan di mana
        // (Disimpan di folder 'test-output/screenshots' di dalam proyek)
        String folderPath = System.getProperty("user.dir") + "/test-output/screenshots/";

        try {
            // 3. Cekrek! Ambil gambar
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File(folderPath + fileName);

            // 4. Bikin foldernya kalau belum ada
            if (!dest.getParentFile().exists()) {
                dest.getParentFile().mkdirs();
            }

            // 5. Simpan file gambar
            FileHandler.copy(src, dest);

        } catch (IOException e) {
            System.out.println("Gagal ambil screenshot: " + e.getMessage());
        }

        // 6. Kembalikan alamat file untuk ditempel di Report HTML
        return "./screenshots/" + fileName;
    }
}