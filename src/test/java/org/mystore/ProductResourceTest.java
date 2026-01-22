package org.mystore;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.RestAssured;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import org.junit.jupiter.api.Test;

import static org.hamcrest.CoreMatchers.equalTo;
@QuarkusTest
class ProductResourceTest {

    @Test
    void getAllProduct() {
        RestAssured.given()
                .when()
                .get("/product")
                .then()
                .statusCode(200)
                .body("size()", equalTo(3));
    }
}