package io.petstore.swagger.tasks.user;

import io.petstore.swagger.models.user.UserModel;
import io.petstore.swagger.questions.user.BuildUser;
import io.restassured.http.ContentType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Put;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class UpdateUserTask implements Task {

    private final String endPoint;
    private final String username;
    private final String id;
    private final String name;

    public UpdateUserTask(String endPoint, String username, String id, String name) {
        this.endPoint = endPoint;
        this.username = username;
        this.id = id;
        this.name = name;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        UserModel user = actor.asksFor(
                BuildUser.was(id, username, name)
        );

        actor.attemptsTo(
                Put.to(endPoint + "/" + username).with(
                        req -> req
                                .contentType(ContentType.JSON)
                                .body(user)
                )
        );
    }

    public static UpdateUserTask fromUser(String endPoint, String username, String id, String name){
        return instrumented(UpdateUserTask.class, endPoint, username, id, name);
    }
}
