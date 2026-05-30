package io.petstore.swagger.questions.user;

import io.petstore.swagger.models.user.UserModel;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class BuildUser implements Question<UserModel> {

    private final String id;
    private final String username;
    private final String name;

    public BuildUser(String id, String username, String name) {
        this.id = id;
        this.username = username;
        this.name = name;
    }

    @Override
    public UserModel answeredBy(Actor actor) {
        return UserModel.builder()
                .id(Integer.parseInt(id))
                .username(username)
                .firstName(name)
                .lastName("Default")
                .email(username + "@test.com")
                .password("1234")
                .phone("123456789")
                .userStatus(1)
                .build();
    }
    public static BuildUser was(String id, String username, String name){
        return new BuildUser(id, username, name);
    }
}