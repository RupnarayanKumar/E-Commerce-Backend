package org.example.productservice.services;

import org.example.productservice.exceptions.ProductNotFoundException;
import org.example.productservice.models.Category;
import org.example.productservice.models.Product;
import org.example.productservice.repositeries.CategoryRepositery;
import org.example.productservice.repositeries.ProductRepositery;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.example.productservice.models.Product;
import java.util.Optional;
import org.springframework.data.domain.Sort;

@Service("selfProductService")
public class SelfProductService implements ProductService {
    private ProductRepositery productRepositery;
    private CategoryRepositery categoryRepositery;
    public SelfProductService(ProductRepositery productRepositery, CategoryRepositery categoryRepositery) {
        this.productRepositery = productRepositery;
        this.categoryRepositery = categoryRepositery;
    }
    @Override
    public Product getProduct(long id) throws ProductNotFoundException {
        Optional<Product> productOptional = productRepositery.findById(id);
        if(productOptional.isEmpty())
            throw new ProductNotFoundException("Product not found " + id);
        return productOptional.get();
    }

    @Override
    public Page<Product> getAllProduct(int pageNumber, int pageSize) {
        Sort sort= Sort.by("prices").ascending().and(Sort.by("title").descending());
        Page<Product> productPage = productRepositery.findAll(PageRequest.of(pageNumber, pageSize, Sort.by("prices").ascending()));
        return productPage;
    }

    @Override
    public Product createProduct(Product product) {
//        Category category = product.getCategory();
//            if(category.getId() == null){
//                Category savedCategory = categoryRepositery.save(category);
//                product.setCategory(savedCategory);
//            }
       Product savedProduct = productRepositery.save(product);
        return savedProduct;
    }

    @Override

    public Product updateProduct(long id, Product product) throws ProductNotFoundException {
        Optional<Product> productOptional = productRepositery.findById(id);
        if (productOptional.isEmpty())
            throw new ProductNotFoundException("Product not found with id: " + id);
        Product existingProduct = productOptional.get();
        if (product.getTitle() != null)
            existingProduct.setTitle(product.getTitle());
        return productRepositery.save(existingProduct);
    }

    @Override
    public Product replaceProduct(long id, Product product) {
        return null;
    }

    @Override
    public void deleteProduct(long id) {
        productRepositery.deleteById(id);
    }
}
