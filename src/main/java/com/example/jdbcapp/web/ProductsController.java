package com.example.jdbcapp.web;

import com.example.jdbcapp.repo.OrdersRepository;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/products", produces = MediaType.APPLICATION_JSON_VALUE)
public class ProductsController {

    private final OrdersRepository repo;

    public ProductsController(OrdersRepository repo) {
        this.repo = repo;
    }

    // GET /products/fetch-product?name=Ivan
    @GetMapping("/fetch-product")
    public List<String> fetchProductsByCustomerName(@RequestParam("name") String name) {
        return repo.getProductNames(name);
    }
}
