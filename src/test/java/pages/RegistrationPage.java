package pages;

import com.codeborne.selenide.Condition;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.$;


public class RegistrationPage {

    private final By registrationHeader = byTagName("h1");
    private final By fieldEmail = byName("email");
    private final By fieldPassword = byName("password");
    private final By fieldSubmitPassword = byName("submitPassword");
    private final By buttonCreateAccount = byXpath("//button[@class='buttonPrimary inButtonText undefined inButtonText' and text() = 'Создать аккаунт' ]");
    private final By errorMessage = byXpath("//span[@class='input_span__yWPqB' and text() = 'Ошибка']");

    public void assertPageHeader(){
        $(registrationHeader).should(Condition.text("Зарегистрироваться"));
    }

    public void clickButtonCreateAccount(){
        $(buttonCreateAccount).click();
    }

    public void fillForm(String email, String password){
        $(fieldEmail).setValue(email);
        $(fieldPassword).setValue(password);
        $(fieldSubmitPassword).setValue(password);
    }

    public void assertErrorMessage(){
        $(errorMessage).should(Condition.visible);
    }
}
