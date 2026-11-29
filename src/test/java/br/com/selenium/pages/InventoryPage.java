package br.com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage {

    private By pageTitle = By.cssSelector("[data-test='title']");
    private By inventoryList = By.cssSelector("[data-test='inventory-list']");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitle() {
        return getText(pageTitle);
    }

    public boolean isInventoryListDisplayed() {
        return waitForElement(inventoryList).isDisplayed();
    }
}