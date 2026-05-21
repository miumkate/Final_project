package user;

import base.HttpClient;
import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;

public class UserApi extends HttpClient {

    private static final String PATH_REGISTER_USER = "/api/signup";
    private static final String PATH_LOGIN_USER = "/api/signin";


    @Step("Авторизация пользователя")
    public ValidatableResponse loginUser(ModelUser user){
        return doPostRequest(PATH_LOGIN_USER,user);
    }

    @Step("Создание пользователя")
    public ValidatableResponse createUser(ModelUser newUser){
        return doPostRequest(PATH_REGISTER_USER,newUser);
    }
}
