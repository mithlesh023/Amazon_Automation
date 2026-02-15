package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;

    By signInBtn = By.id("nav-link-accountList");
    By email = By.id("ap_email");
    By continueBtn = By.id("continue");

    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    public void clickSignIn(){
        driver.findElement(signInBtn).click();
    }

    public void enterEmail(String mail){
        driver.findElement(email).sendKeys(mail);
    }

    public void clickContinue(){
        driver.findElement(continueBtn).click();
    }
}
