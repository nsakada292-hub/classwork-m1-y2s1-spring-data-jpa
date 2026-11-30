package kh.edu.istad.restfulapi.init;

import jakarta.annotation.PostConstruct;
import kh.edu.istad.restfulapi.model.Category;
import kh.edu.istad.restfulapi.model.User;
import kh.edu.istad.restfulapi.repository.CategoryRepository;
import kh.edu.istad.restfulapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitialization {

    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    @PostConstruct
    void init() {

        if (userRepository.count() == 0) {
            User user1 = new User();
            user1.setFullName("koko");
            user1.setUsername("Yvone");
            user1.setPassword("11112222");
            user1.setIsActive(true);

            User user2 = new User();
            user2.setFullName("kaka");
            user2.setUsername("Saber");
            user2.setPassword("33334444");
            user2.setIsActive(false);

            userRepository.save(user1);
            userRepository.save(user2);
        }






        if (categoryRepository.count() == 0) {
            Category category1 = new Category();
            category1.setName("Laptops");
            category1.setIcon("laptop");

            Category category2 = new Category();
            category2.setName("Books");
            category2.setIcon("book");

            categoryRepository.save(category1);
            categoryRepository.save(category2);
        }

    }
}