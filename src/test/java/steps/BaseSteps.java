package steps;

import com.codeborne.selenide.Selenide;
import api.CreateNewProductApi;
import api.CreateNewUserApi;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.LoginPage;
import pages.MainPage;
import pages.ProfilePage;

import static com.codeborne.selenide.Selenide.open;

public class BaseSteps {

    MainPage mainPage = new MainPage();
    LoginPage loginPage = new LoginPage();
    ProfilePage profilePage = new ProfilePage();
    CreateNewUserApi createNewUser = new CreateNewUserApi();
    CreateNewProductApi createNewProduct = new CreateNewProductApi();

    @Given("the user has a valid account")
    public void the_user_has_a_valid_account(){
        createNewUser.doCreate();
    }

    @Given("the user has a valid account and adding product")
    public void the_user_has_a_valid_account_and_adding_product(){
        createNewUser.doCreate();
        String accessToken = createNewUser.getAccessToken();
        createNewProduct.doCreate(accessToken);
    }

    @When("the user is on the main page")
    public void the_user_is_on_the_main_page(){
        open(mainPage.getBASE_URL());
    }

    @When("the user logs in with correct email and password")
    public void the_user_logs_in_with_correct_email_and_password(){
        mainPage.clickButtonLoginAndRegistration();
        loginPage.setEmail(createNewUser.getEmail());
        loginPage.setPassword(createNewUser.getPassword());
        loginPage.clickButtonLogin();
    }

    @When("the user is on the profile page")
    public void the_user_is_on_the_profile_page(){
        mainPage.clickButtonToProfile();
    }

    @When("the user selects the ad")
    public void the_user_selects_the_ad(){
        profilePage.clickButtonEditListing(createNewProduct.getName());

    }

    @After
    public void hookCloseBrowser() {
        Selenide.closeWebDriver();
    }
}