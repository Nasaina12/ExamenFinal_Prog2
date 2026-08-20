package org.example.repository;

import org.example.model.User;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserRepository {
    private List<User> users;

    public UserRepository() {
        this.users = new ArrayList<>();
    }

    public void save(User user) {
        Optional<User> existing = findById(user.getId());
        if (existing.isPresent()) {
            int index = users.indexOf(existing.get());
            users.set(index, user);
        } else {
            users.add(user);
        }
    }

    public Optional<User> findById(String id) {
        for (User user : users) {
            if (user.getId().equals(id)) {
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }

    public List<User> findAll() {
        return new ArrayList<>(users);
    }

    public void delete(String id) {
        users.removeIf(user -> user.getId().equals(id));
    }

    public Optional<User> findByEmail(String email) {
        for (User user : users) {
            if (user.getEmail().equals(email)) {
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }
}