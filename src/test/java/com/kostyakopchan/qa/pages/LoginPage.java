package com.kostyakopchan.qa.pages;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    protected WebDriver driver;

    @FindBy(id = "user-name")
    private WebElement usernameInput;

    @FindBy(css = "#password")
    private WebElement passwordInput;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessageBox;

    public LoginPage(WebDriver webDriver) {
        this.driver = webDriver;
        PageFactory.initElements(webDriver, this);
    }

    @Step("Ввод имени пользователя")
    public void enterUsername(String username) {
        usernameInput.clear();
        usernameInput.sendKeys(username);
    }

    @Step("Ввод пароля")
    public void enterPassword(String password) {
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    @Step("Нажатие на кнопку LogIn")
    public void clickLoginButton() {
        loginButton.click();
    }

    @Step("Логин с переданными именем пользователя и пароля")
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    @Step("Получение сообщения об ошибки со страницы")
    public String getErrorMessage() {
        if (errorMessageBox.isDisplayed()) {
            return errorMessageBox.getText();
        }
        return "";
    }

    @Step("Проверка загрузки страницы логина")
    public boolean isLoginPageLoaded() {
        return loginButton.isDisplayed();
    }

}
