package com.example;

import io.vertx.core.AbstractVerticle;
import io.vertx.core.Vertx;
import io.vertx.core.Promise;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.Router;

public class MainVerticle extends AbstractVerticle {

    private final AiService ai = new AiService();

    @Override
    public void start(Promise<Void> startPromise) {
        Router router = Router.router(vertx);

        router.post("/ask").handler(ctx -> {
            ctx.request().bodyHandler(body -> {
                String prompt = body.toString();

                ai.ask(prompt)
                        .onSuccess(reply -> {
                            JsonObject json = new JsonObject().put("reply", reply);
                            ctx.response()
                                    .putHeader("Content-Type", "application/json")
                                    .end(json.encode());
                        })
                        .onFailure(err -> {
                            ctx.response()
                                    .setStatusCode(500)
                                    .end(new JsonObject().put("error", err.getMessage()).encode());
                        });
            });
        });

        vertx.createHttpServer()
                .requestHandler(router)
                .listen(8080)
                .onSuccess(s -> {
                    System.out.println("Server running at http://localhost:8080");
                    startPromise.complete();
                })
                .onFailure(startPromise::fail);
    }

    public static void main(String[] args) {
        Vertx.vertx().deployVerticle(new MainVerticle());
    }
}
