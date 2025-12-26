package com.uas.testing.otomation.pages;

import com.uas.testing.otomation.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class CartPage extends BasePage {

    @FindBy(xpath = "//button[text()='Place Order']")
    private WebElement placeOrderButton;

    // BARU: Tombol Delete (ambil yang pertama)
    @FindBy(xpath = "//a[text()='Delete']")
    private WebElement firstDeleteButton;

    // BARU: List item di keranjang untuk hitung jumlah
    @FindBy(xpath = "//tbody[@id='tbodyid']/tr")
    private List<WebElement> cartItems;

    @FindBy(id = "name")
    private WebElement nameField;
    @FindBy(id = "country")
    private WebElement countryField;
    @FindBy(id = "city")
    private WebElement cityField;
    @FindBy(id = "card")
    private WebElement cardField;
    @FindBy(id = "month")
    private WebElement monthField;
    @FindBy(id = "year")
    private WebElement yearField;

    @FindBy(xpath = "//button[text()='Purchase']")
    private WebElement purchaseButton;
    @FindBy(xpath = "//h2[text()='Thank you for your purchase!']")
    private WebElement successMessage;

    public CartPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void clickPlaceOrder() {
        click(placeOrderButton);
    }

    // BARU: Fungsi hapus item
    public void deleteFirstItem() {
        click(firstDeleteButton);
    }

    // BARU: Fungsi hitung item
    public int getCartItemCount() {
        return cartItems.size();
    }

    public void fillPurchaseForm(String name, String country, String city, String card, String month, String year) {
        type(nameField, name);
        type(countryField, country);
        type(cityField, city);
        type(cardField, card);
        type(monthField, month);
        type(yearField, year);
    }

    public void clickPurchase() {
        click(purchaseButton);
    }

    public boolean isPurchaseSuccess() {
        try {
            return successMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}