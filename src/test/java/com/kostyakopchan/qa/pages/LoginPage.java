package com.kostyakopchan.qa.pages;
import com.kostyakopchan.qa.base.BaseTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BaseTest {
    protected WebDriver webDriver;

    @FindBy(id="user-name")
    private WebElement usernameInput;

    @FindBy(css="#password")
    private WebElement passwordInput;

    @FindBy(xpath="//*[@id=\"login-button\"]")
    private WebElement loginButton;

    @FindBy(css="#login_button_container > div > form > div.error-message-container.error")
    private WebElement errorMessageBox;

    public LoginPage(WebDriver webDriver) {
        this.webDriver = webDriver;
        PageFactory.initElements(webDriver, this);
    }

    public WebElement getUsernameInput() {
        return usernameInput;
    }

    public WebElement getPasswordInput() {
        return passwordInput;
    }

    public WebElement getLoginButton() {
        return loginButton;
    }

    public WebElement getErrorMessageBox() {
        return errorMessageBox;
    }

    public void enterUsername(String username) {
        WebElement input = getUsernameInput();
        input.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement input = getPasswordInput();
        input.sendKeys(password);
    }

    public void clickLoginButton() {
        WebElement button = getLoginButton();
        button.click();
    }

    public void login(String username, String password) {
        WebElement inputUsername = getUsernameInput();
        WebElement inputPassword = getPasswordInput();
        WebElement loginButton = getLoginButton();

        inputUsername.sendKeys(username);
        inputPassword.sendKeys(password);
        loginButton.click();
    }

    public String getErrorMessage() {
        WebElement errorMessageBox = getErrorMessageBox();

        return errorMessageBox.getText();
    }

}
