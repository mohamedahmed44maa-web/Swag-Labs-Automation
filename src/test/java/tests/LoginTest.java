package tests;

import base.BaseTest;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import com.google.gson.JsonObject;
import data.DataDriven;

public class LoginTest extends BaseTest {
    @Test
    @Description("Verify Successful Login")
    public void verifylogin(){
        JsonObject data = DataDriven.jsonReader();
        String username = data.getAsJsonObject("validUser").get("username").getAsString();
        String password = data.getAsJsonObject("validUser").get("password").getAsString();
        LoginPage loginPage=new LoginPage(driver);
        loginPage.EnterUserName(username);
        loginPage.EnterPasswordField(password);
        loginPage.ClickLogin();
        Assert.assertTrue(driver.getCurrentUrl().contains("/inventory.html"),"Error");
    }
    @Test
    @Description("Verify Invalid Login")
    public void verifyInvalidLogin(){
        JsonObject data = DataDriven.jsonReader();
        String username = data.getAsJsonObject("invalidUser").get("username").getAsString();
        String password = data.getAsJsonObject("invalidUser").get("password").getAsString();
        LoginPage loginPage=new LoginPage(driver);
        loginPage.EnterUserName(username);
        loginPage.EnterPasswordField(password);
        loginPage.ClickLogin();
        String actualError = loginPage.ErrorMessage();
        Assert.assertTrue(actualError.contains("Username and password do not match"),"Error");
    }
    @Test
    @Description("Verify Login Without Password")
    public void verifyLoginWithoutPassword(){
        JsonObject data = DataDriven.jsonReader();
        String username = data.getAsJsonObject("withoutPassword").get("username").getAsString();
        String password = data.getAsJsonObject("withoutPassword").get("password").getAsString();
        LoginPage loginPage=new LoginPage(driver);
        loginPage.EnterUserName(username);
        loginPage.EnterPasswordField(password);
        loginPage.ClickLogin();
        String actualError = loginPage.ErrorMessage();
        Assert.assertTrue(actualError.contains("Password is required"),"Error");
    }
}
