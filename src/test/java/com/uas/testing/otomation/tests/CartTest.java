package com.uas.testing.otomation.tests;

import com.uas.testing.otomation.utils.Config;
import com.aventstack.extentreports.Status;
import com.uas.testing.otomation.pages.CartPage;
import com.uas.testing.otomation.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    // --- TEST CASE 1: Hapus Item ---
    @Test(priority = 1, description = "Test hapus item dari cart")
    public void testDeleteFromCart() throws InterruptedException {
        test.log(Status.INFO, "Starting delete item test");

        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);

        // Pre-condition
        productPage.selectCategoryLaptops();
        productPage.selectProduct();
        productPage.clickAddToCart();
        Thread.sleep(1000);
        productPage.acceptAlert();

        productPage.goToCart();
        test.log(Status.INFO, "Navigated to Cart Page");

        Thread.sleep(1000);

        // --- BAGIAN INI KITA SERAGAMKAN ---
        int itemCount = cartPage.getCartItemCount();
        test.log(Status.INFO, "Current item count in cart: " + itemCount); // Ganti teks log biar sama
        // ----------------------------------

        cartPage.deleteFirstItem();
        test.log(Status.INFO, "Clicked 'Delete' on first item");

        Thread.sleep(2000);

        int afterDeleteCount = cartPage.getCartItemCount();
        test.log(Status.INFO, "Item count after delete: " + afterDeleteCount);

        // Update Assertion pake variabel baru (itemCount)
        Assert.assertTrue(afterDeleteCount < itemCount, "Jumlah item harus berkurang");

        test.log(Status.PASS, "Item successfully removed from cart");
    }

    // --- TEST CASE 2: Transaksi Sukses ---
    @Test(priority = 2, description = "Test full purchase flow")
    public void testPurchaseFlowSuccess() throws InterruptedException {
        test.log(Status.INFO, "Starting purchase flow test");

        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);

        // Step 1: Pilih Barang
        productPage.selectCategoryLaptops();
        productPage.selectProduct();
        productPage.clickAddToCart();
        Thread.sleep(1000);
        productPage.acceptAlert();

        productPage.goToCart();
        test.log(Status.INFO, "Navigated to Cart Page");
        test.log(Status.PASS, "Verified Cart Page loaded");

        // --- UPDATE: Menambahkan Log Jumlah Item ---
        Thread.sleep(1000);
        int itemCount = cartPage.getCartItemCount();
        test.log(Status.INFO, "Current item count in cart: " + itemCount);
        // ------------------------------------------

        cartPage.clickPlaceOrder();
        test.log(Status.INFO, "Clicked 'Place Order'");

        // Step 2: Input Form menggunakan data dari Config
        cartPage.fillPurchaseForm(
                Config.BUYER_NAME,
                Config.BUYER_COUNTRY,
                Config.BUYER_CITY,
                Config.BUYER_CARD,
                Config.BUYER_MONTH,
                Config.BUYER_YEAR
        );

        // LOG STEP-BY-STEP
        test.log(Status.INFO, "Entered name: " + Config.BUYER_NAME);
        test.log(Status.INFO, "Entered country: " + Config.BUYER_COUNTRY);
        test.log(Status.INFO, "Entered city: " + Config.BUYER_CITY);
        test.log(Status.INFO, "Entered credit card: " + Config.BUYER_CARD);
        test.log(Status.INFO, "Entered month: " + Config.BUYER_MONTH);
        test.log(Status.INFO, "Entered year: " + Config.BUYER_YEAR);

        cartPage.clickPurchase();
        test.log(Status.INFO, "Clicked 'Purchase'");

        // Step 3: Verifikasi Selesai
        boolean isSuccess = cartPage.isPurchaseSuccess();
        Assert.assertTrue(isSuccess, "Pesan sukses harus muncul");

        test.log(Status.PASS, "Transaction completed successfully for " + Config.BUYER_NAME);
    }

    // --- TEST CASE 3: Validasi Credit Card Huruf (Negative Test) ---
    @Test(priority = 3, description = "Test checkout dengan input credit card huruf")
    public void testCheckoutInvalidCreditCard() throws InterruptedException {
        test.log(Status.INFO, "Starting Invalid Credit Card test");

        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);

        // Step 1: Pre-condition (Beli barang dulu)
        productPage.selectCategoryLaptops();
        productPage.selectProduct();
        productPage.clickAddToCart();
        Thread.sleep(1000);
        productPage.acceptAlert();

        productPage.goToCart();
        test.log(Status.INFO, "Navigated to Cart Page");
        test.log(Status.PASS, "Verified Cart Page loaded");

        // --- UPDATE: Menambahkan Log Jumlah Item ---
        Thread.sleep(1000);
        int itemCount = cartPage.getCartItemCount();
        test.log(Status.INFO, "Current item count in cart: " + itemCount);
        // ------------------------------------------

        cartPage.clickPlaceOrder();
        test.log(Status.INFO, "Clicked 'Place Order'");

        // Step 2: Input Form (PAKAI DATA DARI CONFIG.JAVA)
        cartPage.fillPurchaseForm(
                Config.FAKE_NAME,
                Config.FAKE_COUNTRY,
                Config.FAKE_CITY,
                Config.FAKE_CARD,      // <-- Ini isinya Huruf dari Config
                Config.FAKE_MONTH,
                Config.FAKE_YEAR
        );

        // LOG STEP-BY-STEP
        test.log(Status.INFO, "Entered name: " + Config.FAKE_NAME);
        test.log(Status.INFO, "Entered country: " + Config.FAKE_COUNTRY);
        test.log(Status.INFO, "Entered city: " + Config.FAKE_CITY);
        test.log(Status.INFO, "Entered credit card: " + Config.FAKE_CARD + " (Invalid/Letters)");
        test.log(Status.INFO, "Entered month: " + Config.FAKE_MONTH);
        test.log(Status.INFO, "Entered year: " + Config.FAKE_YEAR);

        cartPage.clickPurchase();
        test.log(Status.INFO, "Clicked 'Purchase'");

        // Step 3: Verifikasi Hasil
        boolean isSuccess = cartPage.isPurchaseSuccess();

        // ASSERTION:
        Assert.assertFalse(isSuccess, "Checkout berhasil padahal credit card diisi huruf");

        test.log(Status.PASS, "System correctly rejected invalid credit card");
    }
}