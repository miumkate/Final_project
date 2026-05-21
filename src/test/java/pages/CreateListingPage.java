package pages;

import com.codeborne.selenide.Condition;
import org.openqa.selenium.By;
import base.GeneratedData;

import static com.codeborne.selenide.Selectors.byName;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

public class CreateListingPage {

    private final By pageHeader = byXpath("//h1[@class='hi createListing_title__IFtFs']");
    private final By categoryProduct = byXpath("//button[@class='dropDownMenu_arrowDown__pfGL1 dropDownMenu_noDefault__wSKsP']");
    private final By fieldNameProduct = byName("name"); //By.xpath("//input[@class='input_inputStandart__JweLZ spanGlobal' and @name='name']");
    private final By fieldDescriptionProduct = byXpath("//textarea[@name='description']");
    private final By fieldPriceProduct = byName("price");
    private final By buttonPublic = byXpath("//button[@class='buttonPrimary inButtonText undefined inButtonText' and text()='Опубликовать']");

    public By getCategoryNameProduct(String nameCategory) {
        String categoryNameProduct = String.format("//span[@class='undefined dropDownMenu_textColor__Nyo8k' and text()='%s']", nameCategory);
        return byXpath(categoryNameProduct);
    }

    public void clickCategoryProduct() {
        $(categoryProduct).click();
    }

    public String fillNewAdForm(){

        GeneratedData generatedData = new GeneratedData();
        // Название товара
        String productName = generatedData.getNameOfProduct();
        $(fieldNameProduct).setValue(productName);

        // Выбор категории товара
        clickCategoryProduct();

        By categoryNameProduct = getCategoryNameProduct(generatedData.getCategory());
        $(categoryNameProduct).scrollIntoView(false);
        $(categoryNameProduct).parent().click();

        // Описание товара
        $(fieldDescriptionProduct).scrollIntoView(false);
        $(fieldDescriptionProduct).should(Condition.visible);
        $(fieldDescriptionProduct).setValue(generatedData.getDescriptionOfProduct());

        // Стоимость товара
        $(fieldPriceProduct).scrollIntoView(false);
        $(fieldPriceProduct).should(Condition.visible);
        $(fieldPriceProduct).setValue(generatedData.getCostOfProduct());

        return productName;
    }

    public void clickButtonPublic(){
        $(buttonPublic).click();
    }

}