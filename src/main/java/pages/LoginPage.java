package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class LoginPage {
    public WebDriver driver;
    public WebDriverWait wait;
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    //Locators
    By UserNameField = By.id("user-name");
    By PasswordField = By.id("password");
    By LoginButtonField = By.id("login-button");
    By errorMessage = By.cssSelector("[data-test='error']");

    //Methods
    public void EnterUserName(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(UserNameField)).sendKeys(username);
    }

    public void EnterPasswordField(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(PasswordField)).sendKeys(password);
    }

    public void ClickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(LoginButtonField)).click();
    }
    public String ErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText();
    }
}
