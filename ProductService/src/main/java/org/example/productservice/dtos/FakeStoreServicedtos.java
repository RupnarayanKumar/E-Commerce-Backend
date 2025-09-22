package org.example.productservice.dtos;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

@Setter
@Getter
@Data
public class FakeStoreServicedtos {
    private long id;
    private String title;
    private double price;
    private String category;
    private String description;
    private String image;

}
