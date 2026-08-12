package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
public class CartPage {
    public WebDriver driver;
    public WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    By Cart=By.className("shopping_cart_link");
    By CartItem=By.className("cart_item");
    By CartProduct=By.className("inventory_item_name");
    By RemoveProduct=By.id("remove-sauce-labs-bolt-t-shirt");
    By ContinueShopping=By.id("continue-shopping");
    By CheckOut=By.id("checkout");
    By FirstName=By.id("first-name");
    By LastName=By.id("last-name");
    By PostalCode=By.id("postal-code");
    By Continue=By.id("continue");
    By TotalItem=By.className("summary_subtotal_label");
    public void ClickCart(){
        wait.until(ExpectedConditions.elementToBeClickable(Cart)).click();
    }
    public boolean CartIsEmpty(){
        return driver.findElements(CartItem).isEmpty();
    }
    public List<String> CartProductNames() {
        List<WebElement> elements =wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(CartProduct));
        List<String> productNames = new ArrayList<>();
        for (WebElement Element : elements) {
            productNames.add(Element.getText());
        }
        return productNames;
    }
    public void ProductRemove(){
        wait.until(ExpectedConditions.elementToBeClickable(RemoveProduct)).click();
    }
    public void Shopping(){
        wait.until(ExpectedConditions.elementToBeClickable(ContinueShopping)).click();
    }
    public void ClickCheckOut(){
        wait.until(ExpectedConditions.elementToBeClickable(CheckOut)).click();
    }
    public void SendFirstName(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(FirstName)).sendKeys("Mohamed");
    }
    public void SendLastName(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(LastName)).sendKeys("Zayed");
    }
    public void SendPostalCode(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(PostalCode)).sendKeys("2150");
    }
    public void ClickContinue(){
        wait.until(ExpectedConditions.elementToBeClickable(Continue)).click();
    }
    public String ItemTotal(){
        return driver.findElement(TotalItem).getText();
    }
}