package kh.edu.istad.restfulapi.repository;

import kh.edu.istad.restfulapi.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void testFindAvailableProductUsingSQL(){
        List<Product> productList = productRepository.findAvailableProductUsingSQL(true, 0);
        productList.forEach(product -> {
            IO.println("Found Product: "+ product.getCode() + " - "+ product.getName());
            IO.println("-------------------------------------------------");
        });
    }

    @Test
    void testFindAvailableProductUsingJPQL(){
        List<Product> productList = productRepository.findAvailableProductUsingJPQL(true, 0);
        productList.forEach(product -> {
            IO.println("Found Product: "+ product.getCode() + " - "+ product.getName());
            IO.println("-------------------------------------------------");
        });
    }

}
