package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Description;
import pages.EditListingPage;
import pages.ListingPage;
import pages.ProfilePage;

public class EditListingSteps{

    private final ListingPage listingPage = new ListingPage();
    private final EditListingPage editListingPage = new EditListingPage();
    private final ProfilePage profilePage = new ProfilePage();
    private String nameOfProduct;


    @When("the user edits the product information")
    @Description("the user edits the product information")
    public void the_user_edits_product_information(){
        nameOfProduct = listingPage.getNameOfProduct();
        listingPage.clickButtonEdit();
        System.out.println("the user edits the product information");
        editListingPage.updateFieldNameDescriptionPrice();
    }

    @When("the used saves the changes")
    public void the_user_saves_changes(){
        editListingPage.clickButtonSaveEditing();
    }

    @Then("the user sees the editing ad")
    public void the_user_sees_the_editing_ad(){
        profilePage.findProductByNameAfterEdit(nameOfProduct);
    }


}
