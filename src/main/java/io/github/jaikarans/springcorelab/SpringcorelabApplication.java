package io.github.jaikarans.springcorelab;

// LOSSELY COUPLED CODE
// This interface defines a contract for all database implementations.
// UserService depends on this abstraction, not on any concrete database.
interface Database {
    void save(String data);
}

class SqlDatabase implements Database {
    @Override
    public void save(String data) { System.out.println("Saving in SQL..."); }
}

class PostgresDatabase implements Database {
    @Override
    public void save(String data) { System.out.println("Saving in Postgres..."); }
}

// Business logic service class
// Focuses only on user-related business logic
class UserService {
    private Database database;

    // The dependency is provided at the time of object creation
    // UserService does NOT decide which database to use
    public UserService(Database database) {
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
        Database db = new SqlDatabase(); // or PostgresDatabase();
        UserService userService = new UserService(db);
        userService.registerUser("jaikaran");
	}

}
