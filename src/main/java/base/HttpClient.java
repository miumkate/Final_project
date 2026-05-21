package base;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.ErrorLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import product.ModelProduct;

import static io.restassured.RestAssured.given;
import static io.restassured.config.EncoderConfig.encoderConfig;

public class HttpClient {

        private static final String BASE_URL = "https://qa-desk.education-services.ru";

        protected static RequestSpecification baseRequestSpecification(){
            return new RequestSpecBuilder()
                    .setBaseUri(BASE_URL)
                    .addHeader("Content-Type","application/json")
                    .addFilter(new ErrorLoggingFilter())
                    .addFilter(new AllureRestAssured())
                    .build();
        }

    protected static RequestSpecification baseRequestSpecificationFormData() {
        return new RequestSpecBuilder()
                .setBaseUri(BASE_URL)
                .addHeader("Content-Type", "multipart/form-data; boundary=----WebKitFormBoundary0DA0jxOEqUqX5MoV")
                .addFilter(new ErrorLoggingFilter())
                .addFilter(new AllureRestAssured())
                .build()
                .config(RestAssured.config().encoderConfig(encoderConfig().encodeContentTypeAs("multipart/form-data", ContentType.TEXT)));
    }

        protected static ResponseSpecification baseResponseSpecification(){
            return new ResponseSpecBuilder()
                    .build();
        }

        protected ValidatableResponse doPostMultipartsRequest(String path, ModelProduct body, String bearerToken){
            return given()
                    .spec(baseRequestSpecificationFormData())
                    .auth().oauth2(bearerToken)
                    .multiPart("name",body.getName())
                    .multiPart("category", body.getCategory())
                    .multiPart("condition","["+body.getCondition()+"]")
                    .multiPart("city", "["+body.getCity()+"]")
                    .multiPart("description", body.getDescription())
                    .multiPart("price",body.getPrice())
                    .contentType("multipart/form-data; charset=UTF-8")
                    .when()
                    .post(path)
                    .then()
                    .spec(baseResponseSpecification());
        }

        protected ValidatableResponse doPostRequest(String path, Object body){
            return given()
                    .spec(baseRequestSpecification())
                    .body(body)
                    .when()
                    .post(path)
                    .then()
                    .spec(baseResponseSpecification());
        }
}