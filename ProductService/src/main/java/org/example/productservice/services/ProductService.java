package org.example.productservice.services;
import java.util.List;
import org.springframework.data.domain.Page;

import org.example.productservice.exceptions.ProductNotFoundException;
import org.example.productservice.models.Product;

public interface ProductService {

    Product getProduct(long id) throws ProductNotFoundException;
    Page<Product> getAllProduct(int pageNumber, int pageSize);
    Product createProduct(Product product);
    Product updateProduct(long id, Product product)throws ProductNotFoundException;
    Product replaceProduct(long id, Product product);
    void deleteProduct(long id);

}
