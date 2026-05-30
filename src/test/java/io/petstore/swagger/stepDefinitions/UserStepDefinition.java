package io.petstore.swagger.stepDefinitions;

import io.cucumber.java.en.*;
import io.petstore.swagger.questions.pet.ResponseServerCode;
import io.petstore.swagger.tasks.user.CreateUserTask;
import io.petstore.swagger.tasks.user.GetUserTask;
import io.petstore.swagger.tasks.user.UpdateUserTask;
import io.petstore.swagger.utils.ExcelReader;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;

import java.util.Map;

import static io.petstore.swagger.constants.Constants.URL_BASE_PET;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class UserStepDefinition {

    private Actor user = Actor.named("user")
            .whoCan(CallAnApi.at(URL_BASE_PET));

    private Map<String, String> data;

    @Given("I load user data from excel")
    public void loadExcelData() {

        data = ExcelReader.readRow(
                "src/test/resources/data/UserData.xlsx",
                "User",
                1
        );
    }

    @When("I create the user using excel data")
    public void createUser() {

        user.attemptsTo(
                CreateUserTask.fromUser(
                        "/user",
                        data.get("id"),
                        data.get("username"),
                        data.get("name")
                )
        );
    }

    @When("I get the user using excel data")
    public void getUser() {

        user.attemptsTo(
                GetUserTask.fromUser(
                        "/user",
                        data.get("username")
                )
        );
    }

    @When("I update the user using excel data")
    public void updateUser() {

        user.attemptsTo(
                UpdateUserTask.fromUser(
                        "/user",
                        data.get("username"),
                        data.get("id"),
                        data.get("newName")
                )
        );
    }

    @Then("I validate the response code {int}")
    public void validateCode(int code) {

        user.should(
                seeThat(ResponseServerCode.was(), equalTo(code))
        );
    }
}