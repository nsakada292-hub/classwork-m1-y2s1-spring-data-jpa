package kh.edu.istad.restfulapi.repository;

import kh.edu.istad.restfulapi.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

@SpringBootTest
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testFindByFullNameStartingWith(){
        String search = "s";
        List<User> users = userRepository.findByFullNameStartingWithIgnoreCase(search);

        users.forEach(user -> {
            IO.println("-------------------------------");
            IO.println("Found user " + user.getFullName());
            IO.println("-------------------------------");
        });
    }

    @Test
    void testFindByFullNameContains(){
        String search = "a";
        List<User> users = userRepository.findByFullNameContainsIgnoreCase(search);

        users.forEach(user -> {
            IO.println("-------------------------------");
            IO.println("Found user " + user.getFullName());
            IO.println("-------------------------------");
        });
    }

}
