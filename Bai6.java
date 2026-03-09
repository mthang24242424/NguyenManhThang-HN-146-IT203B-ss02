class User6 {

    String username;

    User6(String username) {
        this.username = username;
    }

    String getUsername() {
        return username;
    }
}

@FunctionalInterface
interface UserProcessor {
    String process(User6 u);
}

class UserUtils {

    public static String convertToUpperCase(User6 u) {
        return u.getUsername().toUpperCase();
    }
}

public class Bai6 {

    public static void main(String[] args) {

        UserProcessor processor = UserUtils::convertToUpperCase;

        User6 user = new User6("thang");

        String result = processor.process(user);

        System.out.println(result);
    }
}