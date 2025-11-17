package com.example.framework.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ApiClient {
    private static final String BASE_URL = "https://jsonplaceholder.typicode.com";

    public Response getUser(int userId) {
        return RestAssured
                .given()
                .baseUri(BASE_URL)
                .when()
                .get("/users/" + userId)
                .then()
                .extract().response();
    }

    public Response createPost(String title, String body, int userId) {
        return RestAssured
                .given()
                .baseUri(BASE_URL)
                .header("Content-type", "application/json; charset=UTF-8")
                .body("{\"title\": \"" + title + "\", \"body\": \"" + body + "\", \"userId\": " + userId + "}")
                .when()
                .post("/posts")
                .then()
                .extract().response();
    }
}
