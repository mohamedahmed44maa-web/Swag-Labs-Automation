package tests;

import base.BaseTest;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import jdk.jfr.Description;
import org.openqa.selenium.By;
import org.testng.annotations.Test;
import data.DataDriven;
import pages.LoginPage;
import pages.InventoryPage;
import org.testng.Assert;
import pages.CartPage;
import java.util.ArrayList;
import java.util.List;
public class InventoryTest extends BaseTest {
    @Test
    @Description("Verify Inventory Page Elements After Login")
    public void verifyInventoryPageElements() {
        JsonObject data = DataDriven.jsonReader();
        String username = data.getAsJsonObject("validUser").get("username").getAsString();
        String password = data.getAsJsonObject("validUser").get("password").getAsString();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.EnterUserName(username);
        loginPage.EnterPasswordField(password);
        loginPage.ClickLogin();
        InventoryPage inventoryPage = new InventoryPage(driver);
        Assert.assertEquals(driver.getTitle(), "Swag Labs");
        Assert.assertTrue(inventoryPage.CartDisplayed(), "Cart icon is not displayed");
        Assert.assertEquals(inventoryPage.ProductCount(), 6, "Incorrect number of products");
    }
    @Test
    @Description("Add 3 Specific Products")
    public void verifAddProducts(){
        JsonObject data = DataDriven.jsonReader();
        String username = data.getAsJsonObject("validUser").get("username").getAsString();
        String password = data.getAsJsonObject("validUser").get("password").getAsString();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.EnterUserName(username);
        loginPage.EnterPasswordField(password);
        loginPage.ClickLogin();
        InventoryPage inventoryPage = new InventoryPage(driver);
        JsonArray productsArray=data.getAsJsonArray("Products");
        for (JsonElement Product:productsArray)
        {
            String productName = Product.getAsString();
            inventoryPage.AddProduct(productName);
        }
        inventoryPage.ClickCart();
        CartPage cartPage = new CartPage(driver);
        List<String> actualProducts = cartPage.CartProductNames();
        List<String> expectedProducts = new ArrayList<>();
        for (JsonElement Product : productsArray) {
            expectedProducts.add(Product.getAsString());
        }
        Assert.assertEquals(actualProducts,expectedProducts,"Cart products or their order is incorrect");
    }
    @Test
    @Description("Remove One Product")
    public void verifyremoveproduct(){
        JsonObject data = DataDriven.jsonReader();
        String username = data.getAsJsonObject("validUser").get("username").getAsString();
        String password = data.getAsJsonObject("validUser").get("password").getAsString();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.EnterUserName(username);
        loginPage.EnterPasswordField(password);
        loginPage.ClickLogin();
        InventoryPage inventoryPage = new InventoryPage(driver);
        JsonArray productsArray=data.getAsJsonArray("Products");
        for (JsonElement Product:productsArray)
        {
            String productName = Product.getAsString();
            inventoryPage.AddProduct(productName);
        }
        inventoryPage.ClickCart();
        CartPage cartPage = new CartPage(driver);
        cartPage.ProductRemove();
        cartPage.Shopping();
        Assert.assertTrue(driver.findElement(By.id("remove-sauce-labs-backpack")).getText().equals("Remove"),"Product Is Removed");
        Assert.assertTrue(driver.findElement(By.id("add-to-cart-sauce-labs-bolt-t-shirt")).getText().equals("Add to cart"),"Product Was Not Remove");
        Assert.assertTrue(driver.findElement(By.id("remove-sauce-labs-onesie")).getText().equals("Remove"),"Product Is Removed");
    }
    @Test
    @Description("Verify Cart Total Price")
    public void verifycartprice(){
        JsonObject data = DataDriven.jsonReader();
        String username = data.getAsJsonObject("validUser").get("username").getAsString();
        String password = data.getAsJsonObject("validUser").get("password").getAsString();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.EnterUserName(username);
        loginPage.EnterPasswordField(password);
        loginPage.ClickLogin();
        InventoryPage inventoryPage = new InventoryPage(driver);
        JsonArray productsArray=data.getAsJsonArray("Products");
        double calculatedTotal=0;
        for (JsonElement product : productsArray) {
            String productName = product.getAsString();
            String priceText = inventoryPage.ProductPrice(productName);
            double price = Double.parseDouble(priceText.replace("$", ""));
            calculatedTotal += price;
            inventoryPage.AddProduct(productName);
        }
        inventoryPage.ClickCart();
        CartPage cartPage=new CartPage(driver);
        cartPage.ClickCheckOut();
        cartPage.SendFirstName();
        cartPage.SendLastName();
        cartPage.SendPostalCode();
        cartPage.ClickContinue();
        String itemTotalText = cartPage.ItemTotal();
        double displayedTotal = Double.parseDouble(itemTotalText.replace("Item total:", "").replace("$", "").trim());
        Assert.assertEquals(displayedTotal,calculatedTotal, 0.01, "Cart Item Total is incorrect");
    }
}
