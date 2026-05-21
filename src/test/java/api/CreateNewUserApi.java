package api;

import io.restassured.response.ValidatableResponse;
import base.GeneratedData;
import user.ModelUser;
import user.UserApi;

public class CreateNewUserApi {

    private String password;
    private String email;
    private String accessToken;

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getAccessToken() {
        return
                accessToken.substring(accessToken.indexOf(':') + 1, accessToken.lastIndexOf(']'));
    }

    public void doCreate(){
        UserApi userApi = new UserApi();
        GeneratedData newUserData = new GeneratedData();
        ModelUser user = newUserData.getNewUser();
        password = user.getPassword();
        email = user.getEmail();
        ValidatableResponse validatableResponse = userApi.createUser(user);
        validatableResponse.assertThat().statusCode(201);
        accessToken = validatableResponse.extract().jsonPath().getString("access_token");
    }
}
