package by.onliner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PageObject {
    private final String ENTER_BUTTON = "//a[@class=\"auth-bar__item auth-bar__item--text\"]";
    private final String URL = "https://www.onliner.by/";
    private final String COPYRIGHT_TEXT = "//div[@class=\"footer-style__copy\"]";
    private final String AUTH_FORM_TITLE = "//div[@class=\"auth-form__title auth-form__title_middle auth-form__title_condensed\"]";
    private final String AUTH_BUTTON = "//button[@class=\"auth-button auth-button_primary auth-button_middle auth-form__button auth-form__button_width_full\"]";
    private final String ERROR_TEXT = "//div[@class=\"auth-form__description auth-form__description_error auth-form__description_base auth-form__description_condensed-other\"]";
    private final String PHONE_INPUT = "//input[@name=\"phone\"]";

    private WebDriver driver;

    public PageObject() {
        driver = new ChromeDriver();
    }

    public void clickEnterButton() {
        driver.findElement(By.xpath(ENTER_BUTTON)).click();
    }

    public void openPage() {
        driver.get(URL);
    }

    public void closePage() {
        driver.quit();
    }

    public String getCopyrightText() {
        return driver.findElement(By.xpath(COPYRIGHT_TEXT)).getText();
    }

    public String getAuthFormTitle() {
        return driver.findElement(By.xpath(AUTH_FORM_TITLE)).getText();
    }

    public void fillPhoneInput(String phoneNumber) {
        driver.findElement(By.xpath(PHONE_INPUT)).sendKeys(phoneNumber);
    }

    public void clickAuthButton() {
        driver.findElement(By.xpath(AUTH_BUTTON)).click();
    }

    public String getErrorText() {
        return driver.findElement(By.xpath(ERROR_TEXT)).getText();
    }
}
