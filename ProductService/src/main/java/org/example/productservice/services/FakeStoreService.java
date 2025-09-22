package org.example.productservice.services;
import java.net.CacheRequest;
import org.springframework.data.domain.Page;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

import org.example.productservice.dtos.FakeStoreServicedtos;
import org.example.productservice.exceptions.ProductNotFoundException;
import org.example.productservice.models.Category;
import org.example.productservice.models.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;

import org.springframework.web.client.HttpMessageConverterExtractor;
import org.springframework.web.client.RequestCallback;
import org.springframework.web.client.ResponseExtractor;
import org.springframework.web.client.RestTemplate;



@Service("FakeStoreService")
public class FakeStoreService implements ProductService {
    RestTemplate restTemplate;

    public FakeStoreService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }


    public Product getProduct(long id) throws ProductNotFoundException {
        FakeStoreServicedtos fakeStoreServicedtos = restTemplate.getForObject("https://fakestoreapi.com/products/" + id, FakeStoreServicedtos.class);
        if (fakeStoreServicedtos == null) {
            throw new ProductNotFoundException("Product with id " + id + " not found");
        }
        return convertFakeStoreServicedtosToProduct(fakeStoreServicedtos);
    }





    public Page<Product> getAllProduct(int pageNumber, int pageSize) {
        FakeStoreServicedtos[] fakeStoreServicedtos = restTemplate.getForObject("https://fakestoreapi.com/products", FakeStoreServicedtos[].class);
        List<Product> products = new ArrayList<>();
        for (FakeStoreServicedtos fakeStoreServicedtos1 : fakeStoreServicedtos) {
            products.add(convertFakeStoreServicedtosToProduct(fakeStoreServicedtos1));
        }
        return  new PageImpl<>(products);
    }



    public Product createProduct(Product product) {
        return null;
    }


    public Product updateProduct(long id, Product product) {
        RequestCallback requestCallback = restTemplate.httpEntityCallback(product, FakeStoreServicedtos.class);
        HttpMessageConverterExtractor<FakeStoreServicedtos> responseExtractor = new HttpMessageConverterExtractor<>(FakeStoreServicedtos.class, restTemplate.getMessageConverters());
        FakeStoreServicedtos response = restTemplate.execute("https://fakestoreapi.com/products/" + id, HttpMethod.PATCH, requestCallback, responseExtractor);
        return convertFakeStoreServicedtosToProduct(response);
    }



    public Product replaceProduct(long id, Product product) {
        return null;
    }



    public void deleteProduct(long id) {
    }




    public Product convertFakeStoreServicedtosToProduct(FakeStoreServicedtos fakeStoreServicedtos) {
        Product product = new Product();
        product.setId(fakeStoreServicedtos.getId());
        product.setTitle(fakeStoreServicedtos.getTitle());
        product.setPrice(fakeStoreServicedtos.getPrice());
        Category category = new Category();
        category.setDescription(fakeStoreServicedtos.getCategory());
        product.setCategory(category);

        return product;
    }
}
