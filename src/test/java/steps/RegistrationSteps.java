package steps;

import api.CreateNewUserApi;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import pages.MainPage;
import pages.ProfilePage;
import pages.RegistrationPage;
import base.GeneratedData;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class RegistrationSteps {

    private final RegistrationPage registrationPage = new RegistrationPage();
    private final MainPage mainPage = new MainPage();
    private final LoginPage loginPage = new LoginPage();
    private final GeneratedData getUserData = new GeneratedData();
    private final CreateNewUserApi createNewUser = new CreateNewUserApi();
    private final ProfilePage profilePage = new ProfilePage();
    private String email;

    @Given("the user is on the registration page")
    public void the_user_is_on_the_registration_page(){
        open(mainPage.getBASE_URL());
        mainPage.clickButtonLoginAndRegistration();
        loginPage.clickButtonNoAccount();
        registrationPage.assertPageHeader();
    }

    @When("the user enters correct email, password and one again")
    public void the_user_enters_correct_email_password_and_one_again(){
        email = getUserData.getEmail();
        registrationPage.fillForm(email, getUserData.getPassword());
    }

    @When("the user confirms the registration")
    public void the_user_confirms_the_registration(){
        registrationPage.clickButtonCreateAccount();
    }

    @Then("the user registrations successfully")
    public void the_user_registrations_successfully(){
        mainPage.assertButtonExit();
        assertEquals(email, profilePage.getEmailField());
    }

    @When("the user enters the existing email and password")
    public void the_user_enters_the_existing_email_and_password(){
        createNewUser.doCreate();
        email = createNewUser.getEmail();
        registrationPage.fillForm(
                email,
                createNewUser.getPassword()
        );
    }
    @Then ("the user sees the error message")
    public void the_user_sees_the_error_message(){
        registrationPage.assertErrorMessage();
    }

}
