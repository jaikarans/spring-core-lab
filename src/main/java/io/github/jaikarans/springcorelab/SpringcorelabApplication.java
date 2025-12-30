package io.github.jaikarans.springcorelab;



class SqlDatabase {
    void save(String data) { System.out.println("Saving in SQL..."); }
}

class PostgresDatabase {
    void save(String data) { System.out.println("Saving in Postgres..."); }
}

class UserService {
    private SqlDatabase database;

    // UserService does NOT decide which database to use
    public UserService() {
        // PROBLEM: UserService is stuck with SqlDatabase
        this.database = new SqlDatabase();
    }

    public void registerUser(String user) {
        database.save(user);
        System.out.println("User is registerd");
    }
}

public class SpringcorelabApplication {

	public static void main(String[] args) {
        UserService userService = new UserService();
        userService.registerUser("jaikaran");
	}

}
