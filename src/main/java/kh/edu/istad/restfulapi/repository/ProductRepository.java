package kh.edu.istad.restfulapi.repository;

import kh.edu.istad.restfulapi.model.Product;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

//    Using SQL
    @Query(nativeQuery = true,
            value = """
                SELECT * 
                FROM products
                WHERE is_available = ?1 AND quantity > ?2
            """
    )
    List<Product> findAvailableProductUsingSQL(Boolean isAvailable, Integer quantity);

    @Query(value = """
                SELECT p
                FROM Product p
                WHERE p.isAvailable = :isAvailable AND p.quantity > :quantity
            """
    )
    List<Product> findAvailableProductUsingJPQL(Boolean isAvailable, Integer quantity);

}