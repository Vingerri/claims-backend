package ru.diploma.claims.controller;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;

import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;

@QuarkusTest
class ClaimResourceTest {
    @Test
    void listsSeededClaims() {
        given().when().get("/api/requests").then().statusCode(200).body("size()", greaterThanOrEqualTo(6));
    }

    @Test
    void createsUpdatesAndDeletesClaim() {
        String id = given().contentType(ContentType.JSON)
                .body("""
                        {"title":"Проверка API","category":"Авто","amount":12000,"customer":"Тестовый клиент","description":"Тестовое описание"}
                        """)
                .when().post("/api/requests").then().statusCode(201).body("status", equalTo("new")).extract().path("id");

        given().contentType(ContentType.JSON).body("{\"status\":\"review\"}")
                .when().patch("/api/requests/{id}/status", id).then().statusCode(200).body("status", equalTo("review"));
        given().when().delete("/api/requests/{id}", id).then().statusCode(204);
        given().when().get("/api/requests/{id}", id).then().statusCode(404);
    }

    @Test
    void rejectsInvalidCategory() {
        given().contentType(ContentType.JSON)
                .body("""
                        {"title":"Проверка API","category":"Неизвестная","amount":12000,"customer":"Тестовый клиент","description":"Тестовое описание"}
                        """)
                .when().post("/api/requests").then().statusCode(400);
    }
}
