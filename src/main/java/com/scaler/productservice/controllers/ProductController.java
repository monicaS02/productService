package com.scaler.productservice.controllers;

import com.scaler.productservice.dtos.ProductResponseDto;
import com.scaler.productservice.models.Product;
import com.scaler.productservice.services.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    private ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/product/{id}")
    public ProductResponseDto getProductById(@PathVariable("id") Long id) {
        Product product = productService.getProductById(id);
        return ProductResponseDto.from(product);
        /*ProductResponseDto dummy=new ProductResponseDto();
        dummy.setId(1L);
        dummy.setPrice(23.0);
        dummy.setTitle("perfume");
        dummy.setDescription("mast perfume");
        dummy.setCategoryName("khusbhu");
        dummy.setImageUrl("http:Ajmal");

        ResponseEntity<ProductResponseDto> responseEntity=new ResponseEntity<>(dummy, HttpStatusCode.valueOf(202));
        return responseEntity;*/

    }

    @GetMapping("/product")
    public String getAllProducts(){
        return "Hello World";

    }

    public void createProduct(){
    }

    public void deleteProduct(){

    }

    public void updateProduct(){

    }
}
