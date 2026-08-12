package tests;

import base.BaseTest;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import jdk.jfr.Description;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;
import data.DataDriven;

import java.util.ArrayList;
import java.util.List;

public class CartTest extends BaseTest {
    @Test
    @Description("Verify Social Links")
    public void verifylinks(){
        JsonObject data = DataDriven.jsonReader();
        String username = data.getAsJsonObject("validUser").get("username").getAsString();
        String password = data.getAsJsonObject("validUser").get("password").getAsString();
        LoginPage loginPage=new LoginPage(driver);
        loginPage.EnterUserName(username);
        loginPage.EnterPasswordField(password);
        loginPage.ClickLogin();
        InventoryPage inventoryPage = new InventoryPage(driver);
        CartPage cartPage =new CartPage(driver);
        String originalWindow = driver.getWindowHandle();
        inventoryPage.ClickLinkedin();
        for (String window : driver.getWindowHandles()) {
            if (!window.equals(originalWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
        Assert.assertTrue(driver.getCurrentUrl().contains("linkedin"),"Error");
        driver.close();
        driver.switchTo().window(originalWindow);
        inventoryPage.ClickTwitter();
        for (String window : driver.getWindowHandles()) {
            if (!window.equals(originalWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
        Assert.assertTrue(driver.getCurrentUrl().contains("x.com"), "Error");
        driver.close();
        driver.switchTo().window(originalWindow);
        inventoryPage.ClickFacebook();
        for (String window : driver.getWindowHandles()) {
            if (!window.equals(originalWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
        Assert.assertTrue(driver.getCurrentUrl().contains("facebook"),"Error");
        driver.close();
        driver.switchTo().window(originalWindow);
    }
    @Test
    @Description("Verify Cart Is Empty")
    public void verifycartempty(){
        JsonObject data = DataDriven.jsonReader();
        String username = data.getAsJsonObject("validUser").get("username").getAsString();
        String password = data.getAsJsonObject("validUser").get("password").getAsString();
        LoginPage loginPage=new LoginPage(driver);
        loginPage.EnterUserName(username);
        loginPage.EnterPasswordField(password);
        loginPage.ClickLogin();
        CartPage cartPage =new CartPage(driver);
        cartPage.ClickCart();
        Assert.assertTrue(cartPage.CartIsEmpty(),"Cart should be empty");
    }
    @Test
    @Description("Verify Checkout With an Empty Cart Will Lead to Error")
    public void verifyemptycheckout(){
        JsonObject data = DataDriven.jsonReader();
        String username = data.getAsJsonObject("validUser").get("username").getAsString();
        String password = data.getAsJsonObject("validUser").get("password").getAsString();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.EnterUserName(username);
        loginPage.EnterPasswordField(password);
        loginPage.ClickLogin();
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.ClickCart();
        CartPage cartPage=new CartPage(driver);
        cartPage.ClickCheckOut();
        Assert.assertTrue(driver.findElements(By.id("first-name")).isEmpty(),"Checkout form was displayed with cart empty");
    }
    @Test
    @Description("Verify Cart State After Login/Logout")
    public void verifycartstate(){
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
        inventoryPage.ClickLogOut();
        loginPage.EnterUserName(username);
        loginPage.EnterPasswordField(password);
        loginPage.ClickLogin();
        inventoryPage.ClickCart();
        CartPage cartPage=new CartPage(driver);
        List<String> actualProducts = cartPage.CartProductNames();
        List<String> expectedProducts = new ArrayList<>();
        for (JsonElement Product : productsArray) {
            expectedProducts.add(Product.getAsString());
        }
        Assert.assertEquals(actualProducts,expectedProducts,"Cart products or their order is incorrect");
    }
}