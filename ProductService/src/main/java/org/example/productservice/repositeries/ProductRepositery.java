package org.example.productservice.repositeries;
import org.example.productservice.models.Product;
import org.example.productservice.repositeries.projections.ProductWithTitleAndPrice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;
@Repository
public interface ProductRepositery extends JpaRepository<Product, Long> {
    // Custom query methods can be defined here if needed
    // For example:
    // List<Product> findByName(String name);
    //product rep should contain all the method related to product model(CRUD).

    @Override
    Optional<Product> findById(Long id);

    Page<Product> findAll(Pageable pageable);
//    Product DeleteById(Long id);
    Product save(Product product);
    void deleteById(Long id);
    // HQL
    @Query("Select p.id as id, p.title as title from Product p where p.id = :x")
    List<ProductWithTitleAndPrice> randomSearchMethod(Long x);

    //SQL or Native Query
    @Query(value = " select * from product p where p.id = :productId", nativeQuery = true)
    Product randomSearch(Long productId);
}
/* 1. Repositery should be an interface.
   2. Repositery should extend JpaRepositery.
 */