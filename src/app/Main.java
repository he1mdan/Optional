package app;

import java.util.List;
import java.util.Optional;

public class Main {

    public static void main(String[] args) {
        UserRepository repository = new UserRepository();

        checkUserById(repository, 2);
        checkUserByEmail(repository, "alice@example.com");
        checkAllUsers(repository);
    }

    private static void checkUserById(UserRepository repository, int id) {
        Optional<User> userById = repository.findUserById(id);

        userById.ifPresentOrElse(
                user -> System.out.println("User found: " + user),
                () -> System.out.println("User with ID " + id + " not found.")
        );
    }

    private static void checkUserByEmail(UserRepository repository, String email) {
        Optional<User> userByEmail = repository.findUserByEmail(email);

        if (userByEmail.isPresent()) {
            System.out.println("User found by email: " + userByEmail.get());
        } else {
            System.out.println("User with email " + email + " not found.");
        }
    }

    private static void checkAllUsers(UserRepository repository) {
        Optional<List<User>> allUsers = repository.findAllUsers();

        allUsers.ifPresent(users -> {
            System.out.println("User list is present.");
            System.out.println("Count: " + users.size());
            users.forEach(System.out::println);
        });
    }
}