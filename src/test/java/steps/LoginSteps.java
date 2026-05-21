package steps;

import io.cucumber.java.en.Then;
import pages.MainPage;

public class LoginSteps {

    MainPage mainPage = new MainPage();

    @Then("the user logs successfully")
    public void the_user_logs_successfully(){
        mainPage.assertButtonExit();
    }
}
