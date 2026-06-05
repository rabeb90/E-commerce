package main.service;


import main.entity.Category;
import main.entity.Product;

public class CatalogueService {

    public void addCategory(Category parent, Category child){
        parent.addSubCategory(child);
    }

    public void linkProduct(Category category, Product product){
        category.addProduct(product);
    }

    public void unlinkProduct(Category category, Product product){
        category.removeProduct(product);
    }
}
