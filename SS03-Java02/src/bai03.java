import java.util.*;

public class bai03 {
    public record User(String username, String email, String status) {}
    static class UserRepository {

        private List<User> users = List.of(
                new User("alice", "alice@gmail.com", "ACTIVE"),
                new User("bob", "bob@yahoo.com", "INACTIVE"),
                new User("charlie", "charlie@gmail.com", "ACTIVE")
        );

        public Optional<User> findUserByUsername(String username) {
            return users.stream()
                    .filter(u -> u.username().equalsIgnoreCase(username))
                    .findFirst();
        }
    }

    public static void main(String[] args) {

        UserRepository repo = new UserRepository();

        Optional<User> user = repo.findUserByUsername("alice");

        if (user.isPresent()) {
            System.out.println("Welcome " + user.get().username());
        } else {
            System.out.println("Guest login");
        }
    }
}
