package pages;

import org.openqa.selenium.By;

import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage {

    private final By buttonNoAccount = byXpath("//button[@class='buttonSecondary inButtonText undefined inButtonText' and text()='Нет аккаунта']");
    private final By buttonLogin = byXpath("//button[@class='buttonPrimary inButtonText undefined inButtonText' and text()='Войти']");
    private final By fieldEmail = byName("email");
    private final By fieldPassword = byName("password");

    public void clickButtonNoAccount(){
        $(buttonNoAccount).click();
    }

    public void clickButtonLogin(){
        $(buttonLogin).click();
    }

    public void setEmail(String email){
        $(fieldEmail).setValue(email).click();
    }

    public void setPassword(String password){
        $(fieldPassword).setValue(password).click();
    }
}
