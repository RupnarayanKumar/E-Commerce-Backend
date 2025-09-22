package org.example.productservice.controllers;
import org.example.productservice.exceptions.ProductNotFoundException;
import org.example.productservice.models.Product;
import org.example.productservice.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.data.domain.Page;
import java.util.List;

@RestController
@RequestMapping("/Products")
public class ProductController {

    ProductService productService;


    public ProductController(@Qualifier("selfProductService") ProductService productService) {
        this.productService = productService;
    }




    @GetMapping("/{id}")
    public ResponseEntity<Product> getSingleProduct(@PathVariable("id") long id)  throws ProductNotFoundException {
//        throw new RuntimeException("Not implemented");
        ResponseEntity<Product> responseEntity = new ResponseEntity<>(productService.getProduct(id), HttpStatus.OK);
        return responseEntity;
    }



   @GetMapping()
    public Page<Product> getAllProducts(@RequestParam("pageNumber") int pageNumber, @RequestParam("pageSize") int  pageSize) {
        return productService.getAllProduct(pageNumber, pageSize);
    }



    @DeleteMapping("/{id}")
    public void deleteProduct( @PathVariable("id") long id) {
            productService.deleteProduct(id);
    }



     @PatchMapping("/{id}")
    public Product updateProduct(@PathVariable("id") long  id, @RequestBody Product product)throws ProductNotFoundException {
        return productService.updateProduct(id, product);
    }


    @PutMapping("/{id}")
    public Product replaceProduct(@PathVariable("id") long id, @RequestBody Product product) {
        return productService.replaceProduct(id, product);
    }



    @PostMapping()
    public Product createProduct(@RequestBody Product product) {
        return productService.createProduct(product);
    }



//    @ExceptionHandler(ArithmeticException.class)
//    public ResponseEntity<String> handleArithemticException() {
//        ResponseEntity<String> responseEntity = new ResponseEntity<>("Arithmetic Eception inside Product controller", HttpStatus.NOT_FOUND);
//        return responseEntity;
//    }
}
