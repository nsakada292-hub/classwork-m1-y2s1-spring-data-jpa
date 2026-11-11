package kh.edu.istad.restfulapi.repository;

import kh.edu.istad.restfulapi.model.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Repository
public class UserRepository {

    private List<User> users;

    public UserRepository() {
        User user1 = new User(UUID.randomUUID(), "admin", "1111", "koko", true);
        User user2 = new User(UUID.randomUUID(), "teacher", "2222", "kaka", true);
        User user3 = new User(UUID.randomUUID(), "student", "3333", "Guko", true);
        users = new ArrayList<>();
        users.add(user1);
        users.add(user2);
        users.add(user3);
//            new User(UUID.randomUUID(), "admin", "1111", "koko", true),
//            new User(UUID.randomUUID(), "teacher", "2222", "kaka", true),
//            new User(UUID.randomUUID(), "student", "3333", "Guko", true)
    }

    public boolean checkById(UUID uuid) {
        return users.stream()
                .anyMatch(user -> user.getId().equals(uuid));
    }

    public List<User> selectAll() {
        return users;
    }

    public void insertOne(User user) {
        users.add(user);
    }

    public void deleteOne(UUID uuid) {
        users.removeIf(user -> user.getId().equals(uuid));
    }

}
