package dev.juntralala;

import java.util.Map.Entry;

import io.vertx.core.MultiMap;
import io.vertx.core.Vertx;
import io.vertx.core.http.HttpMethod;
import io.vertx.core.json.JsonObject;
import io.vertx.core.net.SocketAddress;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.handler.SessionHandler;
import io.vertx.ext.web.sstore.LocalSessionStore;

public class Main {
    public static void main(String[] args) {
        var vertx = Vertx.vertx();
        var router = Router.router(vertx);
        router.route().handler(
            SessionHandler.create(LocalSessionStore.create(vertx))
                .setSessionCookieName("vertx_web_SID")
        );
        router.route(HttpMethod.GET, "/")
            .handler(ctx -> {
                ctx.response()
                    .putHeader("X-Info", "Hello")
                    .end("Hello");
        });
        router.route(HttpMethod.GET, "/sapa")
            .handler(ctx -> {
                String name = ctx.request().getParam("name", "");
                ctx.response()
                    .putHeader("X-Info", "Sapa")
                    .end("Hai " + name);
        });
        router.route(HttpMethod.GET, "/sesi")
            .handler(ctx -> {
                MultiMap params =  ctx.request().params();
                ctx.response().putHeader("X-Info", "Sesi");
                for (Entry<String, String> param : params.entries()) {
                    ctx.session().put(param.getKey(), param.getValue());
                }
                ctx.end(new JsonObject(ctx.session().data()).encode());
        });
        router.route(HttpMethod.GET, "/sessions")
            .handler(ctx -> {
                // redirect internal
                ctx.reroute("/sesi");
        });
        router.route(HttpMethod.GET, "/sesy")
            .handler(ctx -> {
                ctx.response()
                    .setStatusCode(303)
                    .putHeader("Location", "/sesi")
                    .end();
        });
        router.route(HttpMethod.GET, "/yt")
            .handler(ctx -> {
                ctx.redirect("https://m.youtube.com");
        });
        vertx.createHttpServer()
            .requestHandler(router)
            .listen(SocketAddress.inetSocketAddress(8080, "localhost"))
            .onSuccess(server -> System.out.print("Server berjalan di ...."))
            .onFailure(err -> System.out.println(err.getMessage()));
    }
}