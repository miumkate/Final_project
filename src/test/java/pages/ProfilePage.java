package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selectors.byName;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProfilePage {

    private final By buttonCreateLisiting = byXpath("//button[@class='buttonPrimary inButtonText undefined inButtonText' and text()='Разместить объявление']");
    private final String cardDescription = "description";
    private final By emailField = byName("email");
    private final By listOfProduct = byXpath("//h1[text()='Мои объявления']");

    public By getCardOfProduct(String nameProduct) {
        String cardNameProduct = String.format("//h2[@class='h2' and text()='%s']", nameProduct);
        return byXpath(cardNameProduct);
    }

    public void clickButtonEditListing(String nameProduct){
        By elementCardProductByName = getCardOfProduct(nameProduct);
        $(elementCardProductByName).click();
    }

    public void clickButtonCreateLisiting(){
        $(buttonCreateLisiting).click();
    }

    public void findProductByNameAfterDelete(String nameOfProduct){
        $(listOfProduct).scrollIntoView(false);
        $(listOfProduct).should(Condition.visible);

        By elementCardProductByName = getCardOfProduct(nameOfProduct);
        $(elementCardProductByName).shouldNotBe(Condition.exist);
    }

    public void findProductByNameAfterEdit(String nameOfProduct){
        $(listOfProduct).scrollIntoView(false);
        $(listOfProduct).should(Condition.visible);
        ElementsCollection cardDescriptions = $("."+cardDescription).$$("> h2");
        String updatedNameProduct = cardDescriptions.get(1).getText();
        assertTrue(updatedNameProduct.contains(nameOfProduct));
    }

    public void findProductByNameAfterAdd(String nameOfProduct){
        $(listOfProduct).scrollIntoView(false);
        $(listOfProduct).should(Condition.visible);
        By elementCardProductByName = getCardOfProduct(nameOfProduct);
        $(elementCardProductByName).should(Condition.exist);
    }

    public String getEmailField() {
        return $(emailField).getValue();
    }
}