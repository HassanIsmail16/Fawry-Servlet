package com.fawry;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ProductRepository {
    private final Map<Long, Product> products = new HashMap<>();

    public ProductRepository() {
        // seed
        products.put(1L, new Product(1, "Product 1", "Description 1", 10.0));
        products.put(2L, new Product(2, "Product 2", "Description 2", 20.0));
        products.put(3L, new Product(3, "Product 3", "Description 3", 30.0));
    }

    public Product getById(long id) {
        return products.get(id);
    }

    public List<Product> getAll() {
        return products.values()
                .stream()
                .toList();
    }

    public void add(Product product) {
        if (products.containsKey(product.getId())) {
            throw new IllegalArgumentException("Product with id " + product.getId() + " already exists.");
        }

        products.put(product.getId(), product);
    }

    public void update(Product product) {
        if (!products.containsKey(product.getId())) {
            throw new IllegalArgumentException("Product with id " + product.getId() + " does not exist.");
        }

        products.put(product.getId(), product);
    }

    public void delete(long id) {
        if (!products.containsKey(id)) {
            throw new IllegalArgumentException("Product with id " + id + " does not exist.");
        }

        products.remove(id);
    }
}
