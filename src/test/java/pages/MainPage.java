package pages;

import com.codeborne.selenide.Condition;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.$;


public class MainPage extends PageMethods{

    private final By buttonLoginAndRegistration = byXpath("//button[@class='buttonSecondary inButtonText undefined inButtonText' and text()='Вход и регистрация']");
    private final By buttonExit = byText("Выйти");
    private final By buttonToProfile = byClassName("circleSmall");

    public void clickButtonToProfile(){
        $(buttonToProfile).scrollIntoView(false);
        $(buttonToProfile).should(Condition.visible);
        $(buttonToProfile).click();
    }

    public void clickButtonLoginAndRegistration(){
        $(buttonLoginAndRegistration).click();
    }

    public void assertButtonExit(){
        $(buttonExit).shouldBe(Condition.visible);
    }
}