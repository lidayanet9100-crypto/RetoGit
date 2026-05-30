package io.petstore.swagger.tasks.user;

import io.petstore.swagger.models.user.UserModel;
import io.petstore.swagger.questions.user.BuildUser;
import io.restassured.http.ContentType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Post;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class CreateUserTask implements Task {

    private final String endPoint;
    private final String id;
    private final String username;
    private final String name;

    public CreateUserTask(String endPoint, String id, String username, String name) {
        this.endPoint = endPoint;
        this.id = id;
        this.username = username;
        this.name = name;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        UserModel user = actor.asksFor(
                BuildUser.was(id, username, name)
        );

        actor.attemptsTo(
                Post.to(endPoint).with(
                        req -> req
                                .contentType(ContentType.JSON)
                                .body(user)
                )
        );
    }

    public static CreateUserTask fromUser(String endPoint, String id, String username, String name){
        return instrumented(CreateUserTask.class, endPoint, id, username, name);
    }
}
