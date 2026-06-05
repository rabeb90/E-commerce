package main.service;



import main.entity.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductService {
    List<Product> products = new ArrayList<>();

    public void addProduct(Product product){
        products.add(product);
    }

    public void updateProduct(Long id, Product product){
        products.stream().filter(p -> p.getId().equals(id)).findFirst().ifPresent(p -> {
            p.setName(product.getName());
            p.setDescription(product.getDescription());
            p.setPrice(product.getPrice());
        });
    }

    public void deleteProduct(Long id){
        products.removeIf(p-> p.getId().equals(id));
    }
}
