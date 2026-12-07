
package com.devops;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;

@QuarkusTest
public class GreetingResourceTest {

    @Test
    public void testHomeEndpoint() {
        given()
          .when().get("/")
          .then()
             .statusCode(200)
             .body("message", is("Welcome to DevOps Demo!"));
    }

    @Test
    public void testHealthEndpoint() {
        given()
          .when().get("/health")
          .then()
             .statusCode(200)
             .body("status", is("UP"));
    }
}
