package org.example.productservice.repositeries;
import org.example.productservice.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepositery  extends JpaRepository<Category, Long> {

}
