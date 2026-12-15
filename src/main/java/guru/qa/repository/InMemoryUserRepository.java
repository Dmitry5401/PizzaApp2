package guru.qa.repository;

import guru.qa.model.User;

import java.util.List;
import java.util.Optional;

public class InMemoryUserRepository implements UserRepository{

    private final List<User> users = List.of(
        new User("dima", "123"),
        new User("elena", "321")
    );

    @Override
    public Optional<User> findByUsername(String username) {
        return users.stream().filter(u -> u.getUsername().equals(username))
            .findFirst();
    }

    @Override
    public List<User> findAll() {
        return List.of();
    }
}
