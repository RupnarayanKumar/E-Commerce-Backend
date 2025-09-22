package org.example.productservice.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Data
@Entity
public class Product extends BaseModel {
    private String title;;
    private double price;
    @ManyToOne(cascade = CascadeType.PERSIST)
    private Category category;
}
