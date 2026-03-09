import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;

class User {

    String username;
    String role;

    User(String username, String role) {
        this.username = username;
        this.role = role;
    }

    String getUsername() {
        return username;
    }

    String getRole() {
        return role;
    }

    public String toString() {
        return "Username: " + username + ", Role: " + role;
    }
}

public class Bai1 {

    public static void main(String[] args) {

        User user = new User("thang", "ADMIN");

        Predicate<User> isAdmin = u -> u.getRole().equals("ADMIN");
        System.out.println("Is Admin: " + isAdmin.test(user));

        Function<User, String> getUsername = u -> u.getUsername();
        System.out.println("Username: " + getUsername.apply(user));

        Consumer<User> printUser = u -> System.out.println("User Info: " + u);
        printUser.accept(user);

        Supplier<User> createUser = () -> new User("defaultUser", "USER");
        User newUser = createUser.get();
        System.out.println("New User: " + newUser);
    }
}