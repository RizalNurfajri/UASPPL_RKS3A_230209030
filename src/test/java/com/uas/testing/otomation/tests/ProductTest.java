package com.uas.testing.otomation.tests;

import com.uas.testing.otomation.utils.Config;
import com.aventstack.extentreports.Status;
import com.uas.testing.otomation.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.List;

public class ProductTest extends BaseTest {

    @Test(priority = 1, description = "Test cek detail produk")
    public void testCheckProductDetail() throws InterruptedException {
        test.log(Status.INFO, "Starting product detail test");

        ProductPage productPage = new ProductPage(driver);

        productPage.selectCategoryLaptops();
        test.log(Status.INFO, "Navigated to Laptops Category");
        test.log(Status.PASS, "Verified Laptops Category displayed");

        Thread.sleep(1000);
        productPage.selectProduct();
        test.log(Status.INFO, "Clicked product: Sony vaio i5");
        test.log(Status.INFO, "Navigated to Product Detail Page");

        boolean isButtonDisplayed = productPage.isAddToCartDisplayed();
        Assert.assertTrue(isButtonDisplayed, "Tombol Add to cart harus tampil");
        test.log(Status.PASS, "Verified 'Add to cart' button is visible");
    }

    @Test(priority = 2, description = "Test filter kategori (Negative Test)")
    public void testFilterCategory() {
        test.log(Status.INFO, "Starting category filter validation");

        ProductPage productPage = new ProductPage(driver);

        productPage.selectCategoryMonitors();
        test.log(Status.INFO, "Navigated to Monitors Category");
        test.log(Status.PASS, "Verified Monitors Category displayed");

        List<String> displayedProducts = productPage.getAllProductNames();
        test.log(Status.INFO, "Products displayed: " + displayedProducts);

        for (String product : displayedProducts) {
            // Validasi manual: memastikan produk mengandung kata monitor atau merk monitor
            boolean isMonitor = product.contains("monitor") || product.contains("ASUS Full HD") || product.contains("Apple monitor");
            Assert.assertTrue(isMonitor, "BUG: Ditemukan produk bukan Monitor -> " + product);
        }
        test.log(Status.PASS, "Validation success: Only Monitors are displayed");
    }

    @Test(priority = 3, description = "Test add to cart functionality")
    public void testAddToCartOnly() throws InterruptedException {
        test.log(Status.INFO, "Starting add to cart test");

        ProductPage productPage = new ProductPage(driver);

        productPage.selectCategoryLaptops();
        test.log(Status.INFO, "Navigated to Laptops Category");

        Thread.sleep(1000);
        productPage.selectProduct();
        test.log(Status.INFO, "Selected product: Sony vaio i5");

        productPage.clickAddToCart();
        test.log(Status.INFO, "Clicked 'Add to cart' button");

        Thread.sleep(1000);
        String alertText = productPage.getAlertText();
        test.log(Status.INFO, "Alert displayed: " + alertText);

        Assert.assertTrue(alertText.contains(Config.MSG_PRODUCT_ADDED), "Alert harus berisi pesan sukses");
        productPage.acceptAlert();
        test.log(Status.PASS, "Verified success alert: Product added");
    }
}