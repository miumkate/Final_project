package pages;

import com.codeborne.selenide.ElementsCollection;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

public class ListingPage {

    private final By buttonDelete = byXpath("//button[@class='buttonSecondary inButtonText undefined inButtonText' and text()='Удалить']");
    private final By buttonEdit = byXpath("//button[@class='buttonSecondary inButtonText undefined inButtonText' and text()='Редактировать объявление']");
    private final String nameOfParentProduct = "description_shell__T6J3Y listing_exDescription__pHaIQ";

    public void clickButtonEdit(){
        $(buttonEdit).click();
    }

    public void clickButtonDelete(){
        $(buttonDelete).click();
    }

    public String getNameOfProduct(){
        ElementsCollection nameOfProduct = $("."+nameOfParentProduct).$$("> h1");
        String nameOfProductResult = nameOfProduct.get(1).getText();
        System.out.println(nameOfProductResult);
        return nameOfProductResult;
    }
}