package com.softserve.academy.service;

import com.softserve.academy.model.User;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegistrationService {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final By SIGN_UP_BUTTON = By.cssSelector(".header_sign-up-btn > span");
    private static final By EMAIL_FIELD = By.id("email");
    private static final By FIRST_NAME_FIELD = By.id("firstName");
    private static final By PASSWORD_FIELD = By.id("password");
    private static final By REPEAT_PASSWORD_FIELD = By.id("repeatPassword");
    private static final By SUBMIT_BUTTON = By.cssSelector(".greenStyle");
    private static final By SUCCESS_MESSAGE = By.cssSelector(".mdc-snackbar__label");

    public RegistrationService(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    private String generateUniqueEmail(String email) {
        return "test" + UUID.randomUUID().toString().substring(0, 8) + email;
    }

    public void openRegistrationModal() {
        wait.until(ExpectedConditions.elementToBeClickable(SIGN_UP_BUTTON)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(EMAIL_FIELD));
    }

    public void fillRegistrationForm(User user) {
        enterText(EMAIL_FIELD, user.getEmail());
        enterText(FIRST_NAME_FIELD, user.getName());
        enterText(PASSWORD_FIELD, user.getPassword());
        enterText(REPEAT_PASSWORD_FIELD, user.getPassword());
    }

    public void submitRegistration() {
        WebElement btnSubmit = wait.until(ExpectedConditions.elementToBeClickable(SUBMIT_BUTTON));
        if (btnSubmit.isEnabled()) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnSubmit);
        }
    }

    public String getSuccessMessageText() {

        WebElement successMessage =
                wait.until(ExpectedConditions.visibilityOfElementLocated(SUCCESS_MESSAGE));

        String text = successMessage.getText();

        wait.until(ExpectedConditions.invisibilityOf(successMessage));

        return text;
    }

    public void enterText(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    public void registerUser(User user) {
        openRegistrationModal();
        fillRegistrationForm(user);
        submitRegistration();
    }

}
