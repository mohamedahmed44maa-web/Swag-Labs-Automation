package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.bidi.log.Log;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class InventoryPage {
    public WebDriver driver;
    public WebDriverWait wait;
    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }
    By cartIcon =By.className("shopping_cart_link");
    By products =By.className("inventory_item");
    By Linkedin = By.cssSelector("[data-test='social-linkedin']");
    By Twitter = By.cssSelector("[data-test='social-twitter']");
    By Facebook = By.cssSelector("[data-test='social-facebook']");
    By Cart=By.className("shopping_cart_link");
    By Menu=By.id("react-burger-menu-btn");
    By Logout=By.id("logout_sidebar_link");
    public boolean CartDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartIcon)).isDisplayed();
    }
    public int ProductCount() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(products)).size();
    }
    public void ClickLinkedin() {
        wait.until(ExpectedConditions.elementToBeClickable(Linkedin)).click();
    }

    public void ClickTwitter() {
        wait.until(ExpectedConditions.elementToBeClickable(Twitter)).click();
    }

    public void ClickFacebook() {
        wait.until(ExpectedConditions.elementToBeClickable(Facebook)).click();
    }
    public void AddProduct(String productname){
        By addtocart=By.xpath("//div[@class='inventory_item' and .//div[text()='"
                + productname
                + "']]//button");
        wait.until(ExpectedConditions.elementToBeClickable(addtocart)).click();
    }
    public void ClickCart(){
        wait.until(ExpectedConditions.elementToBeClickable(Cart)).click();
    }
    public String ProductPrice(String productname){
        By price=By.xpath("//div[@class='inventory_item' and .//div[text()='"
                + productname
                + "']]//div[@class='inventory_item_price']");
        return driver.findElement(price).getText();
    }
    public void ClickLogOut(){
        wait.until(ExpectedConditions.elementToBeClickable(Menu)).click();
        wait.until(ExpectedConditions.elementToBeClickable(Logout)).click();
    }
}
