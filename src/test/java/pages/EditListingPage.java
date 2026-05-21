package pages;

import com.codeborne.selenide.Condition;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selectors.byName;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

public class EditListingPage {

    private final By fieldNameProduct = byName("name");
    private final By fieldDescriptionProduct = byName("description");
    private final By fieldPriceProduct = byName("price");
    private final By buttonSaveEditing = byXpath("//button[@class='buttonPrimary inButtonText undefined inButtonText' and text()='Сохранить изменения']");


    private void updateField(By fieldBy){
        $(fieldBy).scrollIntoView(false);
        $(fieldBy).should(Condition.visible);
        String currentValue = $(fieldBy).getValue();
        $(fieldBy).setValue(currentValue + " UDPATE");
    }

    public void setUpdateFieldNameProduct(){
        updateField(fieldNameProduct);
    }

    public void setUpdateFieldDescriptionProduct(){
        updateField(fieldDescriptionProduct);
    }

    public void setUpdateFieldPriceProduct(){
        String currentValue = $(fieldPriceProduct).getValue();
        $(fieldPriceProduct).setValue(currentValue + "444");
    }

    public void updateFieldNameDescriptionPrice(){
        setUpdateFieldNameProduct();
        setUpdateFieldDescriptionProduct();
        setUpdateFieldPriceProduct();
    }

    public void clickButtonSaveEditing(){
        $(buttonSaveEditing).click();
    }
}
