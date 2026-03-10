import java.util.*;

public class bai05 {
    public record User(String username, String email, String status) {}

    public static void main(String[] args) {

        List<User> users = List.of(
                new User("alexander", "alex@gmail.com", "ACTIVE"),
                new User("bob", "bob@yahoo.com", "INACTIVE"),
                new User("charlotte", "charlotte@gmail.com", "ACTIVE"),
                new User("Benjamin", "ben@gmail.com", "ACTIVE"),
                new User("anna", "anna@gmail.com", "ACTIVE")
        );

        users.stream()
                .sorted((u1, u2) -> Integer.compare(
                        u2.username().length(),
                        u1.username().length()))
                .limit(3)
                .map(User::username)
                .forEach(System.out::println);
    }
}