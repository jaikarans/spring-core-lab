package io.github.jaikarans.springcorelab;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

// LOSSELY COUPLED CODE
// This interface defines a contract for all database implementations.
// Spring injects PostgresDatabase into UserService
// @Qualifier tells Spring exactly which bean to inject
// UserService depends on this abstraction, not on any concrete database.
interface Database {
    void save(String data);
}

@Component
class SqlDatabase implements Database {
    @Override
    public void save(String data) { System.out.println("Saving in SQL..."); }
}

@Component
class PostgresDatabase implements Database {
    @Override
    public void save(String data) { System.out.println("Saving in Postgres..."); }
}

// Business logic service class
// Focuses only on user-related business logic
@Component
class UserService {
    private Database database;

    // The dependency is provided at the time of object creation
    // UserService does NOT decide which database to use
    // Constructor Injection
    // for injecting SqlDatabase use @Qualifier("sqlDatabase")
    public UserService(@Qualifier("postgresDatabase") Database database) {
        this.database = database;
    }

    // Pure business logic
    // No knowledge of how or where the data is stored
    public void registerUser(String user) {
        database.save(user);
        System.out.println("User is registerd");
    }
}

// Code usage
public class SpringcorelabApplication {

	public static void main(String[] args) {
        // your application package name
        final String BASE_PACKAGE_NAME = "io.github.jaikarans.springcorelab";
        ApplicationContext context = new AnnotationConfigApplicationContext(BASE_PACKAGE_NAME);
        UserService userService = context.getBean(UserService.class);
        userService.registerUser("jaikaran");
	}

}
