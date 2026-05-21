package product;

import base.HttpClient;
import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;

public class ProductApi extends HttpClient {

    private static final String PATH_CREATE_PRODUCT = "/api/create-listing";

    @Step("Добавить новый товар")
    public ValidatableResponse createProduct(ModelProduct newProduct, String token){
        return doPostMultipartsRequest(PATH_CREATE_PRODUCT, newProduct,token);
    }
}
