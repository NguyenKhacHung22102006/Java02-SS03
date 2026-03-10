import java.util.*;

public class bai01 {
    public record User(String username, String email, String status) {}

    public static void main(String[] args) {
        User u1 = new User("alice", "alice@gmail.com", "ACTIVE");
        User u2 = new User("bob", "bob@gmail.com", "INACTIVE");
        User u3 = new User("charlie", "charlie@gmail.com", "ACTIVE");

        List<User> users = List.of(u1, u2, u3);

        users.forEach(u ->
                System.out.println(
                        "Username: " + u.username() +
                                ", Email: " + u.email() +
                                ", Status: " + u.status()
                )
        );
    }
}