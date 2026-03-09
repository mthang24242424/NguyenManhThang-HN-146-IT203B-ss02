import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;

class User4 {

    String username;

    User4() {
        username = "defaultUser";
    }

    User4(String username) {
        this.username = username;
    }

    String getUsername() {
        return username;
    }
}

public class Bai4 {

    public static void main(String[] args) {

        List<User4> users = new ArrayList<>();
        users.add(new User4("An"));
        users.add(new User4("Binh"));
        users.add(new User4("Cuong"));

        Function<User4, String> getName = User4::getUsername;

        Consumer<String> print = System.out::println;

        Supplier<User4> createUser = User4::new;

        for (User4 u : users) {
            print.accept(getName.apply(u));
        }

        User4 newUser = createUser.get();
        print.accept(newUser.getUsername());
    }
}