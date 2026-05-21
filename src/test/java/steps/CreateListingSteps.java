package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CreateListingPage;
import pages.ProfilePage;

public class CreateListingSteps {

    private final ProfilePage profilePage = new ProfilePage();
    private final CreateListingPage createListingPage = new CreateListingPage();
    private String nameOfProduct;

    @When("the user add a new ad")
    public void the_user_adds_a_new_ad (){
        profilePage.clickButtonCreateLisiting();
    }

    @When("the user enters correct information about the product")
    public void the_user_enters_correct_information_about_the_product (){
        nameOfProduct = createListingPage.fillNewAdForm();
    }

    @When("the user confirms the creation of the ad")
    public void the_user_confirms_the_creation_of_the_ad (){
        createListingPage.clickButtonPublic();
    }

    @Then("the user sees the adding ad")
    public void the_user_sees_the_adding_ad(){
        profilePage.findProductByNameAfterAdd(nameOfProduct);
    }
}
