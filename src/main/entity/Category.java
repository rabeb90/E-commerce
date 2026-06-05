package main.entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Category {

    private Long id;
    private String name;
    private String description;
    private List<Category> subCategoryList= new ArrayList<>();
    private List<Product> products = new ArrayList<>();

    public Category(Long id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }
    public void addSubCategory(Category category){
        subCategoryList.add(category);
    }
    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product){
        products.remove(product);
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Long getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
