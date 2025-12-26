package com.uas.testing.otomation.pages;

import com.uas.testing.otomation.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.ArrayList;
import java.util.List;

public class ProductPage extends BasePage {

    @FindBy(linkText = "Laptops")
    private WebElement categoryLaptops;

    @FindBy(linkText = "Monitors")
    private WebElement categoryMonitors;

    // Locator untuk mengambil JUDUL semua produk yang tampil di layar
    @FindBy(xpath = "//h4[@class='card-title']/a")
    private List<WebElement> allProductTitles;

    @FindBy(linkText = "Sony vaio i5")
    private WebElement productSonyVaio;

    @FindBy(xpath = "//a[text()='Add to cart']")
    private WebElement addToCartButton;

    @FindBy(id = "cartur")
    private WebElement cartMenu;

    public ProductPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void selectCategoryLaptops() {
        click(categoryLaptops);
    }

    public void selectCategoryMonitors() {
        click(categoryMonitors);
    }

    // Method untuk mengambil teks dari semua produk yang muncul
    public List<String> getAllProductNames() {
        try { Thread.sleep(2000); } catch (InterruptedException e) {} // Tunggu loading

        List<String> names = new ArrayList<>();
        for (WebElement element : allProductTitles) {
            names.add(element.getText());
        }
        return names;
    }

    public void selectProduct() {
        click(productSonyVaio);
    }

    public void clickAddToCart() {
        click(addToCartButton);
    }

    public void goToCart() {
        click(cartMenu);
    }

    public boolean isAddToCartDisplayed() {
        try {
            return addToCartButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getAlertText() {
        return driver.switchTo().alert().getText();
    }
}