package kh.edu.istad.restfulapi.repository;

import kh.edu.istad.restfulapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

//    DQM
    boolean existsByUsername(String name);

    Optional<User> findByUsername(String name);

    boolean existsByUsernameAndIsActive(String name, Boolean isActive);

    Optional<User> findByUsernameAndIsActiveTrue(String name);

//    Prefix (in DQM also)
    List<User> findByFullNameStartingWithIgnoreCase(String name);

//    Infix (in DQM also)
    List<User> findByFullNameContainsIgnoreCase(String name);

}