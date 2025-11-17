package com.example.framework.steps;

import com.example.framework.api.ApiClient;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import org.testng.Assert;

public class ApiSteps {

    private final ApiClient apiClient = new ApiClient();
    private Response response;

    @When("User fetches user details with id {int}")
    public void userFetchesUserDetailsWithId(int userId) {
        response = apiClient.getUser(userId);
    }

    @Then("User should receive status code {int}")
    public void userShouldReceiveStatusCode(int statusCode) {
        Assert.assertEquals(response.getStatusCode(), statusCode);
    }

    @And("User name should be {string}")
    public void userNameShouldBe(String expectedName) {
        String actualName = response.jsonPath().getString("name");
        Assert.assertEquals(actualName, expectedName, "User name mismatch!");
    }

    @When("User creates a new post with title {string} and body {string}")
    public void userCreatesANewPost(String title, String body) {
        response = apiClient.createPost(title, body, 1);
    }

    @Then("The post should be created successfully")
    public void thePostShouldBeCreatedSuccessfully() {
        Assert.assertEquals(response.getStatusCode(), 201, "Post creation failed!");
        Assert.assertNotNull(response.jsonPath().getString("id"), "Post ID is missing!");
    }
}
