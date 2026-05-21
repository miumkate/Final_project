package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Description;
import pages.ListingPage;
import pages.ProfilePage;

public class DeleteListingSteps {

    private final ListingPage listingPage = new ListingPage();
    private final ProfilePage profilePage = new ProfilePage();
    private String nameOfProduct;

    @When("the user deletes the ad")
    @Description("the user deletes the ad")
    public void the_user_deletes_the_ad() {
        nameOfProduct = listingPage.getNameOfProduct();
        listingPage.clickButtonDelete();
        System.out.println(("the user deletes the ad"));
    }

    @Then("the user sees the ad is deleted")
    public void the_user_sees_the_ad_is_deleted(){
        profilePage.findProductByNameAfterDelete(nameOfProduct);
    }


}
