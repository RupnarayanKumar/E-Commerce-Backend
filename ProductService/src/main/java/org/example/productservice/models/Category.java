package org.example.productservice.models;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;

@Getter
@Setter
@Data
@Entity
public class Category  extends BaseModel {
    private String name;
    private String description;
//    @OneToMany(mappedBy = "category")
//    private List<Product> products;
}
