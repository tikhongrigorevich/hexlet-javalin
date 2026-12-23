package org.example.hexlet;

import io.javalin.Javalin;

public class HelloWorld {
    public static void main(String[] args) {
        // Создаем приложение
        var app =
                Javalin.create(
                        config -> {
                            config.bundledPlugins.enableDevLogging();
                            // Описываем, что загрузится по адресу /
                            config.routes.get("/", ctx -> ctx.result("Hello World"));
                            config.routes.get("/users", ctx -> ctx.result("GET /users"));
                            config.routes.post("/users", ctx -> ctx.result("POST /users"));
                            config.routes.get("/hello", ctx -> {
                                var page = ctx.queryParamAsClass("name", String.class).getOrDefault("World");
                                ctx.result("Hello, " + page + "!");
                            });
                            config.routes.get("/users/{id}/post/{postId}", ctx -> {
                                var id = ctx.pathParamAsClass("id", Long.class).get();
                                var postId = ctx.pathParamAsClass("postId", Long.class).get();
                                ctx.result("User ID " + id + " Post ID " + postId);
                                    });
                        });
        app.start(7070); // Стартуем веб-сервер
    }
}
