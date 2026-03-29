package net.vproject;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class SomePageResourceTest {
    @Test
    void testHelloEndpoint() {
        given()
          .when().get("/some-page")
          .then()
             .statusCode(200);
            // .body(containsString("Hello RESTEasy"));
    }

}