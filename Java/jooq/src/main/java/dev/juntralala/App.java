package dev.juntralala;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import dev.juntralala.jooq.tables.User;
import org.jooq.DSLContext;
import org.jooq.Result;
import org.jooq.SQLDialect;
import org.jooq.impl.DSL;

import javax.sql.DataSource;

import java.util.List;

import static dev.juntralala.jooq.tables.User.USER;

public class App {
    static void main() {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mysql://localhost:3306/jooq");
        config.setUsername("super");
        config.setPassword("super");
        config.setMaximumPoolSize(20);
        config.setMinimumIdle(1);
        config.setIdleTimeout(5_000);
        DataSource ds = new HikariDataSource(config);
        DSLContext dsl = DSL.using(ds, SQLDialect.MYSQL);

        dsl.select(USER.ID, USER.USERNAME)
                .from(USER)
                .fetch()
                .forEach(r -> System.out.println(r.get(USER.USERNAME)));

        dsl.insertInto(USER)
                .set(USER.USERNAME, "ozon")
                .set(USER.PASSWORD, "confidential")
                .execute();

        Integer total = dsl.selectCount().from(USER).where("true").fetchOne(0, Integer.class);
        System.out.println("total: " + total);

        total = dsl.fetchCount(
                dsl.selectFrom(USER).where("true")
        );
        System.out.println("total: " + total);

        total = dsl.fetchCount(USER, USER.USERNAME.isNotNull());
        System.out.println("total: " + total);

        // fungsi length dan Sub Query di select
        dsl.select(USER.USERNAME, DSL.length(USER.USERNAME).as("username_l"), dsl.select(USER.USERNAME).from(USER).limit(1).asField("nothing"))
                .from(USER)
                .fetch()
                .forEach(r -> System.out.println(r.get(USER.USERNAME)));

        List<UserDto> users = dsl.select(USER.ID, USER.USERNAME)
                .from(USER)
                .fetchInto(UserDto.class);
        users.forEach(System.out::println);
    }
}
