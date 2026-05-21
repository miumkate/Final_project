package api;

import base.GeneratedData;
import io.restassured.response.ValidatableResponse;
import product.ModelProduct;
import product.ProductApi;

public class CreateNewProductApi {

    private String name;

    public void doCreate(String accessToken) {
        ProductApi productApi = new ProductApi();
        GeneratedData generatedData = new GeneratedData();
        ModelProduct modelProduct = generatedData.getNewProduct();
        name = modelProduct.getName();
        ValidatableResponse validatableResponse = productApi.createProduct(modelProduct, accessToken);
        validatableResponse.assertThat().statusCode(201);
    }

    public String getName() {
        return name;
    }
}
